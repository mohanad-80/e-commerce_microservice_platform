import { CartItem } from './cart-item.model';

export interface Order {
  id: number;
  userId: number;
  orderDate: string;
  status: string;
  totalAmount: number;
  orderItems: Array<{
    id: number;
    productId: number;
    quantity: number;
    price: number;
  }>;
}
