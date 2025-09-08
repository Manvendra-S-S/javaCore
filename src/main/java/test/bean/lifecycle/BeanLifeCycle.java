package test.bean.lifecycle
;

import org.springframework.context.annotation.Bean;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

public class BeanLifeCycle {

	public BeanLifeCycle() {
	System.out.println("Bean Instantiated!");	
	}
	
	@PostConstruct
	public void postConstruct() {
		System.out.println(" postConstruct!");	
	}
	
	@PreDestroy
	public void preDestroy() {
		System.out.println(" preDestroy!");	
	}
	
	   public void initMethod() {
	        System.out.println("3. Custom init-method called");
	    }
	   
	   public void customDestroy() {
	        System.out.println("4. Custom destroy-method called");
	    }
	
}
