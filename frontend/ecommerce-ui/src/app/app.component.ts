import { Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { HeaderComponent } from './shared/header/header.component';
import { ProductService } from './services/product.service';
import { CartService } from './services/cart.service';
import { OrderService } from './services/order.service';
import { PaymentService } from './services/payment.service';
import { OidcSecurityService } from 'angular-auth-oidc-client';
import { Product } from './models/product.model';
import { CartItem } from './models/cart-item.model';
import { Order } from './models/order.model';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, FormsModule, HeaderComponent],
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.css'],
})
export class AppComponent implements OnInit {
  products: Product[] = [];
  cart: CartItem[] = [];
  order: Order | null = null;
  paymentConfirmed = false;
  userId = 1; // Replace with real user id if you have auth
  quantities: { [productId: number]: number } = {};
  isAuthenticated = false;

  constructor(
    private productService: ProductService,
    private cartService: CartService,
    private orderService: OrderService,
    private paymentService: PaymentService,
    private oidcSecurityService: OidcSecurityService
  ) {}

  ngOnInit() {
    this.oidcSecurityService.isAuthenticated$.subscribe(
      ({ isAuthenticated }) => {
        this.isAuthenticated = isAuthenticated;
        this.loadProducts();
        this.loadCart();
      }
    );
  }

  loadProducts() {
    this.productService.getProducts().subscribe((products) => {
      this.products = products;
    });
  }

  loadCart() {
    this.cartService.getCart(this.userId).subscribe((cartMap) => {
      this.cart = [];
      for (const productId in cartMap) {
        const product = this.products.find((p) => p.id === +productId);
        if (product) {
          this.cart.push({ product, quantity: cartMap[productId] });
        }
      }
    });
  }

  addToCart(product: Product) {
    const quantity = this.quantities[product.id] || 1;
    if (quantity <= 0) {
      alert('Enter a valid quantity');
      return;
    }
    this.cartService
      .addToCart(this.userId, product.id, quantity)
      .subscribe(() => {
        this.loadCart();
        this.quantities[product.id] = 1;
      });
  }

  placeOrder() {
    this.orderService.placeOrder(this.userId).subscribe((order) => {
      this.order = order;
      this.paymentConfirmed = false;
    });
  }

  pay() {
    if (!this.order) return;
    this.paymentService.pay(this.order.id, this.userId).subscribe(() => {
      this.paymentConfirmed = true;
    });
  }
}
