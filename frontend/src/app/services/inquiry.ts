import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

import {
  Inquiry,
  CreateInquiryRequest,
  InquiryStatus
} from '../models/inquiry.model';

@Injectable({
  providedIn: 'root'
})
export class InquiryService {

  private readonly apiUrl = '/api/inquiries';

  constructor(private http: HttpClient) {}

  createInquiry(request: CreateInquiryRequest): Observable<Inquiry> {
    return this.http.post<Inquiry>(this.apiUrl, request);
  }

  getAllInquiries(): Observable<Inquiry[]> {
    return this.http.get<Inquiry[]>(this.apiUrl);
  }

  getInquiryById(id: number): Observable<Inquiry> {
    return this.http.get<Inquiry>(`${this.apiUrl}/${id}`);
  }

  updateStatus(id: number, status: InquiryStatus): Observable<Inquiry> {
    return this.http.patch<Inquiry>(
      `${this.apiUrl}/${id}/status`,
      null,
      { params: { status } }
    );
  }
}