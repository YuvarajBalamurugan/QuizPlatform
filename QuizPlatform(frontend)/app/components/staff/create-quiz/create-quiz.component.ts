import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { QuizService } from '../../../services/quiz.service';
import { CourseService } from '../../../services/course.service';
import { AuthService } from '../../../services/auth.service';
import { CreateQuizRequest } from '../../../models/quiz.models';
import { Course } from '../../../models/course.models';

@Component({
  selector: 'app-create-quiz',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './create-quiz.component.html',
  styleUrls: ['./create-quiz.component.css']
})
export class CreateQuizComponent implements OnInit {
  quizRequest: CreateQuizRequest = {
    title: '',
    duration: 0,
    totalMarks: 0,
    courseId: 0
  };
  courses: Course[] = [];
  message: string = '';
  error: string = '';

  constructor(
    private quizService: QuizService,
    private courseService: CourseService,
    private authService: AuthService
  ) { }

  ngOnInit(): void {
    this.loadCourses();
  }

  loadCourses() {
    const staffId = this.authService.getUserId();
    if (!staffId) return;
    this.courseService.getCoursesByManagerId(staffId).subscribe({
      next: (data) => this.courses = data,
      error: (err) => console.error(err)
    });
  }

  onSubmit() {
    this.message = '';
    this.error = '';

    this.quizService.createQuiz(this.quizRequest).subscribe({
      next: (res) => {
        this.message = 'Quiz created successfully';
        this.quizRequest = { title: '', duration: 0, totalMarks: 0, courseId: 0 };
      },
      error: (err) => {
        this.error = 'Failed to create quiz.';
        console.error(err);
      }
    });
  }
}
