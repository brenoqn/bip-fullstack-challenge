export interface Beneficio {
  id: number;
  nome: string;
  descricao?: string | null;
  valor: number;
  ativo?: boolean | null;
  version?: number | null;
}

export interface CreateBeneficioPayload {
  nome: string;
  descricao?: string | null;
  valor: number;
  ativo: boolean;
}

export interface UpdateBeneficioPayload {
  nome: string;
  descricao?: string | null;
  valor: number;
  ativo: boolean;
}

export interface TransferPayload {
  fromId: number;
  toId: number;
  amount: number;
}
