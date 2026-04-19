import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { map } from 'rxjs/operators';
import { Course, CourseCreationRequest, CourseDataByCourseIdResponse, CourseUpdateRequest } from '../models/course.models';

@Injectable({
  providedIn: 'root'
})
export class CourseService {
  private apiUrl = '/api/courses';

  constructor(private http: HttpClient) { }

  createCourse(course: CourseCreationRequest): Observable<Course> {
    return this.http.post<Course>(`${this.apiUrl}/create`, course, { withCredentials: true });
  }

  getCoursesByManagerId(staffId: number): Observable<Course[]> {
    return this.http.get<any>(`${this.apiUrl}/manager/${staffId}`, { withCredentials: true }).pipe(
      map(res => {
        const data = res.data || res;
        return Array.isArray(data) ? data : [];
      })
    );
  }

  getCourseById(id: number): Observable<CourseDataByCourseIdResponse> {
    return this.http.get<CourseDataByCourseIdResponse>(`${this.apiUrl}/${id}`, { withCredentials: true });
  }

  updateCourse(id: number, course: CourseUpdateRequest): Observable<Course> {
    return this.http.put<Course>(`${this.apiUrl}/${id}`, course, { withCredentials: true });
  }

  deleteCourse(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`, { withCredentials: true });
  }
}
