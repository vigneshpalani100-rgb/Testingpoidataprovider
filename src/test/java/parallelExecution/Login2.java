package parallelExecution;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import listeners.Mylisteners;

@Listeners({Mylisteners.class})
public class Login2 {
	
	@Test(priority=1)
	public void LoginWithValidCredentials() {
		System.out.println("Login->LoginWithValidCredentials-> "+Thread.currentThread().getName()); 
		
	}

	@Test(priority=2)
	public void LoginWithValidEmailAndInvalidPassword() {
		System.out.println("Login->LoginWithValidEmailAndInvalidPassword-> "+Thread.currentThread().getName()); 
		Assert.assertTrue(false);
	}
	
	@Test(priority=3,timeOut = 1000)
	public void LoginWithinValidEmailAndvalidPassword() throws InterruptedException {
		Thread.sleep(2000);
		System.out.println("Login->LoginWithinValidEmailAndvalidPassword-> "+Thread.currentThread().getName()); 
		
	}
	
	@Test(priority=4,dependsOnMethods = {"LoginWithValidEmailAndInvalidPassword"})
	public void LoginWithinValidCredentials() {
		System.out.println("Login->LoginWithinValidCredentials-> "+Thread.currentThread().getName()); 
		
	}
	
	@Test(priority=5)
	public void LoginWithoutCredentials() {
		System.out.println("Login->LoginWithoutCredentials-> "+Thread.currentThread().getName()); 
		
	}
}
