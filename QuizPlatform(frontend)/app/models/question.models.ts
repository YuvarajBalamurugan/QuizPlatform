export interface CreateQuestionRequest {
    questionText?: string;
    correctAnswer?: string;
    difficultyLevel?: string;
    quizId?: number;
    options?: string[];
    point?: number;
}

export interface Question {
    questionId: number;
    questionText: string;
    correctAnswer: string;
    difficultyLevel: string;
    quizId: number;
    options: string[];
    point: number;
}

export interface UpdateQuestionRequest {
    questionText?: string;
    correctAnswer?: string;
    difficultyLevel?: string;
    options?: string[];
    point?: number;
}

export interface AnswerDto {
    questionId?: number;
    selectedOption?: string;
}

export interface QuestionShowResponse {
    userid?: number;
    questionid?: number;
    questionname?: string;
    options?: string[];
}
