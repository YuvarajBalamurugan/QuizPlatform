import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { ManageStaffComponent } from '../admin/manage-staff/manage-staff.component';
import { CreateStaffComponent } from '../admin/create-staff/create-staff.component';

@Component({
  selector: 'app-admin-dashboard',
  standalone: true,
  imports: [CommonModule, RouterModule, ManageStaffComponent, CreateStaffComponent],
  templateUrl: './admin-dashboard.component.html',
  styleUrls: ['./admin-dashboard.component.css']
})
export class AdminDashboardComponent {
  currentView: 'list' | 'create' = 'list';

  showList() {
    this.currentView = 'list';
  }

  showCreate() {
    this.currentView = 'create';
  }
}
