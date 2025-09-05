export interface Tarefa {
  id?: number;
  data: string;
  categoriaId: number;
  categoriaNome?: string;
  descricao?: string;
  tempoGasto: string;
  estudanteId: number;
  cursoId: number;
  cursoNome?: string;
}

