package product;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class FoodProduct extends Product{
	private LocalDate expiryDate ;

	public FoodProduct(String iD, String name, double price, String madeBy, LocalDate expiryDate) { 
		super(iD, name, price, madeBy);
		this.expiryDate = expiryDate;
	}

	@Override

	public double getFinalPrice() {
		long daysleft = ChronoUnit.DAYS.between(LocalDate.now(), expiryDate);
		// kalo expired gabole dijual 
		if (daysleft < 0) { 
			return 0 ; 
		} 
		// gunanya kalo expired day udah kurang dari 30 hari dikasi diskon 10%
		else if (daysleft < 30 ) { 
			return getPrice() * 0.9 ; 
		}
		else {
			return getPrice() ; 
		}
	}

	public int daysToExpire() {
		return (int) ChronoUnit.DAYS.between(LocalDate.now(), expiryDate);
	}

	public LocalDate getExpiryDate() {
		return expiryDate;
	}

	public void setExpiryDate(LocalDate expiryDate) {
		this.expiryDate = expiryDate;
	}

}
