import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { AdminService } from '../../../services/admin.service';
import { User } from '../../../models/auth.models';

@Component({
  selector: 'app-manage-staff',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './manage-staff.component.html',
  styleUrls: ['./manage-staff.component.css']
})
export class ManageStaffComponent implements OnInit {
  staffList: User[] = [];
  loading: boolean = false;
  message: string = '';

  constructor(private adminService: AdminService) { }

  ngOnInit(): void {
    this.loadStaff();
  }

  loadStaff() {
    this.loading = true;
    this.adminService.getAllStaff().subscribe({
      next: (res: any) => {
        console.log('STAFF RESPONSE:', res);
        this.staffList = res;
        this.loading = false;
      },
      error: (err) => {
        console.error('Error loading staff', err);
        this.loading = false;
      }
    });
  }


  activate(id: number | undefined) {
    if (!id) return;
    this.adminService.activateStaff(id).subscribe(() => {
      this.message = 'Staff activated';
      this.loadStaff();
    });
  }

  deactivate(id: number | undefined) {
    if (!id) return;
    this.adminService.deactivateStaff(id).subscribe(() => {
      this.message = 'Staff deactivated';
      this.loadStaff();
    });
  }
}
