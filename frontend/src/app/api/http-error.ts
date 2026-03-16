import { HttpErrorResponse } from '@angular/common/http';
import { ApiError } from '../models/api-error.model';

function isApiError(value: unknown): value is ApiError {
  if (value == null || typeof value !== 'object') return false;
  return 'message' in value && typeof (value as { message?: unknown }).message === 'string';
}

export function getHttpErrorMessage(err: unknown, fallbackMessage: string): string {
  if (err instanceof HttpErrorResponse) {
    const body = err.error;
    if (isApiError(body)) return body.message;
    if (typeof body === 'string' && body.trim().length > 0) return body;
    if (err.message.trim().length > 0) return err.message;
  }

  if (err instanceof Error && err.message.trim().length > 0) return err.message;
  return fallbackMessage;
}
