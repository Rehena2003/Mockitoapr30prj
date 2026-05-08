package com.nms;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import java.util.ArrayList;
import java.util.List;

import com.nms.model.MyCart;
import com.nms.model.Product;
import com.nms.pservice.ProductService;

/**
 * Hello world!
 *
 */
public class CartTester {
	
	
	MyCart cart;
	ProductService productservice;
	public static void main(String[] args) {
	    CartTester tester = new CartTester();
	    tester.setup();

	    System.out.println(tester.testCart() ? "pass" : "fail");
	}
    private void setup() {
        cart = new MyCart();

        productservice = mock(ProductService.class);

        cart.setProductService(productservice);
    }
	
	public boolean testCart() {
		List<Product> itemList = new ArrayList<Product>();
		
		Product apple = new Product(1,"Apple",150, 3);
		Product pencil = new Product(21,"Pencil",50, 1);
		Product tennisBall = new Product(7,"Cosco tennis ball",80, 2);
		itemList.add(apple);
		itemList.add(pencil);
		itemList.add(tennisBall);
		cart.setCart(itemList);
		
		when(productservice.getPrice(apple)).thenReturn(150.00f);
		when(productservice.getPrice(pencil)).thenReturn(50.00f);
		when(productservice.getPrice(tennisBall)).thenReturn(80.00f);
		
		float cartVal = cart.getCartValue();
		
		return cartVal == 660.0f;
		
		
		
		
	}
}
