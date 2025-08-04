import { Injectable } from '@angular/core';
import {Observable} from 'rxjs';
import {PasswordStrengthResponse} from '../models/password-strength-response';
import {HttpClient} from '@angular/common/http';
import {PasswordAnalytics} from '../models/password-analytics';

@Injectable({
  providedIn: 'root'
})
export class PasswordService {

  private baseUrl = 'http://localhost:8080/api/password';

  constructor(private http: HttpClient) { }

  checkPasswordStrength(password: string): Observable<PasswordStrengthResponse> {
    return this.http.post<PasswordStrengthResponse>(`${this.baseUrl}/check`, { password });
  }

  getAnalytics(): Observable<PasswordAnalytics> {
    return this.http.get<PasswordAnalytics>(`${this.baseUrl}/analytics`);
  }
}
