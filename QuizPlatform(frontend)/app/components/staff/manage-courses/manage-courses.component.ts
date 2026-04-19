import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { CourseService } from '../../../services/course.service';
import { Course } from '../../../models/course.models';
import { AuthService } from '../../../services/auth.service';

@Component({
  selector: 'app-manage-courses',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './manage-courses.component.html',
  styleUrls: ['./manage-courses.component.css']
})
export class ManageCoursesComponent implements OnInit {
  courses: Course[] = [];
  loading: boolean = false;
  message: string = '';

  constructor(private courseService: CourseService, private authService: AuthService) { }

  ngOnInit(): void {
    this.loadCourses();
  }

  loadCourses() {
    const staffId = this.authService.getUserId();
    if (!staffId) return;

    this.loading = true;
    this.courseService.getCoursesByManagerId(staffId).subscribe({
      next: (data) => {
        this.courses = data;
        this.loading = false;
      },
      error: (err) => {
        console.error(err);
        this.loading = false;
      }
    });
  }

  deleteCourse(id: number) {
    if (confirm('Are you sure you want to delete this course?')) {
      this.courseService.deleteCourse(id).subscribe(() => {
        this.loadCourses();
        this.message = 'Course deleted';
      });
    }
  }
}
