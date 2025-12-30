package parallelExecution;

import org.testng.annotations.Test;

public class Search2 {

	
	@Test(priority=1)
	public void SearchAValidProduct2() {
		System.out.println("Search->SearchAValidProduct2-> "+Thread.currentThread().getName()); 
		
	}
	
	@Test(priority=2)
	public void SearchAnInValidProduct2() {
		System.out.println("Search->SearchAnInValidProduct2-> "+Thread.currentThread().getName()); 
		
	}
	
	@Test(priority=3)
	public void SearchNoProduct2() {
		System.out.println("Search->SearchNoProduct2-> "+Thread.currentThread().getName()); 
		
	}
}
