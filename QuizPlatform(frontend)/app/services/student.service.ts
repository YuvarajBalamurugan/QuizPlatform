import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { map } from 'rxjs/operators';
import { Course } from '../models/course.models';
import { UpdatePasswordRequest } from '../models/auth.models';

@Injectable({
  providedIn: 'root'
})
export class StudentService {
  private apiUrl = '/api/student';

  constructor(private http: HttpClient) { }

  getAllCourses(): Observable<Course[]> {
    return this.http.get<any>(`${this.apiUrl}/viewall-course`, { withCredentials: true }).pipe(
      map(res => {
        const data = res.data || res;
        return Array.isArray(data) ? data : [];
      })
    );
  }

  enrollCourse(studentId: number, courseId: number): Observable<any> {
    return this.http.post(`${this.apiUrl}/enroll/${studentId}/${courseId}`, {}, { withCredentials: true });
  }

  getEnrolledCourses(studentId: number): Observable<Course[]> {
    return this.http.get<any>(`${this.apiUrl}/readAllEnrollCourse/${studentId}`, { withCredentials: true }).pipe(
      map(res => {
        const data = res.data || res;
        if (Array.isArray(data)) {
          // Flatten CourseEnroll objects to just Course objects
          return data.map(enroll => enroll.courseid);
        }
        return [];
      })
    );
  }

  getCourseById(courseId: number): Observable<Course> {
    return this.http.get<Course>(`${this.apiUrl}/readCourse/${courseId}`, { withCredentials: true });
  }

  updatePassword(request: UpdatePasswordRequest): Observable<string> {
    return this.http.put<string>(`${this.apiUrl}/updatePassword`, request, { withCredentials: true, responseType: 'text' as 'json' });
  }
}
