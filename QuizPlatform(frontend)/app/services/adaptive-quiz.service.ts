import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { QuestionShowResponse } from '../models/question.models';
import { AnswerDto } from '../models/question.models';

@Injectable({
    providedIn: 'root'
})
export class AdaptiveQuizService {
    private apiUrl = '/api/adaptive';

    constructor(private http: HttpClient) { }

    startQuiz(userId: number, quizId: number): Observable<QuestionShowResponse> {
        return this.http.post<QuestionShowResponse>(`${this.apiUrl}/start/${quizId}/${userId}`, {}, {
            withCredentials: true
        });
    }

    getNextQuestion(userId: number, answer: AnswerDto): Observable<QuestionShowResponse> {
        return this.http.post<QuestionShowResponse>(`${this.apiUrl}/next/${userId}`, answer, {
            withCredentials: true
        });
    }

    submitAnswer(userId: number, answer: AnswerDto): Observable<any> {
        return this.http.post<any>(`${this.apiUrl}/submit/${userId}`, answer, {
            withCredentials: true
        });
    }
}
