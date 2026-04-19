import { Component, Input, OnInit, OnChanges, SimpleChanges } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { QuestionService } from '../../../services/question.service';
import { Question } from '../../../models/question.models';

@Component({
  selector: 'app-manage-questions',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './manage-questions.component.html',
  styleUrls: ['./manage-questions.component.css']
})
export class ManageQuestionsComponent implements OnInit, OnChanges {
  @Input() quizId: number | null = null;
  questions: Question[] = [];
  loading: boolean = false;
  message: string = '';

  editingQuestion: Question | null = null;
  editModel: any = {};

  constructor(private questionService: QuestionService) { }

  ngOnInit(): void {
    if (this.quizId) this.loadQuestions();
  }

  ngOnChanges(changes: SimpleChanges): void {
    if (changes['quizId'] && this.quizId) {
      this.loadQuestions();
    }
  }

  loadQuestions() {
    if (!this.quizId) return;
    this.loading = true;
    this.questionService.getQuestionsByQuiz(this.quizId).subscribe({
      next: (data) => {
        this.questions = data;
        this.loading = false;
      },
      error: (err) => {
        console.error(err);
        this.loading = false;
      }
    });
  }

  deleteQuestion(id: number) {
    if (confirm('Delete this question?')) {
      this.questionService.deleteQuestion(id).subscribe(() => {
        this.message = 'Question deleted';
        this.loadQuestions();
      });
    }
  }

  editQuestion(q: Question) {
    this.editingQuestion = q;
    this.editModel = { ...q, options: [...q.options] };
  }

  cancelEdit() {
    this.editingQuestion = null;
    this.editModel = {};
  }

  saveQuestion() {
    if (!this.editingQuestion || !this.quizId) return;
    this.loading = true;

    // Prepare the update request DTO
    const request = {
      questionText: this.editModel.questionText,
      correctAnswer: this.editModel.correctAnswer,
      difficultyLevel: this.editModel.difficultyLevel,
      quizId: this.quizId,
      options: this.editModel.options,
      point: this.editModel.point
    };

    this.questionService.updateQuestion(this.editingQuestion.questionId, request).subscribe({
      next: () => {
        this.message = 'Question updated successfully';
        this.editingQuestion = null;
        this.loadQuestions();
        this.loading = false;
      },
      error: (err) => {
        console.error(err);
        this.message = 'Error updating question';
        this.loading = false;
      }
    });
  }

  trackByFn(index: any, item: any) {
    return index;
  }
}
