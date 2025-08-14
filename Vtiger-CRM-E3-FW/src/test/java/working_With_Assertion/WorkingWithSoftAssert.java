package working_With_Assertion;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class WorkingWithSoftAssert {
	@Test
	public void case1() {
		String a="Hardik";
		String b="Hardik";
		String c="Amit";
		
		SoftAssert sa=new SoftAssert();
		
		sa.assertEquals(a, b);
		sa.assertNotEquals(c, b);
		System.out.println("Assert equals methods done");
		
		sa.assertTrue(a.equals(b));
		sa.assertTrue(b.equals(a));
		sa.assertFalse(a.equals(c));
		sa.assertFalse(b.equals(c));
		System.out.println("Assert boolean methods is done");
		
		Object obj = null;
		Object obj1=new Object();
		
		sa.assertNull(obj);
		sa.assertNotNull(obj1);
		System.out.println("Assert Null methods done");
		
		sa.assertAll();

	}
}
