export enum Role {
  ADMIN = 'ADMIN',
  STAFF = 'STAFF',
  STUDENT = 'STUDENT'
}

export interface User {
  id?: number;
  username: string;
  role: Role;
}

export interface LoginRequest {
  username?: string;
  password?: string;
}

export interface LoginResponse {
  message: string;
  userid: number;
  username: string;
  role: Role;
  session?: any;
}

export interface UpdatePasswordRequest {
  username: string;
  currentPassword: string;
  newPassword: string;
}
export interface ForgotPasswordRequest {
  username: string;
  secretAnswer: string;
  newPassword: string;
}
