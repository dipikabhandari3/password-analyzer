import {Component, OnInit} from '@angular/core';
import {PasswordAnalytics} from '../../models/password-analytics';
import {ChartConfiguration, ChartData, ChartOptions} from 'chart.js';
import {PasswordService} from '../../services/password.service';
import { CommonModule } from '@angular/common';
import { NgChartsModule } from 'ng2-charts';

@Component({
  selector: 'app-analytics-dashboard',
  imports: [CommonModule, NgChartsModule],
  templateUrl: './analytics-dashboard.component.html',
  styleUrl: './analytics-dashboard.component.css'
})
export class AnalyticsDashboardComponent implements OnInit {
  analytics: PasswordAnalytics | null = null;

  strengthDistributionChartData: ChartData<'pie'> = {
    labels: [],
    datasets: []
  };

  lengthDistributionChartData: ChartData<'bar'> = {
    labels: [],
    datasets: []
  };

  pieChartOptions: ChartOptions<'pie'> = {
    responsive: true,
    plugins: {
      legend: {
        position: 'bottom'
      }
    }
  };

  barChartOptions: ChartOptions<'bar'> = {
    responsive: true,
    plugins: {
      legend: {
        display: false
      }
    },
    scales: {
      y: {
        beginAtZero: true
      }
    }
  };

  constructor(private passwordService: PasswordService) { }

  ngOnInit(): void {
    this.loadAnalytics();
  }

  loadAnalytics(): void {
    this.passwordService.getAnalytics().subscribe({
      next: (data) => {
        this.analytics = data;
        this.updateCharts();
      },
      error: (error) => {
        console.error('Error loading analytics:', error);
      }
    });
  }

  private updateCharts(): void {
    if (!this.analytics) return;

    // Strength distribution pie chart
    const strengthLabels = Object.keys(this.analytics.strengthDistribution);
    const strengthData = Object.values(this.analytics.strengthDistribution);

    this.strengthDistributionChartData = {
      labels: strengthLabels,
      datasets: [{
        data: strengthData,
        backgroundColor: [
          '#10b981', // Strong - Green
          '#f59e0b', // Medium - Yellow
          '#ef4444'  // Weak - Red
        ],
        borderWidth: 2,
        borderColor: '#ffffff'
      }]
    };

    // Length distribution bar chart
    const lengthLabels = Object.keys(this.analytics.lengthDistribution).sort((a, b) => Number(a) - Number(b));
    const lengthData = lengthLabels.map(label => this.analytics!.lengthDistribution[Number(label)]);

    this.lengthDistributionChartData = {
      labels: lengthLabels.map(l => l + ' chars'),
      datasets: [{
        label: 'Number of Passwords',
        data: lengthData,
        backgroundColor: '#667eea',
        borderColor: '#4f46e5',
        borderWidth: 1
      }]
    };
  }
}
