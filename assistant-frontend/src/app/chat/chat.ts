import { ChangeDetectorRef, Component } from '@angular/core';
import { ChatService } from '../services/chat';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-chat',
  imports: [CommonModule],
  templateUrl: './chat.html',
  styleUrl: './chat.css',
})
export class Chat {

  constructor(private chatService: ChatService,
     private cdr: ChangeDetectorRef
  ) {}

  messages : {
    sender:'user' | 'assistant';
    text:string;
  }[] = [];

  sendMessage(message: string):void {
    if (!message.trim()) {
      return; // No enviar mensajes vacíos
    }
    this.messages.push({ sender: 'user', text: message });
    this.chatService.sendMessage(message).subscribe({
      next: (response) => {
        console.log('RESPUESTA RECIBIDA:', response);
        this.messages.push({ sender: 'assistant', text: response.response });
        console.log('MENSAJES:', this.messages);
        this.cdr.detectChanges(); // Forzar la detección de cambios
      },
      error: (error) => {
        console.error('Error al enviar el mensaje:', error);
      }
    });
  }

}
