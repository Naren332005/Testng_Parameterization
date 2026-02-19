package demo;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;


public class DataproviderDemo {
	@DataProvider(name="numbers")
   public Object[][] numbersData(){
	   
	   return new Object[][] {
		   {1,2,3},
		   {5,5,10},
		   {10,20,30}
	   };
	   }
	@Test(dataProvider="numbers")
   
   public void addTest(int a,int b,int expected) {
	   int actual=a+b;
	   Assert.assertEquals(actual, expected,"Sum mismatch");
	   System.out.println(a + "+" + b +"=" +actual);
   }
}

