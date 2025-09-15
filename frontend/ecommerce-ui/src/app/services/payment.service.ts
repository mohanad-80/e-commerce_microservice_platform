import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class PaymentService {
  private baseUrl = 'http://localhost:8000/api/payment';

  constructor(private http: HttpClient) {}

  pay(orderId: number, userId: number): Observable<any> {
    return this.http.post(this.baseUrl, { orderId, userId });
  }
}
