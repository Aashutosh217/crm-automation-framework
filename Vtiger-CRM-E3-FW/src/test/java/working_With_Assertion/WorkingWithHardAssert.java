package working_With_Assertion;

import org.testng.Assert;
import org.testng.annotations.Test;

public class WorkingWithHardAssert {
	@Test
	public void case1() {
		String a="Hardik";
		String b="Hardik";
		String c="Amit";
		
		Assert.assertEquals(a, b);
		Assert.assertNotEquals(b, c);
		
		Assert.assertTrue(a.equals(b));
		Assert.assertTrue(b.equals(a));
		
		Assert.assertFalse(a.equals(c));
		Assert.assertFalse(b.equals(c));
		
		Object obj = null;
		Object obj1=new Object();
		
		Assert.assertNull(obj);
		Assert.assertNotNull(obj1);

	}
}
