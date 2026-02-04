import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Stock } from './stock.model';
import { AuthService } from '../services/auth.service';

@Injectable({
  providedIn: 'root'
})
export class StockService {

  private readonly apiUrl = 'http://localhost:8083/api/stock';

  constructor(private http: HttpClient, private authService: AuthService) {}

  /** Build headers with token */
  private getHeaders(): HttpHeaders {
    const token = this.authService.getToken();
    return new HttpHeaders({
      'Authorization': `Bearer ${token || ''}`,
      'Content-Type': 'application/json'
    });
  }

 
  getAllStocks(): Observable<Stock[]> {
    return this.http.get<Stock[]>(this.apiUrl, { headers: this.getHeaders() });
  }



  /** POST: create product */
  createStock(stock: Stock): Observable<Stock> {
    return this.http.post<Stock>(`${this.apiUrl}/add`, stock, { headers: this.getHeaders() });
  }

 

  /** DELETE: delete product */
  deleteStock(name: string): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/delete`, { 
      headers: this.getHeaders(),
      body: name 
    });
  }
    
}
