package parallelExecution;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Register {
	
	@Test(priority=1)
	public void registerWithOnlyMandatoryFields() {
		System.out.println("Register->registerWithOnlyMandatoryFields-> "+Thread.currentThread().getName()); 
		
	}

	
	@Test(priority=2)
	public void registerWithAllFields() {
		System.out.println("Register->registerWithAllFields-> "+Thread.currentThread().getName()); 
		
	}
	
	@Test(priority=3)
	public void registerWithOutProvidingAnyFields() {
		System.out.println("Register->registerWithOutProvidingAnyFields-> "+Thread.currentThread().getName()); 
		
	}
	
	@Test(priority=4)
	public void registerADuplicateAccount() {
		System.out.println("Register->registerADuplicateAccount-> "+Thread.currentThread().getName()); 
		
	}
}
