import { Routes } from '@angular/router';
import { InquiryFormComponent } from './components/inquiry-form/inquiry-form';
import { AdminDashboardComponent } from './components/admin-dashboard/admin-dashboard';

export const routes: Routes = [
  {
    path: '',
    component: InquiryFormComponent
  },
  {
    path: 'admin',
    component: AdminDashboardComponent
  },
  {
    path: '**',
    redirectTo: ''
  }
];