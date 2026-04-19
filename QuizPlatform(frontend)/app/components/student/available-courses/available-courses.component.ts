import { Component, EventEmitter, OnInit, Output } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { StudentService } from '../../../services/student.service';
import { CourseService } from '../../../services/course.service';
import { AuthService } from '../../../services/auth.service';
import { QuizService } from '../../../services/quiz.service';
import { Course } from '../../../models/course.models';
import { Quiz } from '../../../models/quiz.models';

@Component({
  selector: 'app-available-courses',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './available-courses.component.html',
  styleUrls: ['./available-courses.component.css']
})
export class AvailableCoursesComponent implements OnInit {
  allCourses: Course[] = [];
  enrolledCourses: Course[] = [];
  selectedCourseQuizzes: Quiz[] = [];
  selectedCourseId: number | null = null;
  message: string = '';
  searchCourseId: number | null = null;
  searchResult: Course | null = null;
  searched: boolean = false;

  @Output() startQuiz = new EventEmitter<number>();

  constructor(
    private studentService: StudentService,
    private authService: AuthService,
    private quizService: QuizService
  ) { }

  ngOnInit(): void {
    this.loadData();
  }

  loadData() {
    const userId = this.authService.getUserId();
    if (userId) {
      this.studentService.getEnrolledCourses(userId).subscribe(data => this.enrolledCourses = data);
    }
    // We don't load allCourses by default as per requirement "Only fetch searched course"
  }

  searchCourse() {
    if (!this.searchCourseId) return;
    this.searched = true;
    this.studentService.getCourseById(this.searchCourseId).subscribe({
      next: (course) => {
        this.searchResult = course;
      },
      error: () => {
        this.searchResult = null;
      }
    });
  }

  enroll(courseId: number) {
    const userId = this.authService.getUserId();
    if (!userId) {
      this.message = 'Error: User not found';
      return;
    }
    this.studentService.enrollCourse(userId, courseId).subscribe({
      next: () => {
        this.message = 'Enrolled successfully';
        this.searchResult = null; // Clear search result after success
        this.searched = false;
        this.loadData();
      },
      error: (err) => {
        console.error(err);
        this.message = 'Enrollment failed. Please try again later.';
      }
    });
  }

  isEnrolled(courseId: number): boolean {
    return this.enrolledCourses.some(c => c.courseId === courseId);
  }

  viewQuizzes(courseId: number) {
    this.selectedCourseId = courseId;
    this.quizService.getQuizzesByCourse(courseId).subscribe(data => {
      this.selectedCourseQuizzes = data.filter(q => q.published); // Only show published quizzes
    });
  }

  takeQuiz(quizId: number) {
    this.startQuiz.emit(quizId);
  }
}
