import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { AvailableCoursesComponent } from '../student/available-courses/available-courses.component';
import { ViewResultsComponent } from '../student/view-results/view-results.component';
import { TakeQuizComponent } from '../student/take-quiz/take-quiz.component';

@Component({
  selector: 'app-student-dashboard',
  standalone: true,
  imports: [CommonModule, AvailableCoursesComponent, ViewResultsComponent, TakeQuizComponent],
  templateUrl: './student-dashboard.component.html',
  styleUrls: ['./student-dashboard.component.css']
})
export class StudentDashboardComponent {
  currentView: 'courses' | 'results' | 'quiz' = 'courses';
  quizIdToTake: number | null = null;

  showCourses() {
    this.currentView = 'courses';
    this.quizIdToTake = null;
  }

  showResults() {
    this.currentView = 'results';
    this.quizIdToTake = null;
  }

  onQuizStart(quizId: number) {
    this.quizIdToTake = quizId;
    this.currentView = 'quiz';
  }
}
