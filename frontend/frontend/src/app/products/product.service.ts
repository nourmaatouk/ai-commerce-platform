import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Product } from './product.model';
import { AuthService } from '../services/auth.service';

@Injectable({
  providedIn: 'root'
})
export class ProductService {

  private readonly apiUrl = 'http://localhost:8083/api/products';

  constructor(private http: HttpClient, private authService: AuthService) {}

  /** Build headers with token */
  private getHeaders(): HttpHeaders {
    const token = this.authService.getToken();
    return new HttpHeaders({
      'Authorization': `Bearer ${token || ''}`,
      'Content-Type': 'application/json'
    });
  }

  /** GET: all products */
  getAllProducts(): Observable<Product[]> {
    return this.http.get<Product[]>(this.apiUrl, { headers: this.getHeaders() });
  }

  /** GET: product by name */
  getProductByName(name: string): Observable<Product> {
    return this.http.get<Product>(`${this.apiUrl}/${name}`, { headers: this.getHeaders() });
  }

  /** POST: create product */
  createProduct(product: Product): Observable<Product> {
    return this.http.post<Product>(`${this.apiUrl}/create`, product, { headers: this.getHeaders() });
  }

  /** PUT: update product */
  updateProduct(product: Product): Observable<Product> {
    return this.http.put<Product>(`${this.apiUrl}/update`, product, { headers: this.getHeaders() });
  }

  /** DELETE: delete product */
  deleteProduct(product: Product): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/delete`, { 
      headers: this.getHeaders(),
      body: product 
    });
  }
}
