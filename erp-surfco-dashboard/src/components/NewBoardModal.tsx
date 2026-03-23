import { useState } from "react";
import api from "../api/api";

type Props = {
  onClose: () => void;
  onSuccess: () => void;
};

type FormState = {
  model: string;
  specifications: string;
  clientName: string;
};

export default function NewBoardModal({ onClose, onSuccess }: Props) {
  const [form, setForm] = useState<FormState>({
    model: "",
    specifications: "",
    clientName: "",
  });
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState<string | null>(null);

  const handleChange = (e: React.ChangeEvent<HTMLInputElement | HTMLTextAreaElement>) => {
    setForm((prev) => ({ ...prev, [e.target.name]: e.target.value }));
  };

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    if (!form.model.trim() || !form.clientName.trim()) {
      setError("Modelo e nome do cliente são obrigatórios.");
      return;
    }
    try {
      setLoading(true);
      setError(null);
      await api.post("/boards", {
        model: form.model.trim(),
        specifications: form.specifications.trim() || null,
        clientName: form.clientName.trim(),
        documentPath: null,
      });
      onSuccess();
    } catch {
      setError("Erro ao criar prancha. Tente novamente.");
    } finally {
      setLoading(false);
    }
  };

  // Close on backdrop click
  const handleBackdrop = (e: React.MouseEvent<HTMLDivElement>) => {
    if (e.target === e.currentTarget) onClose();
  };

  return (
    <div
      onClick={handleBackdrop}
      className="fixed inset-0 z-50 flex items-center justify-center bg-black/60 backdrop-blur-sm"
    >
      <div className="w-full max-w-md bg-zinc-900 border border-zinc-700 rounded-2xl shadow-2xl p-6">

        {/* Modal header */}
        <div className="flex items-center justify-between mb-6">
          <h2 className="text-base font-semibold text-zinc-100">Nova prancha</h2>
          <button
            onClick={onClose}
            className="text-zinc-500 hover:text-zinc-300 text-xl leading-none transition-colors w-7 h-7 flex items-center justify-center rounded-lg hover:bg-zinc-800"
          >
            ×
          </button>
        </div>

        <form onSubmit={handleSubmit} className="flex flex-col gap-4">

          {/* Model */}
          <div className="flex flex-col gap-1.5">
            <label className="text-xs font-medium text-zinc-400">
              Modelo <span className="text-red-400">*</span>
            </label>
            <input
              name="model"
              value={form.model}
              onChange={handleChange}
              placeholder="ex: Fish 5'8, Longboard 9'2"
              className="w-full bg-zinc-800 border border-zinc-700 rounded-lg px-3 py-2.5 text-sm text-zinc-100 placeholder-zinc-600 focus:outline-none focus:border-indigo-500 focus:ring-1 focus:ring-indigo-500 transition-colors"
            />
          </div>

          {/* Client name */}
          <div className="flex flex-col gap-1.5">
            <label className="text-xs font-medium text-zinc-400">
              Nome do cliente <span className="text-red-400">*</span>
            </label>
            <input
              name="clientName"
              value={form.clientName}
              onChange={handleChange}
              placeholder="ex: João Silva"
              className="w-full bg-zinc-800 border border-zinc-700 rounded-lg px-3 py-2.5 text-sm text-zinc-100 placeholder-zinc-600 focus:outline-none focus:border-indigo-500 focus:ring-1 focus:ring-indigo-500 transition-colors"
            />
          </div>

          {/* Specifications */}
          <div className="flex flex-col gap-1.5">
            <label className="text-xs font-medium text-zinc-400">
              Especificações <span className="text-zinc-600">(opcional)</span>
            </label>
            <textarea
              name="specifications"
              value={form.specifications}
              onChange={handleChange}
              placeholder="ex: Double concave, thruster, futures fins"
              rows={3}
              className="w-full bg-zinc-800 border border-zinc-700 rounded-lg px-3 py-2.5 text-sm text-zinc-100 placeholder-zinc-600 focus:outline-none focus:border-indigo-500 focus:ring-1 focus:ring-indigo-500 transition-colors resize-none"
            />
          </div>

          {/* Error */}
          {error && (
            <p className="text-xs text-red-400 bg-red-400/10 border border-red-400/20 rounded-lg px-3 py-2">
              {error}
            </p>
          )}

          {/* Actions */}
          <div className="flex gap-3 mt-2">
            <button
              type="button"
              onClick={onClose}
              className="flex-1 px-4 py-2.5 text-sm text-zinc-400 hover:text-zinc-200 bg-zinc-800 hover:bg-zinc-700 rounded-lg transition-colors"
            >
              Cancelar
            </button>
            <button
              type="submit"
              disabled={loading}
              className="flex-1 px-4 py-2.5 text-sm font-medium text-white bg-indigo-600 hover:bg-indigo-500 disabled:opacity-50 disabled:cursor-not-allowed rounded-lg transition-colors"
            >
              {loading ? "Criando..." : "Criar prancha"}
            </button>
          </div>

        </form>
      </div>
    </div>
  );
}