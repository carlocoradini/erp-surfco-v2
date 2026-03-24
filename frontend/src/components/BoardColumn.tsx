import BoardCard from "./BoardCard";
import type { Column } from "../types/Board";
import { STEP_LABELS } from "../types/Board";

type Props = {
  column: Column;
  refresh: () => void;
};

export default function BoardColumn({ column, refresh }: Props) {
  const label = STEP_LABELS[column.step] ?? column.step;
  const isEmpty = column.boards.length === 0;

  return (
    <div className="w-72 shrink-0 flex flex-col bg-zinc-900 border border-zinc-800 rounded-2xl">

      {/* Column header */}
      <div className="px-4 pt-4 pb-3 flex items-center justify-between">
        <h2 className="font-medium text-zinc-400 text-xs uppercase tracking-wider">
          {label}
        </h2>
        {column.totalBoards > 0 && (
          <span className="text-xs bg-zinc-800 text-zinc-400 font-medium px-2 py-0.5 rounded-full">
            {column.totalBoards}
          </span>
        )}
      </div>

      {/* Cards */}
      <div className="flex flex-col gap-2 px-3 pb-4 overflow-y-auto max-h-[calc(100vh-140px)]">
        {isEmpty ? (
          <p className="text-xs text-zinc-600 text-center py-8">Sem pranchas</p>
        ) : (
          column.boards.map((board) => (
            <BoardCard key={board.id} board={board} refresh={refresh} />
          ))
        )}
      </div>

    </div>
  );
}