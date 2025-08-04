export interface PasswordStrengthResponse {
  password: string;
  score: number;
  strength: string;
  hasUppercase: boolean;
  hasLowercase: boolean;
  hasNumbers: boolean;
  hasSpecialChars: boolean;
  hasMinLength: boolean;
  hasNoCommonPatterns: boolean;
  hasNoSequentialChars: boolean;
  entropy: number;
  suggestions: string[];
  crackTimeSeconds: number;
  crackTimeHuman: string;
}
