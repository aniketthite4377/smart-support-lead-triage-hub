import { Component, inject } from '@angular/core';
import {
  AbstractControl,
  FormBuilder,
  ReactiveFormsModule,
  ValidationErrors,
  ValidatorFn,
  Validators
} from '@angular/forms';

import { InquiryService } from '../../services/inquiry';
import {
  CreateInquiryRequest,
  Inquiry
} from '../../models/inquiry.model';

@Component({
  selector: 'app-inquiry-form',
  standalone: true,
  imports: [ReactiveFormsModule],
  templateUrl: './inquiry-form.html',
  styleUrl: './inquiry-form.css'
})
export class InquiryFormComponent {

  private readonly fb = inject(FormBuilder);
  private readonly inquiryService = inject(InquiryService);

  isSubmitting = false;
  successMessage = '';
  errorMessage = '';
  submittedInquiry: Inquiry | null = null;

  private readonly contactRequiredValidator: ValidatorFn =
    (control: AbstractControl): ValidationErrors | null => {

      const email = String(
        control.get('email')?.value ?? ''
      ).trim();

      const phone = String(
        control.get('phone')?.value ?? ''
      ).trim();

      return email || phone
        ? null
        : { contactRequired: true };
    };

  readonly inquiryForm = this.fb.nonNullable.group(
    {
      customerName: ['', [
        Validators.required,
        Validators.maxLength(100)
      ]],

      email: ['', [
        Validators.email,
        Validators.maxLength(150)
      ]],

      phone: ['', [
        Validators.maxLength(20)
      ]],

      message: ['', [
        Validators.required,
        Validators.maxLength(2000)
      ]]
    },
    {
      validators: this.contactRequiredValidator
    }
  );

  submitInquiry(): void {

    if (this.inquiryForm.invalid) {
      this.inquiryForm.markAllAsTouched();
      return;
    }

    const formValue = this.inquiryForm.getRawValue();

    const request: CreateInquiryRequest = {
      customerName: formValue.customerName.trim(),
      email: formValue.email.trim() || null,
      phone: formValue.phone.trim() || null,
      message: formValue.message.trim()
    };

    this.isSubmitting = true;
    this.successMessage = '';
    this.errorMessage = '';
    this.submittedInquiry = null;

    this.inquiryService.createInquiry(request).subscribe({

      next: (response: Inquiry) => {
        this.submittedInquiry = response;
        this.successMessage =
          'Your inquiry has been submitted successfully.';

        this.inquiryForm.reset();
        this.isSubmitting = false;
      },

      error: () => {
        this.errorMessage =
          'Unable to submit your inquiry. Please try again.';

        this.isSubmitting = false;
      }
    });
  }
}