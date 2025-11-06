package newhibernate.Dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.Query;

import java.util.*;
import java.util.stream.Collectors;

import newhibernate.Entity.Car;
import newhibernate.util.Connection;

public class CarDao {
	
	static EntityManager manager = Connection.getEntityManager();
	
	//Insert
	public static void insert(Car c) {
		EntityTransaction et = manager.getTransaction();
		if(manager.find(Car.class, c.getId())==null){
			et.begin();
			manager.persist(c);
			et.commit();
		}
		else System.out.println("Car allready Inserted");
	}
	
	//Delete
	public static Car deleteById(Integer id) {
		EntityTransaction et = manager.getTransaction();
		Car c = manager.find(Car.class, id);
		if(c==null){
			et.begin();
			manager.remove(c);
			et.commit();
			return c;
		}
		else System.out.println("No such car found");
		return null;
	}
	public static void deleteByModel(String model) {
		EntityTransaction et = manager.getTransaction();
		Query q = manager.createQuery("select c from Car c where c.model = :model").setParameter("model", model);
		List<Car> car = q.getResultList();
		car.stream().forEach(i ->{  et.begin();
									manager.remove(i);
									et.commit();
								});

	}
	public static void deleteByPrice(Double price) {
		EntityTransaction et = manager.getTransaction();
		Query q = manager.createQuery("select c from Car c where c.price = :price").setParameter("price", price);
		List<Car> car = q.getResultList();
		car.stream().forEach(i ->{  et.begin();
									manager.remove(i);
									et.commit();
								});
	}
	
	public static void deleteAll() {
		EntityTransaction et = manager.getTransaction();
			et.begin();
			Query q = manager.createQuery("delete from Car c");
			q.executeUpdate();
			et.commit();
		
	}
	
	
	
	//Find
	public static Car findById(Integer id) {
		Car c = manager.find(Car.class, id);
		return c;
	}
	public static Car findByModel(String model) {
		Car c = manager.find(Car.class, model);
		return c;
	}
	public static Car findByBrand(String brand) {
		Car c = manager.find(Car.class, brand);
		return c;
	}
	public static Car findByPrice(Double price) {
		Car c = manager.find(Car.class, price);
		return c;
	}
	public static List<Car> findAll() {
		Query q = manager.createQuery("select c from Car c");
		List<Car> c = q.getResultList();
		return c;
	}
	
	//Update
	public static void updateByBrand(Integer id, String newBrand) {
		EntityTransaction et = manager.getTransaction();
			et.begin();
			Car c = manager.find(Car.class, id);
			c.setBrand(newBrand);
			Car q = manager.merge(c);
			et.commit();
	
	}
	
	public static void updateByPrice(Integer id, Double price) {
		EntityTransaction et = manager.getTransaction();
			et.begin();
			Query c = manager.createQuery("update table Car c set c.brand = :cp where c.id = ci");
			c.setParameter("cp", price);
			c.setParameter("ci", id);
			et.commit();
	}
	
	public static void updateByModel(Integer id, String model) {
		EntityTransaction et = manager.getTransaction();
		et.begin();
		Car c = manager.find(Car.class, id);
		c.setBrand(model);
		Car q = manager.merge(c);
		et.commit();
	}
	
	//Grouping
	public static Map<String,List<Car>> groupByBrand(){
		return findAll().stream().collect(Collectors.groupingBy(Car::getBrand));
	}
	
	public static Map<Double,List<Car>> groupByPrice(){
		return findAll().stream().collect(Collectors.groupingBy(Car::getPrice));
	}
	
	public static Map<Double,List<Car>> groupByOnRoadPrice(){
		return findAll().stream().collect(Collectors.groupingBy(Car::getOnRoadPrice));
	}
	
	//sort
	public static List<Car> sortByIdAsc(){
		Query que = manager.createQuery("select c from Car c order by c.id asc");
		return que.getResultList();
	}
	public static List<Car> sortByIdDesc(){
		Query que = manager.createQuery("select c from Car c order by c.id desc");
		return que.getResultList();
	}
	
	public static List<Car> sortByPriceAsc(){
		Query que = manager.createQuery("select c from Car c order by c.id asc");
		return que.getResultList();
	}
	public static List<Car> sortByPriceDesc(){
		Query que = manager.createQuery("select c from Car c order by c.id desc");
		return que.getResultList();
	}
	
	public static List<Car> sortByOnRoadPriceAsc(){
		Query que = manager.createQuery("select c from Car c order by c.id asc");
		return que.getResultList();
	}
	public static List<Car> sortByOnRoadPriceDesc(){
		Query que = manager.createQuery("select c from Car c order by c.id desc");
		return que.getResultList();
	}
	
	
	

}
