import { Component, OnInit, inject } from '@angular/core';
import { Router } from '@angular/router';
import { CommonModule } from '@angular/common';
import { Product } from '../product.model';
import { ProductService } from '../product.service';

@Component({
  selector: 'app-product-list',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './product-list.component.html',
  styleUrls: ['./product-list.component.css']
})
export class ProductListComponent implements OnInit {

  private productService = inject(ProductService);
  private router = inject(Router);

  products: Product[] = [];

  ngOnInit(): void {
    this.loadProducts();
  }

  goToAddProduct() {
    this.router.navigate(['/add-product']);
  }

  goToStock() {
    this.router.navigate(['/stock']);
  }

  /** Load all products from the backend */
  loadProducts(): void {
    this.productService.getAllProducts().subscribe({
      next: (data) => this.products = data,
      error: (err) => console.error('Error loading products', err)
    });
  }

  /** Delete a product */
  deleteProduct(product: Product): void {
    if (!confirm(`Are you sure you want to delete "${product.nom}"?`)) return;

    this.productService.deleteProduct(product).subscribe({
      next: () => {
        this.loadProducts(); // reload list
      },
      error: (err) => console.error('Error deleting product', err)
    });
  }
}
