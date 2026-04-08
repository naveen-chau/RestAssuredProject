package Files;

import io.restassured.path.json.JsonPath;

public class complexJsonParse {

	public static void main(String[] args) {

		JsonPath js = new JsonPath(payload.CoursePrice());

		// Print No of courses returned by API

		int count = js.getInt("courses.size()");
		System.out.println("No.of courses: " + count);

		// Print Purchase Amount

		int TotalPurchaseAmount = js.getInt("dashboard.purchaseAmount");
		System.out.println("Total Purchase Amount: " + TotalPurchaseAmount);

		// Print Title of the first course

		String FirstCourseTitle = js.getString("courses[0].title");
		System.out.println("First Course title: " + FirstCourseTitle);

		// Print All course titles and their respective Prices

		for (int i = 0; i < count; i++) {

			String CourseTitle = js.getString("courses[" + i + "].title");

			int CoursePrice = js.getInt("courses[" + i + "].price");

			System.out.println("Course Title: " + CourseTitle + " and Price: " + CoursePrice);

			// Print no of copies sold by RPA Course

			if (CourseTitle.equalsIgnoreCase("RPA")) {
				int NoOfCopies = js.getInt("courses[" + i + "].copies");
				System.out.println("No.of copies sold by RPA Course: " + NoOfCopies);
				break;

			}
		}
	}
}
