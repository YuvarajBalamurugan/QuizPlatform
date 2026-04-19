import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { CourseService } from '../../../services/course.service';
import { CourseCreationRequest } from '../../../models/course.models';
import { AuthService } from '../../../services/auth.service';

@Component({
  selector: 'app-create-course',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './create-course.component.html',
  styleUrls: ['./create-course.component.css']
})
export class CreateCourseComponent {
  courseRequest: CourseCreationRequest = {
    courseName: '',
    staffId: 0
  };
  message: string = '';
  error: string = '';

  constructor(private courseService: CourseService, private authService: AuthService) {
    this.courseRequest.staffId = this.authService.getUserId();
  }

  onSubmit() {
    this.message = '';
    this.error = '';
    this.courseRequest.staffId = this.authService.getUserId(); // Ensure staff ID is set

    this.courseService.createCourse(this.courseRequest).subscribe({
      next: (res) => {
        this.message = 'Course created successfully';
        this.courseRequest.courseName = '';
      },
      error: (err) => {
        this.error = err.error?.message || err.error || 'Failed to create course or course already exists.';
        console.error(err);
      }
    });
  }
}
