package parallelExecution;

import org.testng.annotations.Test;

public class Search {

	
	@Test(priority=1)
	public void SearchAValidProduct() {
		System.out.println("Search->SearchAValidProduct-> "+Thread.currentThread().getName()); 
		
	}
	
	@Test(priority=2)
	public void SearchAnInValidProduct() {
		System.out.println("Search->SearchAnInValidProduct-> "+Thread.currentThread().getName()); 
		
	}
	
	@Test(priority=3)
	public void SearchNoProduct() {
		System.out.println("Search->SearchNoProduct-> "+Thread.currentThread().getName()); 
		
	}
}
