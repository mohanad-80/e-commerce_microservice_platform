import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Order } from '../models/order.model';

@Injectable({ providedIn: 'root' })
export class OrderService {
  private baseUrl = 'http://localhost:8000/api/order';

  constructor(private http: HttpClient) {}

  placeOrder(userId: number): Observable<Order> {
    return this.http.post<Order>(this.baseUrl, { userId });
  }
}
