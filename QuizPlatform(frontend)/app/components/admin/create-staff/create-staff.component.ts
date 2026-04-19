import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { AdminService } from '../../../services/admin.service';
import { CreateStaffRequest } from '../../../models/admin.models';

@Component({
  selector: 'app-create-staff',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './create-staff.component.html',
  styleUrls: ['./create-staff.component.css']
})
export class CreateStaffComponent {
  staffRequest: CreateStaffRequest = {
    username: '',
    password: '',
    secretQuestion: '',
    secretAnswer: ''
  };
  message: string = '';
  error: string = '';

  constructor(private adminService: AdminService) { }

  onSubmit() {
    this.message = '';
    this.error = '';

    this.adminService.createStaff(this.staffRequest).subscribe({
      next: (response) => {
        this.message = 'Staff created successfully!';
        this.staffRequest = { username: '', password: '', secretQuestion: '', secretAnswer: '' };
      },
      error: (err) => {
        this.error = 'Failed to create staff. Try again.';
        console.error(err);
      }
    });
  }
}
