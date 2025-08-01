package com.join.tab;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.join.tab.entity.Product;
import com.join.tab.repo.Repository;

public class Main {
	private static final Logger log = LoggerFactory.getLogger(Main.class);

		public static void main(String[] args) {
			int id = Repository.add(new Product("New product", 20.99));
			log.info("Inserted id: " + id);

			// var products = new ArrayList<Product>();

			// products.add(new Product("Power Bank",19.99));
			// products.add(new Product("Screen Protector", 29.99));
			// products.add(new Product("Wireless Charger", 35.99));
			// products.add(new Product("Bluetooth Headphones", 199));
			// products.add(new Product("Phone Stand", 24.99));
			// products.add(new Product("Ring Holder", 39.99));
			// products.add(new Product("Car Mount", 29.98));
			// products.add(new Product("Selfie Stick", 29.99));
			// products.add(new Product("Smartwatch", 399.97));
			
			// Repository.add(products);

			// var products = Repository.findAll();
			// for (var product: products) {
			// 	System.out.println(product);
			// }
			

			// var p = Repository.findById(1);
			// if (p != null) {
			// 	System.out.println(p);
			// }

			// int updateRows = Repository.update(1, "Phone Cover", 22.49);
			// System.out.println("Update rows: " + updateRows);


			// int deletedRows = Repository.delete(1);
			// System.out.println("Deleted Rows: " + deletedRows);
	}
}
