import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class CartService {
  private baseUrl = 'http://localhost:8000/api/cart';

  constructor(private http: HttpClient) {}

  getCart(userId: number): Observable<{ [productId: string]: number }> {
    return this.http.get<{ [productId: string]: number }>(
      `${this.baseUrl}?userId=${userId}`
    );
  }

  addToCart(
    userId: number,
    productId: number,
    quantity: number
  ): Observable<any> {
    return this.http.post(
      `${this.baseUrl}?userId=${userId}&productId=${productId}&quantity=${quantity}`,
      {},
      { responseType: 'text' }
    );
  }
}
