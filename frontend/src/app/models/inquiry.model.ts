export type InquiryCategory =
  | 'SALES'
  | 'SUPPORT'
  | 'APPOINTMENT'
  | 'BILLING'
  | 'SPAM'
  | 'NEEDS_MANUAL_REVIEW';

export type InquiryUrgency = 'LOW' | 'MEDIUM' | 'HIGH';

export type InquiryStatus = 'NEW' | 'REVIEWED' | 'RESOLVED';

export interface CreateInquiryRequest {
  customerName: string;
  email: string | null;
  phone: string | null;
  message: string;
}

export interface Inquiry {
  id: number;
  customerName: string;
  email: string | null;
  phone: string | null;
  message: string;
  category: InquiryCategory;
  urgency: InquiryUrgency;
  summary: string;
  suggestedReply: string;
  status: InquiryStatus;
  createdAt: string;
  updatedAt: string;
}