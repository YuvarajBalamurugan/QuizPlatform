export interface CourseCreationRequest {
    courseName?: string;
    staffId?: number;
}

// For Staff Dashboard (CourseDataByStaffResponse)
export interface CourseDataByStaffResponse {
    courseId: number;
    coursename: string;
}

export interface Course {
    courseId: number;
    coursename?: string;
    courseName?: string;
    staffId?: number;
}

export interface CourseDataByCourseIdResponse {
    courseId: number;
    courseName: string;
    staffId: number;
}

export interface CourseUpdateRequest {
    coursename?: string;
}
