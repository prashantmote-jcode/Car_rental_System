package newhibernate.Entity;

import java.time.LocalDate;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import org.hibernate.annotations.CreationTimestamp;
import lombok.Data;

@Entity
@Data
@Table(name = "car_info")
public class Car {
	@Id
	private Integer id;
	private String model;
	private String brand;
	private Double price;
	private Double onRoadPrice;
	@CreationTimestamp
	private LocalDate resDate;
	@Override
	public String toString() {
		return "\nCar [id=" + id + ", model=" + model + ", brand=" + brand + ", price=" + price + ", onRoadPrice="
				+ onRoadPrice + ", resDate=" + resDate + "]";
	}
	
	
}