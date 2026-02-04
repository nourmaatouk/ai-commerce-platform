// src/app/products/add-product/add-product.component.ts
import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { ProductService } from '../product.service';
import { Product } from '../product.model';

@Component({
  selector: 'app-add-product',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './add-product.component.html',
  styleUrls: ['./add-product.component.css']
})
export class AddProductComponent {

  private productService = inject(ProductService);
  private router: Router = inject(Router);

  newProduct: Partial<Product> = {
    nom: '',
    prix: 0,
    description: ''
  };

  addProduct() {
    if (!this.newProduct.nom || !this.newProduct.prix) return;

    const product: Product = {
      nom: this.newProduct.nom!,
      prix: this.newProduct.prix!,
      description: this.newProduct.description || ''
    };

    this.productService.createProduct(product).subscribe(() => {
      this.newProduct = { nom: '', prix: 0, description: '' };
      alert('Product added successfully!');
      this.router.navigate(['/products']);
    });
  }
}
