package comparatorpack;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class Product implements Comparator<Product>{

	int id;
	String name;
	String category;
	int quantity;
	double price;
	
	public Product(int id, String name, String category, int quantity, double price) {
		this.id = id;
		this.name = name;
		this.category = category;
		this.quantity = quantity;
		this.price = price;
	}
	
	@Override
	public String toString() {
		return "ID: "+id+" Name: "+name+" Category: "+category+" Quantity: "+quantity+" Price: "+price;
	}

	@Override
	public int compare(Product p1, Product p2) {
		// TODO Auto-generated method stub
		return 0;
	}

}

public class ComparatorMethods {

	public static void main(String[] args) {
		
		List<Product> products=new ArrayList<Product>();
		products.add(new Product(101, "Mobile","Electronics", 2, 40000));
		products.add(new Product(102, "Tshirt","Clothings", 4, 3000));
		products.add(new Product(103, "Laptop","Electronics", 1, 80000));
		products.add(new Product(104, "Camera","Electronics", 7, 400000));
		products.add(new Product(105, "Shirt","Clothings", 4, 5000));
		products.add(new Product(101, "Saree","Clothings", 5, 10000));
		
		products.sort(Comparator.comparing((Product p)->p.category)
						.thenComparingInt(p->p.quantity)
						.thenComparingDouble(p->p.price)
						.thenComparing(p->p.name));
		
		for(Product p: products) {
			System.out.println(p);
		}
		
	}

}
