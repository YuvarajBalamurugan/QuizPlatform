import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ManageStudentsComponent } from '../staff/manage-students/manage-students.component';
import { CreateStudentComponent } from '../staff/create-student/create-student.component';
import { ManageCoursesComponent } from '../staff/manage-courses/manage-courses.component';
import { CreateCourseComponent } from '../staff/create-course/create-course.component';
import { ManageQuizzesComponent } from '../staff/manage-quizzes/manage-quizzes.component';
import { CreateQuizComponent } from '../staff/create-quiz/create-quiz.component';

@Component({
  selector: 'app-staff-dashboard',
  standalone: true,
  imports: [
    CommonModule,
    ManageStudentsComponent,
    CreateStudentComponent,
    ManageCoursesComponent,
    CreateCourseComponent,
    ManageQuizzesComponent,
    CreateQuizComponent
  ],
  templateUrl: './staff-dashboard.component.html',
  styleUrls: ['./staff-dashboard.component.css']
})
export class StaffDashboardComponent {
  currentView: 'students' | 'courses' | 'quizzes' = 'students';
  subView: 'list' | 'create' = 'list';

  setView(view: 'students' | 'courses' | 'quizzes') {
    this.currentView = view;
    this.subView = 'list';
  }

  setSubView(subView: 'list' | 'create') {
    this.subView = subView;
  }
}
