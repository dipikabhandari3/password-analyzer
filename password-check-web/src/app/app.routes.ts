import { Routes } from '@angular/router';
import {PasswordCheckerComponent} from './components/password-checker/password-checker.component';
import {AnalyticsDashboardComponent} from './components/analytics-dashboard/analytics-dashboard.component';

export const routes: Routes = [
  { path: '', redirectTo: '/checker', pathMatch: 'full' },
  { path: 'checker', component: PasswordCheckerComponent },
  { path: 'analytics', component: AnalyticsDashboardComponent },
  { path: '**', redirectTo: '/checker' }
];
