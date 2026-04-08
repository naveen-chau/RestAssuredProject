package Files;

import io.restassured.path.json.JsonPath;

public class ReusableMethod {

	public static JsonPath rawJson(String response) {
		JsonPath js1 = new JsonPath(response);
		return js1;
	}

}
