import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ResultService } from '../../../services/result.service';
import { AuthService } from '../../../services/auth.service';
import { ResultResponseDTO } from '../../../models/result.models';

@Component({
  selector: 'app-view-results',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './view-results.component.html',
  styleUrls: ['./view-results.component.css']
})
export class ViewResultsComponent implements OnInit {
  results: ResultResponseDTO[] = [];
  loading: boolean = false;

  constructor(private resultService: ResultService, private authService: AuthService) { }

  ngOnInit(): void {
    this.loadResults();
  }

  loadResults() {
    const userId = this.authService.getUserId();
    if (!userId) return;

    this.loading = true;
    this.resultService.getResultsByUser(userId).subscribe({
      next: (data) => {
        this.results = data;
        this.loading = false;
      },
      error: (err) => {
        console.error(err);
        this.loading = false;
      }
    });
  }
}
