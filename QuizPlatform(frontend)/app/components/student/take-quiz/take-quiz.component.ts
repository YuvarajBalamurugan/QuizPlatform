import { Component, Input, OnInit, OnDestroy } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { AdaptiveQuizService } from '../../../services/adaptive-quiz.service';
import { AuthService } from '../../../services/auth.service';
import { QuizService } from '../../../services/quiz.service';
import { QuestionShowResponse, AnswerDto } from '../../../models/question.models';

@Component({
  selector: 'app-take-quiz',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './take-quiz.component.html',
  styleUrls: ['./take-quiz.component.css']
})
export class TakeQuizComponent implements OnInit, OnDestroy {
  @Input() quizId: number | null = null;

  currentQuestion: QuestionShowResponse | null = null;
  selectedOption: string = '';
  loading: boolean = false;
  message: string = '';
  quizFinished: boolean = false;
  timeRemaining: number = 0; // in seconds
  timer: any;
  duration: number = 0; // in minutes

  constructor(
    private adaptiveQuizService: AdaptiveQuizService,
    private authService: AuthService,
    private quizService: QuizService
  ) { }

  ngOnInit(): void {
    if (this.quizId) {
      this.fetchQuizDetails();
    }
  }

  ngOnDestroy(): void {
    if (this.timer) {
      clearInterval(this.timer);
    }
  }

  fetchQuizDetails() {
    if (!this.quizId) return;
    this.quizService.getQuizById(this.quizId).subscribe(quiz => {
      this.duration = quiz.duration;
      this.timeRemaining = this.duration * 60;
      this.startQuiz();
    });
  }

  startQuiz() {
    const userId = this.authService.getUserId();
    if (!userId || !this.quizId) return;

    this.loading = true;
    this.adaptiveQuizService.startQuiz(userId, this.quizId).subscribe({
      next: (question) => {
        this.currentQuestion = question;
        this.loading = false;
        this.startTimer();
      },
      error: (err) => {
        console.error('Error starting quiz', err);
        this.loading = false;
        this.message = 'Error starting quiz.';
      }
    });
  }

  startTimer() {
    if (this.timer) clearInterval(this.timer);
    this.timer = setInterval(() => {
      if (this.timeRemaining > 0) {
        this.timeRemaining--;
      } else {
        this.autoSubmit();
      }
    }, 1000);
  }

  formatTime(seconds: number): string {
    const mins = Math.floor(seconds / 60);
    const secs = seconds % 60;
    return `${mins.toString().padStart(2, '0')}:${secs.toString().padStart(2, '0')}`;
  }

  autoSubmit() {
    if (this.timer) clearInterval(this.timer);
    if (!this.quizFinished) {
      // Create a dummy answer to trigger the final submission if no question is selected
      const lastAnswer: AnswerDto = {
        questionId: this.currentQuestion?.questionid || 0,
        selectedOption: this.selectedOption || 'No Answer'
      };
      this.finalizeQuiz(lastAnswer);
    }
  }

  loadNextQuestion(prevAnswer?: AnswerDto) {
    const userId = this.authService.getUserId();
    if (!userId || !this.quizId) return;

    this.loading = true;
    this.currentQuestion = null;
    this.selectedOption = '';

    if (prevAnswer) {
      this.adaptiveQuizService.getNextQuestion(userId, prevAnswer).subscribe({
        next: (question) => {
          if (question) {
            this.currentQuestion = question;
            this.loading = false;
          } else {
            // Quiz finished, save final result with the last answer
            this.finalizeQuiz(prevAnswer);
          }
        },
        error: (err) => {
          console.error(err);
          this.quizFinished = true;
          this.loading = false;
          this.message = 'Quiz Completed or Error.';
        }
      });
    }
  }

  finalizeQuiz(lastAnswer: AnswerDto) {
    const userId = this.authService.getUserId();
    if (!userId) return;

    this.adaptiveQuizService.submitAnswer(userId, lastAnswer).subscribe({
      next: () => {
        if (this.timer) clearInterval(this.timer);
        this.quizFinished = true;
        this.loading = false;
        this.message = 'Quiz Completed Successfully!';
      },
      error: (err) => {
        console.error(err);
        this.quizFinished = true;
        this.loading = false;
        this.message = 'Quiz finished with error saving result.';
      }
    });
  }

  submitAnswer() {
    if (!this.currentQuestion || !this.selectedOption) return;

    const answer: AnswerDto = {
      questionId: this.currentQuestion.questionid,
      selectedOption: this.selectedOption
    };

    this.loadNextQuestion(answer);
  }
}
