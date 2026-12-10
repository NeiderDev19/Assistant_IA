import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs/internal/Observable';

export interface ChatResponse {
  response: string;
  inputTokens: number;
  outputTokens: number;
  totalTokens: number;
  totalCost: number;
}

@Injectable({
  providedIn: 'root',
})
export class ChatService {

  private apiUrl = 'http://localhost:8080/api/chat'; // Cambia esto a la URL de tu backend

  constructor(private http: HttpClient) {}

  sendMessage(mesagge:string):Observable<ChatResponse> {
    return this.http.post<ChatResponse>(this.apiUrl, { message: mesagge });
  }
  
}
