import { Routes } from '@angular/router';

export const routes: Routes = [
  { path: '', redirectTo: 'login', pathMatch: 'full' },
  { path: 'login', loadComponent: () => import('./pages/login/login.component').then(m => m.LoginComponent) },
  { path: 'chat', loadComponent: () => import('./pages/chat/chat.component').then(m => m.ChatComponent) },
  {
    path: 'admin',
    loadComponent: () => import('./pages/admin/admin.component').then(m => m.AdminComponent),
  },
      {
        path: 'products',
        loadComponent: () => import('./products/product-list/product-list.component')
          .then(m => m.ProductListComponent)
      },
      {
        path: 'add-product',
        loadComponent: () => import('./products/add-product/add-product.component')
          .then(m => m.AddProductComponent)
      },
      {
        path: 'stock',
        loadComponent: () => import('./stock/stock-list/stock-list.component')
          .then(m => m.StockListComponent)
      },
      { path: 'add-stock', loadComponent: () => import('./stock/add-stock/add-stock.component').then(m => m.AddStockComponent) }
      
  ];