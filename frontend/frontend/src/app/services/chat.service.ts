import { Injectable } from '@angular/core';
import { HttpClient, HttpParams, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';
import { AuthService } from './auth.service';

@Injectable({
  providedIn: 'root'
})
export class ChatService {
  private API_URL = 'http://localhost:8083';

  constructor(private http: HttpClient, private authService: AuthService) {}

  ask(message: string): Observable<string> {
    const token = this.authService.getToken();
    const headers = new HttpHeaders({
      'Authorization': `Bearer ${token || ''}`
    });
    const params = new HttpParams().set('message', message);

    return this.http.get(`${this.API_URL}/ask`, { params, headers, responseType: 'text' });
  }
}
