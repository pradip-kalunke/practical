package extra;

import org.junit.jupiter.api.Test;

import junit.framework.Assert;

public class TestAO {

	@Test
	public void testMult() {
		ArithOp obj = new ArithOp();
		int x = 10, y = 5; // doc sum15
		int expMult = 50; // doc
		int actMult = obj.mult(x, y);
		Assert.assertEquals(expMult, actMult);
	}

	@Test
	public void testSum() {
		ArithOp obj = new ArithOp();
		int x = 10, y = 5; // doc sum15
		int expSum = 15;
		int actRes = obj.sum(x, y);
		Assert.assertEquals(expSum, actRes);

	}
}
