export interface CreateQuizRequest {
    title?: string;
    duration?: number;
    totalMarks?: number;
    courseId?: number;
}

export interface Quiz {
    quizId: number;
    title: string;
    duration: number;
    totalMarks: number;
    courseId: number;
    published: boolean;
}

export interface QuizUpdateById {
    title?: string;
    duration?: number;
    totalMarks?: number;
    courseId?: number;
}
