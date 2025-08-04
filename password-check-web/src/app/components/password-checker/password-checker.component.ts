import {Component, OnInit} from '@angular/core';
import {FormBuilder, FormGroup, FormsModule, ReactiveFormsModule, Validators} from '@angular/forms';
import {PasswordStrengthResponse} from '../../models/password-strength-response';
import {ChartConfiguration, ChartType} from 'chart.js';
import {PasswordService} from '../../services/password.service';
import { CommonModule } from '@angular/common';
import { Chart, registerables } from 'chart.js';
import { NgChartsModule } from 'ng2-charts';

Chart.register(...registerables);

@Component({
  selector: 'app-password-checker',
  imports: [CommonModule,ReactiveFormsModule,NgChartsModule],
  templateUrl: './password-checker.component.html',
  styleUrl: './password-checker.component.css'
})
export class PasswordCheckerComponent implements OnInit {

  

  passwordForm: FormGroup;
  result: PasswordStrengthResponse | null = null;
  isLoading = false;
  showPassword = false;

  // Chart data
  strengthChartData: ChartConfiguration['data'] = {
    labels: [],
    datasets: []
  };

  strengthChartOptions: ChartConfiguration['options'] = {
    responsive: true,
    plugins: {
      legend: {
        display: true,
        position: 'top'
      },
      title: {
        display: true,
        text: 'Password Strength Score'
      }
    },
    scales: {
      y: {
        beginAtZero: true,
        max: 100
      }
    }
  };

  criteriaChartData: ChartConfiguration['data'] = {
    labels: [],
    datasets: []
  };

  criteriaChartOptions: ChartConfiguration['options'] = {
    responsive: true,
    indexAxis: 'y' as const,
    plugins: {
      legend: {
        display: false
      },
      title: {
        display: true,
        text: 'Security Criteria Met'
      }
    },
    scales: {
      x: {
        beginAtZero: true,
        max: 1
      }
    }
  };

  chartType: ChartType = 'bar';

  constructor(
    private fb: FormBuilder,
    private passwordService: PasswordService
  ) {
    this.passwordForm = this.fb.group({
      password: ['', [Validators.required, Validators.minLength(1)]]
    });
  }

  ngOnInit(): void {
    this.passwordForm.get('password')?.valueChanges.subscribe(value => {
      if (value && value.length > 0) {
        this.checkPassword();
      } else {
        this.result = null;
        this.updateCharts();
      }
    });
  }

  checkPassword(): void {
    if (this.passwordForm.valid) {
      this.isLoading = true;
      const password = this.passwordForm.get('password')?.value;

      this.passwordService.checkPasswordStrength(password).subscribe({
        next: (response) => {
          this.result = response;
          this.updateCharts();
          this.isLoading = false;
        },
        error: (error) => {
          console.error('Error checking password:', error);
          this.isLoading = false;
        }
      });
    }
  }

  togglePasswordVisibility(): void {
    this.showPassword = !this.showPassword;
  }

  getStrengthColor(strength: string): string {
    switch (strength.toLowerCase()) {
      case 'strong': return '#10b981';
      case 'medium': return '#f59e0b';
      case 'weak': return '#ef4444';
      default: return '#6b7280';
    }
  }

  getScoreColor(score: number): string {
    if (score >= 80) return '#10b981';
    if (score >= 50) return '#f59e0b';
    return '#ef4444';
  }

  private updateCharts(): void {
    if (!this.result) {
      this.strengthChartData = { labels: [], datasets: [] };
      this.criteriaChartData = { labels: [], datasets: [] };
      return;
    }

    // Strength score chart
    this.strengthChartData = {
      labels: ['Current Password'],
      datasets: [{
        label: 'Strength Score',
        data: [this.result.score],
        backgroundColor: [this.getScoreColor(this.result.score)],
        borderColor: [this.getScoreColor(this.result.score)],
        borderWidth: 2
      }]
    };

    // Criteria chart
    const criteria = [
      { label: 'Uppercase Letters', value: this.result.hasUppercase },
      { label: 'Lowercase Letters', value: this.result.hasLowercase },
      { label: 'Numbers', value: this.result.hasNumbers },
      { label: 'Special Characters', value: this.result.hasSpecialChars },
      { label: 'Minimum Length', value: this.result.hasMinLength },
      { label: 'No Common Patterns', value: this.result.hasNoCommonPatterns },
      { label: 'No Sequential Chars', value: this.result.hasNoSequentialChars }
    ];

    this.criteriaChartData = {
      labels: criteria.map(c => c.label),
      datasets: [{
        label: 'Criteria Met',
        data: criteria.map(c => c.value ? 1 : 0),
        backgroundColor: criteria.map(c => c.value ? '#10b981' : '#ef4444'),
        borderColor: criteria.map(c => c.value ? '#059669' : '#dc2626'),
        borderWidth: 1
      }]
    };
  }

}
