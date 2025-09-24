package fr.isitc.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import fr.isitc.demo.repository.EmployeeRpository;

@SpringBootApplication
public class DemoApplication implements Runnable{



	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);


	}
	

	@Override
	public void run() {
	}

}
