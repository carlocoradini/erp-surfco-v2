import { useEffect, useState, useCallback } from "react";
import api from "../api/api";
import BoardColumn from "../components/BoardColumn";
import NewBoardModal from "../components/NewBoardModal";
import type { Column } from "../types/Board";

export default function Dashboard() {
  const [columns, setColumns] = useState<Column[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);
  const [showModal, setShowModal] = useState(false);

  const fetchData = useCallback(async () => {
    try {
      setError(null);
      const res = await api.get<Column[]>("/dashboard");
      setColumns(res.data);
    } catch {
      setError("Não foi possível carregar o dashboard. Tente novamente.");
    } finally {
      setLoading(false);
    }
  }, []);

  useEffect(() => { fetchData(); }, [fetchData]);

  const totalBoards = columns.reduce((sum, col) => sum + col.totalBoards, 0);

  if (loading) return (
    <div className="flex items-center justify-center h-screen bg-zinc-950 text-zinc-400 text-sm">
      Carregando produção...
    </div>
  );

  if (error) return (
    <div className="flex flex-col items-center justify-center h-screen bg-zinc-950 gap-3">
      <p className="text-red-400 text-sm">{error}</p>
      <button onClick={fetchData} className="px-4 py-2 bg-indigo-600 text-white text-sm rounded-lg hover:bg-indigo-500">
        Tentar novamente
      </button>
    </div>
  );

  return (
    <div className="h-screen flex flex-col bg-zinc-950 overflow-hidden">

      {/* Header */}
      <header className="shrink-0 px-6 py-4 border-b border-zinc-800 flex items-center justify-between">
        <div className="flex items-center gap-4">
          <div>
            <h1 className="text-base font-semibold text-zinc-100 tracking-tight">
              SurfCo ERP
            </h1>
            <p className="text-xs text-zinc-500 mt-0.5">
              {totalBoards} {totalBoards === 1 ? "prancha em produção" : "pranchas em produção"}
            </p>
          </div>
        </div>
        <div className="flex items-center gap-3">
          <button
            onClick={fetchData}
            className="text-xs text-zinc-400 hover:text-zinc-200 transition-colors px-3 py-1.5 rounded-lg hover:bg-zinc-800"
          >
            Atualizar
          </button>
          <button
            onClick={() => setShowModal(true)}
            className="flex items-center gap-2 px-4 py-2 bg-indigo-600 hover:bg-indigo-500 text-white text-sm font-medium rounded-lg transition-colors"
          >
            <span className="text-base leading-none">+</span>
            Nova prancha
          </button>
        </div>
      </header>

      {/* Kanban */}
      <main className="flex-1 overflow-x-auto overflow-y-hidden p-6">
        <div className="flex gap-3 h-full items-start">
          {columns.map((col) => (
            <BoardColumn key={col.step} column={col} refresh={fetchData} />
          ))}
        </div>
      </main>

      {/* Modal */}
      {showModal && (
        <NewBoardModal
          onClose={() => setShowModal(false)}
          onSuccess={() => { setShowModal(false); fetchData(); }}
        />
      )}

    </div>
  );
}