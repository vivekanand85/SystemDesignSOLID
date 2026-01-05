package systemdesig;

interface Customer{
	double getDisc();
}
class Reg implements Customer{
	public double getDisc() {
		return 12;
	}
}
class Vip implements Customer{
	public double getDisc() {
		return 20;
	}
}
class SuperVip implements Customer{
	public double getDisc() {
		return 120;
	}
}
class DiscountService {
	Customer customer;
	public DiscountService(Customer customer) {
		this.customer=customer;
	}
	double discount(){
		return customer.getDisc();	}
}
public class OCPcl {
public static void main(String[]args) {
	Customer customer=new Vip();
	DiscountService discountService=new DiscountService(customer);
	System.out.println(discountService.discount());
}
}
