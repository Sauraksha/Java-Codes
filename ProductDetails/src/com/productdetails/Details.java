package com.productdetails;

public class Details {
	public static void main(String[] args) {
		Product product=new Product();
		product.pid=10;
		product.pname="Washing Machine";
		product.order.oid=20;
		product.order.oname="polo";
		product.order.customer.cid=30;
		product.order.customer.cname="Sauraksha";
		product.order.customer.address="Lonavala";
		System.out.println(product.pid+" "+product.pname+" "+product.order.oid+" "+product.order.oname+" "+product.order.customer.cid+" "+product.order.customer.cname+" "+product.order.customer.address);
}
}
