import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { StaffService } from '../../../services/staff.service';
import { CreateStudentRequest } from '../../../models/staff.models';
import { AuthService } from '../../../services/auth.service';

@Component({
  selector: 'app-create-student',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './create-student.component.html',
  styleUrls: ['./create-student.component.css']
})
export class CreateStudentComponent {
  studentRequest: CreateStudentRequest = {
    username: '',
    password: '',
    secretQuestion: '',
    secretAnswer: '',
    staffId: 0
  };
  message: string = '';
  error: string = '';

  constructor(private staffService: StaffService, private authService: AuthService) {
    this.studentRequest.staffId = this.authService.getUserId() || 0;
  }

  onSubmit() {
    this.message = '';
    this.error = '';
    this.studentRequest.staffId = this.authService.getUserId() || 0;

    this.staffService.createStudent(this.studentRequest).subscribe({
      next: (response) => {
        this.message = 'Student created successfully!';
        this.studentRequest = {
          username: '',
          password: '',
          secretQuestion: '',
          secretAnswer: '',
          staffId: this.authService.getUserId()
        };
      },
      error: (err) => {
        this.error = 'Failed to create student.';
        console.error(err);
      }
    });
  }
}
