import { useState } from "react";
import api from "../api/api";
import type { Board } from "../types/Board";
import { LAST_STEP } from "../types/Board";

type Props = {
  board: Board;
  refresh: () => void;
};

// Format ISO date string to a readable Brazilian format
function formatDate(iso: string): string {
  return new Date(iso).toLocaleDateString("pt-BR", {
    day: "2-digit",
    month: "2-digit",
    year: "numeric",
  });
}

export default function BoardCard({ board, refresh }: Props) {
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState<string | null>(null);

  const isCompleted = board.currentStep === LAST_STEP;

  const advance = async () => {
    try {
      setLoading(true);
      setError(null);
      // FIX: was POST — backend expects PATCH for partial updates
      await api.patch(`/boards/${board.id}/advance`);
      await refresh();
    } catch (err) {
      setError("Erro ao avançar. Tente novamente.");
      console.error("Erro ao avançar board:", err);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="bg-zinc-800 border border-zinc-700 rounded-xl p-3 flex flex-col gap-2">
      <div className="flex items-start justify-between gap-2">
        <h3 className="font-semibold text-zinc-100 text-sm leading-tight">
          {board.model || "Modelo não informado"}
        </h3>
        {isCompleted && (
          <span className="shrink-0 text-xs bg-emerald-500/15 text-emerald-400 font-medium px-2 py-0.5 rounded-full">
            Concluído
          </span>
        )}
      </div>
      <p className="text-xs text-zinc-500">
        Cliente: <span className="font-medium text-zinc-300">{board.clientName}</span>
      </p>
      {board.specifications && (
        <p className="text-xs text-zinc-500 line-clamp-2">{board.specifications}</p>
      )}
      <p className="text-xs text-zinc-600">{formatDate(board.createdAt)}</p>
      {error && <p className="text-xs text-red-400">{error}</p>}
      {!isCompleted && (
        <button
          onClick={advance}
          disabled={loading}
          className="w-full mt-1 bg-indigo-600 hover:bg-indigo-500 text-white text-xs font-medium px-3 py-2 rounded-lg disabled:opacity-40 disabled:cursor-not-allowed transition-colors"
        >
          {loading ? "Avançando..." : "Avançar etapa"}
        </button>
      )}
    </div>
  );
}