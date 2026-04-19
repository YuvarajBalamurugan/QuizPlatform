import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService } from '../../services/auth.service';
import { LoginRequest, Role } from '../../models/auth.models';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css']
})
export class LoginComponent {
  loginRequest: LoginRequest = { username: '', password: '' };
  errorMessage: string = '';
  loading: boolean = false;
  showForgotPassword = false;
  forgotPasswordRequest = {
    username: '',
    secretAnswer: '',
    newPassword: ''
  };
  secretQuestion: string = '';
  successMessage: string = '';

  constructor(private authService: AuthService, private router: Router) { }

  login() {
    this.loading = true;
    this.errorMessage = '';
    this.successMessage = '';
    this.authService.login(this.loginRequest).subscribe({
      next: (response) => {
        this.loading = false;
        if (response.role === Role.ADMIN) {
          this.router.navigate(['/admin']);
        } else if (response.role === Role.STAFF) {
          this.router.navigate(['/staff']);
        } else if (response.role === Role.STUDENT) {
          this.router.navigate(['/student']);
        }
      },
      error: (err) => {
        this.loading = false;
        this.errorMessage = 'Invalid username or password';
        console.error('Login error', err);
      }
    });
  }

  toggleForgotPassword() {
    this.showForgotPassword = !this.showForgotPassword;
    this.errorMessage = '';
    this.successMessage = '';
    this.secretQuestion = '';
  }

  onUsernameBlur() {
    if (this.forgotPasswordRequest.username) {
      this.authService.getSecretQuestion(this.forgotPasswordRequest.username).subscribe({
        next: (q) => this.secretQuestion = q,
        error: () => this.secretQuestion = 'User not found or question not set'
      });
    }
  }

  resetPassword() {
    this.loading = true;
    this.errorMessage = '';
    this.successMessage = '';
    this.authService.resetPassword(this.forgotPasswordRequest).subscribe({
      next: (msg) => {
        this.loading = false;
        this.successMessage = msg;
        setTimeout(() => this.toggleForgotPassword(), 3000);
      },
      error: (err) => {
        this.loading = false;
        this.errorMessage = err.error || 'Failed to reset password. Check your answer.';
      }
    });
  }
}
