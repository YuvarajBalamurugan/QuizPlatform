import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { BehaviorSubject, Observable, tap } from 'rxjs';
import { LoginRequest, LoginResponse, Role, User, UpdatePasswordRequest, ForgotPasswordRequest } from '../models/auth.models';
import { Router } from '@angular/router';

@Injectable({
  providedIn: 'root'
})
export class AuthService {
  private apiUrl = '/api/auth';
  private userSubject = new BehaviorSubject<User | null>(null);
  public user$ = this.userSubject.asObservable();

  constructor(private http: HttpClient, private router: Router) {
    this.restoreSession();
  }

  login(credentials: LoginRequest): Observable<LoginResponse> {
    return this.http.post<LoginResponse>(`${this.apiUrl}/login`, credentials, { withCredentials: true }).pipe(
      tap(response => {
        if (response && response.role) {
          const user: User = {
            id: response.userid,
            username: response.username,
            role: response.role
          };
          this.setUser(user);
        }
      })
    );
  }

  logout(): void {
    this.http.post(`${this.apiUrl}/logout`, {}, { withCredentials: true, responseType: 'text' }).subscribe(() => {
      this.clearUser();
      this.router.navigate(['/login']);
    });
  }

  updatePassword(request: UpdatePasswordRequest): Observable<string> {
    const role = this.getRole();
    let endpoint = '';

    // Note: Request body matches backend DTO (username, currentPassword, newPassword)

    if (role === Role.ADMIN) {
      endpoint = '/api/admin/updatePassword';
    } else if (role === Role.STAFF) {
      endpoint = '/api/staff/updatePassword';
    } else if (role === Role.STUDENT) {
      endpoint = '/api/student/updatePassword';
    } else {
      throw new Error('User role not identified for password update');
    }

    return this.http.put<string>(endpoint, request, { withCredentials: true, responseType: 'text' as 'json' });
  }

  private setUser(user: User): void {
    sessionStorage.setItem('user', JSON.stringify(user));
    this.userSubject.next(user);
  }

  private clearUser(): void {
    sessionStorage.removeItem('user');
    this.userSubject.next(null);
  }

  private restoreSession(): void {
    const userStr = sessionStorage.getItem('user');
    if (userStr) {
      this.userSubject.next(JSON.parse(userStr));
    }
  }

  isLoggedIn(): boolean {
    return !!this.userSubject.value;
  }

  getRole(): Role | null {
    return this.userSubject.value?.role || null;
  }

  getUserId(): number | undefined {
    return this.userSubject.value?.id;
  }

  getSecretQuestion(username: string): Observable<string> {
    return this.http.get(`${this.apiUrl}/secret-question/${username}`, { responseType: 'text' });
  }

  resetPassword(request: ForgotPasswordRequest): Observable<string> {
    return this.http.post(`${this.apiUrl}/reset-password`, request, { responseType: 'text' });
  }

  getUsername(): string | undefined {
    return this.userSubject.value?.username;
  }
}
