import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { ResultResponseDTO, ResultRequestDTO } from '../models/result.models';

@Injectable({
  providedIn: 'root'
})
export class ResultService {
  private apiUrl = '/api/result';

  constructor(private http: HttpClient) { }

  submitResult(result: ResultRequestDTO): Observable<ResultResponseDTO> {
    return this.http.post<ResultResponseDTO>(`${this.apiUrl}`, result, { withCredentials: true });
  }

  getResultsByUser(userId: number): Observable<ResultResponseDTO[]> {
    return this.http.get<ResultResponseDTO[]>(`${this.apiUrl}/user/${userId}`, { withCredentials: true });
  }

  getResultsByQuiz(quizId: number): Observable<ResultResponseDTO[]> {
    return this.http.get<ResultResponseDTO[]>(`${this.apiUrl}/quiz/${quizId}`, { withCredentials: true });
  }

  getAllResults(): Observable<ResultResponseDTO[]> {
    return this.http.get<ResultResponseDTO[]>(`${this.apiUrl}`, { withCredentials: true });
  }

  getResultById(id: number): Observable<ResultResponseDTO> {
    return this.http.get<ResultResponseDTO>(`${this.apiUrl}/${id}`, { withCredentials: true });
  }

  getResultsByStaffStudents(staffId: number): Observable<ResultResponseDTO[]> {
    return this.http.get<ResultResponseDTO[]>(`/api/staff/results/students/${staffId}`, { withCredentials: true });
  }
}
