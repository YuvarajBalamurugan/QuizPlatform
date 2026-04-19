import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { AuthService } from '../../services/auth.service';
import { UpdatePasswordRequest } from '../../models/auth.models';
import { Router } from '@angular/router';

@Component({
    selector: 'app-change-password',
    standalone: true,
    imports: [CommonModule, FormsModule],
    template: `
    <div class="password-container">
      <h3>Change Password</h3>
      <div *ngIf="message" class="alert">{{ message }}</div>
      <div *ngIf="error" class="error">{{ error }}</div>
      
      <form (ngSubmit)="onSubmit()">
        <div class="form-group">
          <label>Username</label>
          <input type="text" [(ngModel)]="username" name="username" readonly disabled>
        </div>
        
        <div class="form-group">
          <label>Current Password</label>
          <input type="password" [(ngModel)]="currentPassword" name="currentPassword" required>
        </div>
        
        <div class="form-group">
          <label>New Password</label>
          <input type="password" [(ngModel)]="newPassword" name="newPassword" required>
        </div>
        
        <button type="submit" [disabled]="loading">Update Password</button>
      </form>
    </div>
  `,
    styles: [`
    .password-container {
      max-width: 400px;
      margin: 2rem auto;
      padding: 2rem;
      border: 1px solid #ddd;
      border-radius: 8px;
    }
    .form-group {
      margin-bottom: 1rem;
    }
    label {
      display: block;
      margin-bottom: 0.5rem;
    }
    input {
      width: 100%;
      padding: 0.5rem;
    }
    button {
      width: 100%;
      padding: 0.75rem;
      background: #007bff;
      color: white;
      border: none;
      cursor: pointer;
    }
    button:disabled {
      background: #ccc;
    }
    .alert {
      color: green;
      background: #e6fffa;
      padding: 0.5rem;
      margin-bottom: 1rem;
    }
    .error {
      color: red;
      background: #ffe6e6;
      padding: 0.5rem;
      margin-bottom: 1rem;
    }
  `]
})
export class ChangePasswordComponent implements OnInit {
    username: string = '';
    currentPassword: string = '';
    newPassword: string = '';
    message: string = '';
    error: string = '';
    loading: boolean = false;

    constructor(private authService: AuthService, private router: Router) { }

    ngOnInit(): void {
        const user = this.authService.getUsername();
        if (user) {
            this.username = user;
        } else {
            this.error = 'Not logged in';
            this.router.navigate(['/login']);
        }
    }

    onSubmit() {
        if (!this.currentPassword || !this.newPassword) {
            this.error = 'Please fill all fields';
            return;
        }

        this.loading = true;
        this.message = '';
        this.error = '';

        const request: UpdatePasswordRequest = {
            username: this.username,
            currentPassword: this.currentPassword,
            newPassword: this.newPassword
        };

        this.authService.updatePassword(request).subscribe({
            next: (response) => {
                this.message = response || 'Password updated successfully';
                this.loading = false;
                this.currentPassword = '';
                this.newPassword = '';
            },
            error: (err) => {
                console.error(err);
                this.error = err.error || 'Failed to update password';
                this.loading = false;
            }
        });
    }
}
