export type Board = {
  id: number;
  model: string;
  specifications: string | null;
  currentStep: string;
  clientName: string;
  clientId: number;
  createdAt: string; // ISO string from backend, parse with new Date() when displaying
};

export type Column = {
  step: string;
  totalBoards: number;
  boards: Board[];
};

// Maps backend enum values to Portuguese display labels
export const STEP_LABELS: Record<string, string> = {
  CUTTING:       "Corte",
  SHAPING:       "Shaping",
  LAMINATION:    "Laminação",
  SANDING:       "Lixamento",
  FINISHING:     "Acabamento",
  QUALITY_CHECK: "Controle de qualidade",
  DONE:          "Concluído",
};

// The last step — used to hide the advance button
export const LAST_STEP = "DONE";