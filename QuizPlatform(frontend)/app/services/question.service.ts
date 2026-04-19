import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { CreateQuestionRequest, Question, UpdateQuestionRequest } from '../models/question.models';

@Injectable({
  providedIn: 'root'
})
export class QuestionService {
  private apiUrl = '/api/questions';

  constructor(private http: HttpClient) { }

  addQuestion(request: CreateQuestionRequest): Observable<Question> {
    return this.http.post<Question>(`${this.apiUrl}`, request, { withCredentials: true });
  }

  updateQuestion(id: number, request: UpdateQuestionRequest): Observable<Question> {
    return this.http.put<Question>(`/api/staff/question/${id}`, request, { withCredentials: true });
  }

  deleteQuestion(id: number): Observable<any> {
    return this.http.delete(`${this.apiUrl}/${id}`, { withCredentials: true, responseType: 'text' });
  }

  getQuestionsByQuiz(quizId: number): Observable<Question[]> {
    return this.http.get<Question[]>(`${this.apiUrl}/quiz/${quizId}`, { withCredentials: true });
  }
}
