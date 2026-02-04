import { Component, ElementRef, ViewChild, AfterViewChecked } from '@angular/core';
import { Router } from '@angular/router';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ChatService } from '../../services/chat.service';

interface Message {
  text: string;
  isUser: boolean;
}

@Component({
  selector: 'app-chat',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './chat.component.html',
  styleUrls: ['./chat.component.css']
})
export class ChatComponent implements AfterViewChecked {
  @ViewChild('scrollContainer') private scrollContainer!: ElementRef;

  messages: Message[] = [
    { text: "Hello! I'm your Smart Commerce Assistant. How can I help you today?", isUser: false }
  ];
  userInput = '';
  isTyping = false;

  constructor(private chatService: ChatService, private router: Router) {}

  ngAfterViewChecked() {
    this.scrollToBottom();
  }

  scrollToBottom(): void {
    try {
      this.scrollContainer.nativeElement.scrollTop = this.scrollContainer.nativeElement.scrollHeight;
    } catch (err) {}
  }

 sendMessage() {
  if (!this.userInput.trim()) return;

  const userQuery = this.userInput;
  this.messages.push({ text: userQuery, isUser: true });
  this.userInput = '';
  this.isTyping = true;

  this.chatService.ask(userQuery).subscribe({
    next: (res: string) => {
      // Supprimer toutes les occurrences de "Assistant" et concaténer en un seul message
      const cleanedResponse = res.replace(/Assistant\s*/g, '').trim();

      this.messages.push({ text: cleanedResponse, isUser: false });
      this.isTyping = false;
    },
    error: (err) => {
      console.error(err);
      this.messages.push({ text: "Erreur de connexion au serveur", isUser: false });
      this.isTyping = false;
    }
  });
}

  goToProducts() {
    this.router.navigate(['/products']);
  }

  goToStock() {
    this.router.navigate(['/stock']);
  }


}
