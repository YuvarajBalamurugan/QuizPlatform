export interface CreateStudentRequest {
    username?: string;
    password?: string;
    secretQuestion?: string;
    secretAnswer?: string;
    staffId?: number;
}

export interface StudentDataResponse {
    studentid: number;
    studentname: string;
    staffId: number;
    active: boolean;
}
