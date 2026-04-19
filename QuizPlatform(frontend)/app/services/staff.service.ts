import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { map } from 'rxjs/operators';
import { User, UpdatePasswordRequest } from '../models/auth.models';
import { CreateStudentRequest, StudentDataResponse } from '../models/staff.models';

@Injectable({
  providedIn: 'root'
})
export class StaffService {
  private apiUrl = '/api/staff';

  constructor(private http: HttpClient) { }

  createStudent(request: CreateStudentRequest): Observable<User> {
    return this.http.post<User>(`${this.apiUrl}/create-student`, request, { withCredentials: true });
  }

  getAllStudents(): Observable<StudentDataResponse[]> {
    return this.http.get<any>(`${this.apiUrl}/viewall-student`, { withCredentials: true }).pipe(
      map(res => {
        const data = res.data || res;
        return Array.isArray(data) ? data : [];
      })
    );
  }

  getStudentsByStaffId(id: number): Observable<StudentDataResponse[]> {
    return this.http.get<any>(`${this.apiUrl}/viewStudentByStaffId/${id}`, { withCredentials: true }).pipe(
      map(res => {
        const data = res.data || res;
        return Array.isArray(data) ? data : [];
      })
    );
  }

  getStudentById(id: number): Observable<StudentDataResponse> {
    return this.http.get<StudentDataResponse>(`${this.apiUrl}/view-student/${id}`, { withCredentials: true });
  }

  activateStudent(id: number): Observable<StudentDataResponse> {
    return this.http.put<StudentDataResponse>(`${this.apiUrl}/activate/${id}`, {}, { withCredentials: true });
  }

  deactivateStudent(id: number): Observable<StudentDataResponse> {
    return this.http.put<StudentDataResponse>(`${this.apiUrl}/deactivate/${id}`, {}, { withCredentials: true });
  }

  updatePassword(request: UpdatePasswordRequest): Observable<string> {
    return this.http.put<string>(`${this.apiUrl}/updatePassword`, request, { withCredentials: true, responseType: 'text' as 'json' });
  }
}
