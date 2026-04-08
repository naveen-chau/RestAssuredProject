package Files;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.path.json.JsonPath;

public class sumValidation {

	@Test

	public void SumOfCourses() {
		int sum = 0;
		JsonPath js = new JsonPath(payload.CoursePrice());

		int count = js.getInt("courses.size()");

		for (int i = 0; i < count; i++) {

			int price = js.getInt("courses[" + i + "].price");
			int copies = js.getInt("courses[" + i + "].copies");
			int amount = price * copies;
			sum = sum + amount;
		}
		System.out.println("Sum of all courses: " + sum);

		int TotlalPurchaseAmount = js.getInt("dashboard.purchaseAmount");

		System.out.println("Total Purchase Amount: " + TotlalPurchaseAmount);

		Assert.assertEquals(sum, TotlalPurchaseAmount);

	}

}
