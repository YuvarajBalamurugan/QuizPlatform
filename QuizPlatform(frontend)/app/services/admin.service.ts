import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { map } from 'rxjs/operators';
import { CreateStaffRequest } from '../models/admin.models';
import { User, UpdatePasswordRequest } from '../models/auth.models';

@Injectable({
  providedIn: 'root'
})
export class AdminService {
  private apiUrl = '/api/admin';

  constructor(private http: HttpClient) { }

  createStaff(staff: CreateStaffRequest): Observable<User> {
    return this.http.post<User>(`${this.apiUrl}/create-staff`, staff, { withCredentials: true });
  }

  getAllStaff(): Observable<User[]> {
    return this.http.get<User[]>(`${this.apiUrl}/viewall-staff`, { withCredentials: true });
  }

  getStaffById(id: number): Observable<User> {
    return this.http.get<User>(`${this.apiUrl}/view-staff/${id}`, { withCredentials: true });
  }


  activateStaff(id: number): Observable<User> {
    return this.http.put<User>(`${this.apiUrl}/activate/${id}`, {}, { withCredentials: true });
  }

  deactivateStaff(id: number): Observable<User> {
    return this.http.put<User>(`${this.apiUrl}/deactivate/${id}`, {}, { withCredentials: true });
  }

  updatePassword(request: UpdatePasswordRequest): Observable<string> {
    return this.http.put<string>(`${this.apiUrl}/updatePassword`, request, { withCredentials: true, responseType: 'text' as 'json' });
  }
}
