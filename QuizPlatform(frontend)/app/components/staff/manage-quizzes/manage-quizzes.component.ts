import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { QuizService } from '../../../services/quiz.service';
import { CourseService } from '../../../services/course.service';
import { AuthService } from '../../../services/auth.service';
import { Quiz, QuizUpdateById } from '../../../models/quiz.models';
import { Course } from '../../../models/course.models';
import { ManageQuestionsComponent } from '../manage-questions/manage-questions.component';
import { CreateQuestionComponent } from '../create-question/create-question.component';

import { ResultService } from '../../../services/result.service';

@Component({
  selector: 'app-manage-quizzes',
  standalone: true,
  imports: [CommonModule, FormsModule, ManageQuestionsComponent, CreateQuestionComponent],
  templateUrl: './manage-quizzes.component.html',
  styleUrls: ['./manage-quizzes.component.css']
})
export class ManageQuizzesComponent implements OnInit {
  courses: Course[] = [];
  quizzes: Quiz[] = [];
  selectedCourseId: number | null = null;
  loading: boolean = false;
  message: string = '';

  // For managing questions
  selectedQuizId: number | null = null;
  viewState: 'list' | 'questions' | 'add-question' | 'results' = 'list';
  quizResults: any[] = [];
  filteredResults: any[] = [];
  searchTerm: string = '';

  // For editing quiz
  editingQuiz: Quiz | null = null;
  editModel: any = {};

  constructor(
    private quizService: QuizService,
    private courseService: CourseService,
    private authService: AuthService,
    private resultService: ResultService
  ) { }

  ngOnInit(): void {
    this.loadCourses();
  }

  loadCourses() {
    const staffId = this.authService.getUserId();
    if (!staffId) return;
    this.courseService.getCoursesByManagerId(staffId).subscribe({
      next: (data) => this.courses = data,
      error: (err) => console.error(err)
    });
  }

  onCourseSelect() {
    if (this.selectedCourseId) {
      this.loadQuizzes(this.selectedCourseId);
    } else {
      this.quizzes = [];
    }
  }

  loadQuizzes(courseId: number) {
    this.loading = true;
    this.quizService.getQuizzesByCourse(courseId).subscribe({
      next: (data) => {
        this.quizzes = data;
        this.loading = false;
      },
      error: (err) => {
        console.error(err);
        this.quizzes = [];
        this.loading = false;
      }
    });
  }

  publish(quizId: number) {
    this.quizService.publishQuiz(quizId).subscribe({
      next: (updatedQuiz) => {
        this.message = 'Quiz published';
        // Update local state
        const index = this.quizzes.findIndex(q => q.quizId === quizId);
        if (index !== -1) this.quizzes[index] = updatedQuiz;
      },
      error: (err) => console.error(err)
    });
  }

  deleteQuiz(quizId: number) {
    if (confirm('Delete this quiz?')) {
      this.quizService.deleteQuiz(quizId).subscribe(() => {
        this.message = 'Quiz deleted';
        if (this.selectedCourseId) this.loadQuizzes(this.selectedCourseId);
      });
    }
  }

  manageQuestions(quizId: number) {
    this.selectedQuizId = quizId;
    this.viewState = 'questions';
  }

  addQuestion(quizId: number) {
    this.selectedQuizId = quizId;
    this.viewState = 'add-question';
  }

  viewResults(quizId: number) {
    this.selectedQuizId = quizId;
    this.viewState = 'results';
    this.loading = true;
    const staffId = this.authService.getUserId();
    if (staffId) {
      this.resultService.getResultsByStaffStudents(staffId).subscribe({
        next: (data) => {
          this.quizResults = data.filter(r => r.quizId === quizId);
          this.filterResults();
          this.loading = false;
        },
        error: (err) => {
          console.error('Error loading results', err);
          this.loading = false;
        }
      });
    }
  }

  filterResults() {
    if (!this.searchTerm) {
      this.filteredResults = [...this.quizResults];
    } else {
      this.filteredResults = this.quizResults.filter(r =>
        r.userName.toLowerCase().includes(this.searchTerm.toLowerCase()) ||
        r.userId.toString() === this.searchTerm
      );
    }
  }

  editQuiz(quiz: Quiz) {
    this.editingQuiz = quiz;
    this.editModel = { ...quiz };
  }

  cancelEdit() {
    this.editingQuiz = null;
    this.editModel = {};
  }

  saveQuiz() {
    if (!this.editingQuiz) return;
    this.loading = true;

    const updatePayload: QuizUpdateById = {
      title: this.editModel.title,
      duration: this.editModel.duration,
      totalMarks: this.editModel.totalMarks,
      courseId: this.editModel.courseId?.courseId || this.editModel.courseId || this.selectedCourseId
    };

    this.quizService.updateQuiz(this.editingQuiz.quizId, updatePayload).subscribe({
      next: (updated) => {
        const index = this.quizzes.findIndex(q => q.quizId === updated.quizId);
        if (index !== -1) this.quizzes[index] = updated;
        this.message = 'Quiz updated successfully';
        this.editingQuiz = null;
        this.loading = false;
      },
      error: (err) => {
        console.error(err);
        this.message = 'Error updating quiz';
        this.loading = false;
      }
    });
  }

  backToList() {
    this.viewState = 'list';
    this.selectedQuizId = null;
    this.quizResults = [];
  }
}
