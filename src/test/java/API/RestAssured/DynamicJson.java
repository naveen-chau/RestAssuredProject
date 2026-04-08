package API.RestAssured;

import static io.restassured.RestAssured.given;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Files.ReusableMethod;
import Files.payload;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class DynamicJson {

	@Test(dataProvider = "BookData")
	public void addBook(String isbn, String asile) throws InterruptedException {

		//Adding multiple books
		//// Parameterization of the API tests with multiple data sets
		RestAssured.baseURI = "http://216.10.245.166";

		String response = given().log().all().header("Content-Type", "application/json")
				.body(payload.AddBook(isbn, asile)).when().post("/Library/Addbook.php").then().log().all().assertThat()
				.statusCode(200).extract().asString();

		System.out.println("Raw Response: " + response);

		// Parse the JSON response
		JsonPath js = ReusableMethod.rawJson(response);
		String id = js.getString("ID");

		System.out.println("Book ID: " + id);

	//Delete the book after adding it

		String deleteResponse = given().log().all().header("Content-Type", "application/json")
				.body(payload.DeleteBook(isbn, asile)).when().post("/Library/DeleteBook.php").then().log().all()
				.assertThat().statusCode(200).extract().asString();

		JsonPath js1 = ReusableMethod.rawJson(deleteResponse);
		js1.getString("msg");

		System.out.println("Delete Response: " + deleteResponse);
	}

	@DataProvider(name = "BookData")
	public Object[][] getData() {
		return new Object[][] { { "bha", "567" }, { "rsc", "234" }, { "neel", "909" } };
	}
}