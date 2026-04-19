import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { StaffService } from '../../../services/staff.service';
import { StudentDataResponse } from '../../../models/staff.models';
import { AuthService } from '../../../services/auth.service';

@Component({
  selector: 'app-manage-students',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './manage-students.component.html',
  styleUrls: ['./manage-students.component.css']
})
export class ManageStudentsComponent implements OnInit {
  students: StudentDataResponse[] = [];
  loading: boolean = false;
  message: string = '';

  constructor(private staffService: StaffService, private authService: AuthService) { }

  ngOnInit(): void {
    this.loadStudents();
  }

  loadStudents() {
    const staffId = this.authService.getUserId();
    if (!staffId) return;
    this.loading = true;
    this.staffService.getStudentsByStaffId(staffId).subscribe({
      next: (data) => {
        this.students = data;
        this.loading = false;
      },
      error: (err) => {
        console.error('Error loading students', err);
        this.loading = false;
      }
    });
  }

  activate(id: number | undefined) {
    if (!id) return;
    this.staffService.activateStudent(id).subscribe(() => {
      this.message = 'Student activated';
      this.loadStudents();
    });
  }

  deactivate(id: number | undefined) {
    if (!id) return;
    this.staffService.deactivateStudent(id).subscribe(() => {
      this.message = 'Student deactivated';
      this.loadStudents();
    });
  }
}
