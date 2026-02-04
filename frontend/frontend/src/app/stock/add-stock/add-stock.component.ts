import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { StockService } from '../stock.service';
import { Stock } from '../stock.model';
@Component({
  selector: 'app-add-stock',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './add-stock.component.html',
  styleUrl: './add-stock.component.css'
})
export class AddStockComponent {
  
    private stockService = inject(StockService);
    private router: Router = inject(Router);
  
    newStock: Partial<Stock> = {
      productName: '',
      quantity: 0
    };
  
    addStock() {
      if (!this.newStock.productName || !this.newStock.quantity) return;
  
      const stock: Stock = {
        productName: this.newStock.productName!,
        quantity: this.newStock.quantity!
      };

      this.stockService.createStock(stock).subscribe(() => {
        this.newStock = { productName: '', quantity: 0 };
        alert('Stock added successfully!');
        this.router.navigate(['/stock']);
      });
    }

}
