import {
  Component,
  OnInit,
  ChangeDetectorRef,
  inject
} from '@angular/core';

import { InquiryService } from '../../services/inquiry';

import {
  Inquiry,
  InquiryCategory,
  InquiryStatus
} from '../../models/inquiry.model';

@Component({
  selector: 'app-admin-dashboard',
  standalone: true,
  imports: [],
  templateUrl: './admin-dashboard.html',
  styleUrl: './admin-dashboard.css'
})
export class AdminDashboardComponent implements OnInit {

  private readonly inquiryService = inject(InquiryService);
  private readonly cdr = inject(ChangeDetectorRef);

  inquiries: Inquiry[] = [];

  isLoading = false;
  errorMessage = '';

  searchTerm = '';
  selectedStatus = 'ALL';
  selectedCategory = 'ALL';

  selectedInquiry: Inquiry | null = null;

  readonly statuses: InquiryStatus[] = [
    'NEW',
    'REVIEWED',
    'RESOLVED'
  ];

  readonly categories: InquiryCategory[] = [
    'SALES',
    'SUPPORT',
    'APPOINTMENT',
    'BILLING',
    'SPAM',
    'NEEDS_MANUAL_REVIEW'
  ];

  ngOnInit(): void {
    this.loadInquiries();
  }

  loadInquiries(): void {

    this.isLoading = true;
    this.errorMessage = '';

    this.inquiryService.getAllInquiries().subscribe({

      next: (data) => {

        this.inquiries = data.sort(
          (a, b) => b.id - a.id
        );

        this.isLoading = false;

        this.cdr.markForCheck();
      },

      error: (error) => {

        console.error('Dashboard loading failed:', error);

        this.errorMessage =
          'Unable to load inquiries. Please try again.';

        this.isLoading = false;

        this.cdr.markForCheck();
      }

    });
  }

  get filteredInquiries(): Inquiry[] {

    const search = this.searchTerm.trim().toLowerCase();

    return this.inquiries.filter(inquiry => {

      const matchesSearch =
        !search ||
        inquiry.customerName.toLowerCase().includes(search) ||
        (inquiry.email ?? '').toLowerCase().includes(search) ||
        (inquiry.phone ?? '').toLowerCase().includes(search) ||
        inquiry.message.toLowerCase().includes(search);

      const matchesStatus =
        this.selectedStatus === 'ALL' ||
        inquiry.status === this.selectedStatus;

      const matchesCategory =
        this.selectedCategory === 'ALL' ||
        inquiry.category === this.selectedCategory;

      return matchesSearch && matchesStatus && matchesCategory;
    });
  }

  get totalInquiries(): number {
    return this.inquiries.length;
  }

  get newInquiries(): number {
    return this.inquiries.filter(
      inquiry => inquiry.status === 'NEW'
    ).length;
  }

  get highUrgencyInquiries(): number {
    return this.inquiries.filter(
      inquiry => inquiry.urgency === 'HIGH'
    ).length;
  }

  get resolvedInquiries(): number {
    return this.inquiries.filter(
      inquiry => inquiry.status === 'RESOLVED'
    ).length;
  }

  changeStatus(inquiry: Inquiry, event: Event): void {

    const newStatus = (
      event.target as HTMLSelectElement
    ).value as InquiryStatus;

    if (!this.statuses.includes(newStatus)) {
      return;
    }

    this.inquiryService.updateStatus(
      inquiry.id,
      newStatus
    ).subscribe({

      next: (updatedInquiry) => {

        this.inquiries = this.inquiries.map(item =>
          item.id === updatedInquiry.id
            ? updatedInquiry
            : item
        );

        if (this.selectedInquiry?.id === updatedInquiry.id) {
          this.selectedInquiry = updatedInquiry;
        }

        this.cdr.markForCheck();
      },

      error: (error) => {

        console.error('Status update failed:', error);

        this.errorMessage =
          'Unable to update inquiry status. Please try again.';

        this.cdr.markForCheck();
      }

    });
  }

  viewInquiry(inquiry: Inquiry): void {
    this.selectedInquiry = inquiry;
  }

  closeInquiryDetails(): void {
    this.selectedInquiry = null;
  }

  refreshDashboard(): void {
    this.loadInquiries();
  }
}