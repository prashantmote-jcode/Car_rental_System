package newhibernate.Entity;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

import newhibernate.Dao.CarDao;

public class User {
	public static void main(String[] args) {
//		Car c = new Car();
//		c.setId(102);
//		c.setBrand("RR");
//		c.setModel("Ghost");
//		c.setPrice(50000.00);
//		double d = c.getPrice() + 0.18 * c.getPrice();
//		c.setOnRoadPrice(d);
//		c.setResDate(LocalDate.now());
//		
//		CarDao.insert(c);
//		
//		Car a = new Car();
//		a.setId(103);
//		a.setBrand("Lambo");
//		a.setModel("Urus");
//		a.setPrice(40000.00);
//		d = a.getPrice() + 0.18 * a.getPrice();
//		a.setOnRoadPrice(d);
//		a.setResDate(LocalDate.now());
//		
//		CarDao.insert(a);
//		
//		CarDao.deleteAll();
		
//		System.out.println(CarDao.sortByIdAsc());
//		System.out.println("===========================================");
//		System.out.println(CarDao.sortByIdDesc());
		
		System.out.println("Welcome to Lambdas Cab Services...");
		String conti = null;
		do 
		{
			System.out.println("\n1Select Your choice for Following Services....");
			System.out.println("Press 1 to Insert the car_info in our system..");
			System.out.println("Press 2 to Update the Data...");
			System.out.println("Press 3 to Delete the data");
			System.out.println("Press 4 to Access the Data present in our system...");
			System.out.println("Press 5 to to Access the Records as per group");
			System.out.println("Press 6 to to Access the sorted records");
			System.out.println("\nNow Enter your Choice here: ");
			Scanner sc = new Scanner(System.in);
			int choice = sc.nextInt();
			System.out.println();
			switch(choice) {
			case 1: System.out.println("Enter the no of records you want to Enter: ");
				int n = sc.nextInt();
				for(int i = 0 ; i < n; i++) {
					Car c = new Car();
					System.out.print("Enter Id: "); 
					c.setId(sc.nextInt());
					System.out.print("Enter Brand: ");
					c.setBrand(sc.next().toLowerCase());
					System.out.print("Enter Model: ");
					c.setModel(sc.next().toLowerCase());
					System.out.print("Enter Price: ");
					c.setPrice(sc.nextDouble());
					double d = c.getPrice() + 0.18 * c.getPrice();
					c.setOnRoadPrice(d);
					c.setResDate(LocalDate.now());
					CarDao.insert(c);
					System.out.println("Data Inseted Succesfully....\n");
				}
				System.out.println("\nThanks for visiting..");
				break;
			
			case 2: System.out.println("What would you like to Update in record...");
					System.out.println("1.Press 'price' to update Price");
					System.out.println("2.Press 'brand' to update Brand");
					System.out.println("3.Press 'model' to update Model");
					System.out.print("Please Enter your choice: ");
					String s = sc.next().toLowerCase();
					switch(s) {
						case "model": System.out.print("Enter id for which want to update: ");
							int id = sc.nextInt();
							System.out.print("Enter new Model: ");
							String m = sc.next().toLowerCase();
							CarDao.updateByModel(id, m);
							System.out.println("Updation perform Successfully..");
							break;
							
						case "brand": System.out.print("Enter id for which want to update: ");
							int id1 = sc.nextInt();
							System.out.print("Enter new Brand: ");
							String m1 = sc.next().toLowerCase();
							CarDao.updateByModel(id1, m1);
							System.out.println("Updation perform Successfully..");
							break;
							
						case "price": System.out.print("Enter id for which want to update: ");
							int id2 = sc.nextInt();
							System.out.print("Enter new Price: ");
							double m2 = sc.nextDouble();
							CarDao.updateByPrice(id2, m2);
							System.out.println("Updation perform Successfully..");
							break;
						default: System.out.println("Enter Valid Choice...");
					}
					break;
				case 3: System.out.println("How would you like to Delete the record..");
						System.out.println("1. By using id: ");
						System.out.println("2. By price: ");
						System.out.println("3. By model: ");
						System.out.println("4. to delete all records: ");
						System.out.print("Please Enter your Choice: ");
						int x = sc.nextInt();
						
						switch(x) {
							case 1: System.out.print("Enter Id: ");
									int id = sc.nextInt();
									CarDao.deleteById(id);
									System.out.println("Done!!");
									break;
							case 2: System.out.println("Enter price: ");
									double pr = sc.nextDouble();
									CarDao.deleteByPrice(pr);
									System.out.println("Done!!");
									break;
							case 3: System.out.println("Enter Model: ");
									String mod = sc.next().toLowerCase();
									CarDao.deleteByModel(mod);
									System.out.println("Done!!");
									break;
							default:System.out.println("Enter valid input...");
									
						}
						break;
				case 4: System.out.println("How would you want to access the data: ");
						System.out.println("1. by using Id");
						System.out.println("2. by using price");
						System.out.println("3. by using model");
						System.out.println("4. by using brand");
						System.out.println("5. Access All");
						System.out.print("Enter your choice: ");
						int y = sc.nextInt();
						
						switch(y) {
							case 1: System.out.print("Enter Id to Access: ");
									Car c = CarDao.findById(sc.nextInt());
									System.out.println(c);
									break;
							case 2: System.out.print("Enter price to access records: ");
									Car h = CarDao.findByPrice(sc.nextDouble());
									System.out.println(h);
									break;
							case 3: System.out.print("Enter Brand to access records: ");
									Car k = CarDao.findByBrand(sc.nextLine());
									System.out.println(k);
									break;
							case 4: System.out.print("Enter Model to access records: ");
									Car l = CarDao.findByBrand(sc.nextLine());
									System.out.println(l);
									break;
							case 5: List<Car> m = CarDao.findAll();
									System.out.println(m);
									break;
							default:System.out.println("Enter Correct option..");
						
						}
						break;
				case 5: System.out.println("Enter 1 for grouping by Brand while \n2 for grouping by price\n 3 for grouping by on road price");
						System.out.print("please enter your choice: ");
						int r = sc.nextInt();
						switch(r) {
							case 1: System.out.println(CarDao.groupByBrand());
									break;
							case 2: System.out.println(CarDao.groupByPrice());
									break;
							case 3: System.out.println(CarDao.groupByOnRoadPrice());
									break;
							default: System.out.println("Enter valid Choice..");
						}
						break;
				case 6: System.out.println("press 1 to sort in Asc order\n 2 to sort in Desc order");
						System.out.print("Enter your choice: ");
						int w = sc.nextInt();
						switch(w) {
							case 1: System.out.println("Arrange record in Asc order based on: ");
									System.out.println("enter ia for id");
									System.out.println("enter pa for price");
									System.out.print("Enter your choice: ");
									String j = sc.next().toLowerCase();
									switch(j) {
										case "ia":System.out.println(CarDao.sortByIdAsc());
												break;
										case "pa": System.out.println(CarDao.sortByPriceAsc());
												break;
										default:System.out.println("Enter valid input..");
									}
							case 2: System.out.println("Arrange record in Asc order based on: ");
								System.out.println("enter id for id");
								System.out.println("enter pd for price");
								System.out.print("Enter your choice: ");
								String o = sc.next().toLowerCase();
								switch(o) {
									case "id":System.out.println(CarDao.sortByIdDesc());
											break;
									case "pd": System.out.println(CarDao.sortByPriceDesc());
											break;
									default:System.out.println("Enter valid input..");
								}
							default: System.out.println("Enter your Choice...");
							
						}
						break;
				default : System.out.println("Enter valid input..");
					
				
	
			}
			System.out.println("Do you want to Continye \n press yes to Continue else ...");
			conti = sc.next().toLowerCase();
		}while(conti.equals("yes"));
		System.out.println("Thanks for visiting...\nPlease visit again!!!");
		
	}

}
