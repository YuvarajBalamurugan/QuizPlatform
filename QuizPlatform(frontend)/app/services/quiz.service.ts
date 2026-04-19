import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { CreateQuizRequest, Quiz, QuizUpdateById } from '../models/quiz.models';

@Injectable({
  providedIn: 'root'
})
export class QuizService {
  private apiUrl = '/api/quizzes';

  constructor(private http: HttpClient) { }

  createQuiz(request: CreateQuizRequest): Observable<Quiz> {
    return this.http.post<Quiz>(`${this.apiUrl}`, request, { withCredentials: true });
  }

  updateQuiz(id: number, request: QuizUpdateById): Observable<Quiz> {
    return this.http.put<Quiz>(`/api/staff/quiz/${id}`, request, { withCredentials: true });
  }

  deleteQuiz(id: number): Observable<any> {
    return this.http.delete(`${this.apiUrl}/${id}`, { withCredentials: true });
  }

  getQuizById(id: number): Observable<Quiz> {
    return this.http.get<Quiz>(`${this.apiUrl}/${id}`, { withCredentials: true });
  }

  getQuizzesByCourse(courseId: number): Observable<Quiz[]> {
    return this.http.get<Quiz[]>(`${this.apiUrl}/course/${courseId}`, { withCredentials: true });
  }

  publishQuiz(id: number): Observable<Quiz> {
    return this.http.put<Quiz>(`${this.apiUrl}/${id}/publish`, {}, { withCredentials: true });
  }
}
