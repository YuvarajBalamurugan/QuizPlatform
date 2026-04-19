export interface ResultResponseDTO {
    id: number;
    userId: number;
    quizId: number;
    userName: string;
    quizName: string;
    overallQuestions: number;
    attendedQuestions: number;
    correctCount: number;
    wrongCount: number;
    score: number;
}

export interface ResultRequestDTO {
    userId?: number;
    quizId?: number;
    totalQuestions?: number;
    correctAnswer?: number;
    wrongAnswer?: number;
    score?: number;
}
