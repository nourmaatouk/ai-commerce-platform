import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, tap } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class AuthService {

  private API_URL = 'http://localhost:8083/api';

  constructor(private http: HttpClient) {}

  // Login et stockage automatique du token
 login(username: string, password: string) {
  return this.http.post(`${this.API_URL}/login`, 
    { username, password }, 
    { responseType: 'text' } // ← important
  );
}


  saveToken(token: string) {
    localStorage.setItem('token', token);
  }

  getToken(): string | null {
    return localStorage.getItem('token');
  }

  logout() {
    localStorage.removeItem('token'); // supprime uniquement le token
  }

  isLoggedIn(): boolean {
    return !!this.getToken();
  }
}
