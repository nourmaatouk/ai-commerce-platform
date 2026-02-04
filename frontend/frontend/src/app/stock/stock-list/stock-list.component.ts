import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Stock } from '../stock.model';
import { StockService} from '../stock.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-stock-list',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './stock-list.component.html',
  styleUrl: './stock-list.component.css'
})
export class StockListComponent {
  private stockService = inject(StockService);
  private router = inject(Router);

  stocks: Stock[] = [];
  ngOnInit(): void {
    this.loadStocks();
  }
  /** Load all stocks from the backend */
  loadStocks(): void {
    this.stockService.getAllStocks().subscribe({
      next: (data) => this.stocks = data,
      error: (err) => console.error('Error loading stocks', err)
    });
  }
  /** Delete a stock */
  deleteStock(stock: Stock): void {
    if (!confirm(`Are you sure you want to delete stock for "${stock.productName}"?`)) return;
    this.stockService.deleteStock(stock.productName).subscribe({
      next: () => {
        this.loadStocks(); // reload list
      },
      error: (err) => console.error('Error deleting stock', err)
    });
  }

  goToAddStock() {
    this.router.navigate(['/add-stock']);
  }
}