import { Component, Input } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { QuestionService } from '../../../services/question.service';
import { CreateQuestionRequest } from '../../../models/question.models';

@Component({
  selector: 'app-create-question',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './create-question.component.html',
  styleUrls: ['./create-question.component.css']
})
export class CreateQuestionComponent {
  @Input() quizId: number | null = null;

  questionRequest: CreateQuestionRequest = {
    questionText: '',
    correctAnswer: '',
    difficultyLevel: 'Medium',
    options: ['', '', '', ''],
    point: 1,
    quizId: 0
  };

  message: string = '';
  error: string = '';

  constructor(private questionService: QuestionService) { }

  onSubmit() {
    if (!this.quizId) return;
    this.questionRequest.quizId = this.quizId;
    this.message = '';
    this.error = '';

    this.questionService.addQuestion(this.questionRequest).subscribe({
      next: (res) => {
        this.message = 'Question added successfully';
        // Reset form but keep quizId
        this.questionRequest = {
          questionText: '',
          correctAnswer: '',
          difficultyLevel: 'Medium',
          options: ['', '', '', ''],
          point: 1,
          quizId: this.quizId || 0
        };
      },
      error: (err) => {
        this.error = 'Failed to add question';
        console.error(err);
      }
    });
  }

  trackByFn(index: number, item: any): number { return index; }
}
