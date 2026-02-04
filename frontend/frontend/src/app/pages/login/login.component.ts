import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService } from '../../services/auth.service';
// @ts-ignore
import { jwtDecode } from 'jwt-decode';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css']
})
export class LoginComponent {
  
  username = '';
  password = '';
  errorMessage = '';

  constructor(
    private authService: AuthService,
    private router: Router
  ) {}

  goToAddProduct() {
    this.router.navigate(['/add-product']);
  }
  

  login() {
    this.authService.login(this.username, this.password).subscribe({
  next: (token: string) => {
    this.authService.saveToken(token); // maintenant ça marche
    const decoded: any = jwtDecode(token);
    const role = decoded.roles[0];

    if (role === 'ROLE_ADMIN') {
      this.router.navigate(['/admin']);
    } else {
      this.router.navigate(['/chat']);
    }
  },
  error: () => {
    this.errorMessage = 'Username ou password incorrect';
  }
});

  }

}
