package Files;

public class payload {

	public static String AddPlace() {
		return "{\r\n" + "  \"location\": {\r\n" + "    \"lat\": -38.383494,\r\n" + "    \"lng\": 33.427362\r\n"
				+ "  },\r\n" + "  \"accuracy\": 50,\r\n" + "  \"name\": \"Kuku Homestay\",\r\n"
				+ "  \"phone_number\": \"(+91) 8861756897\",\r\n" + "  \"address\": \"Ginwar Uttarakhand\",\r\n"
				+ "  \"types\": [\r\n" + "    \"hoomestay\",\r\n" + "    \"restaurant\"\r\n" + "  ],\r\n"
				+ "  \"website\": \"http://google.com\",\r\n" + "  \"language\": \"Hindi\"\r\n" + "}\r\n" + "";
	}

	public static String CoursePrice() {
		return "{\r\n" + "\"dashboard\": {\r\n" + "\"purchaseAmount\": 910,\r\n"
				+ "\"website\": \"rahulshettyacademy.com\"\r\n" + "},\r\n" + "\"courses\": [\r\n" + "{\r\n"
				+ "\"title\": \"Selenium Python\",\r\n" + "\"price\": 50,\r\n" + "\"copies\": 6\r\n" + "},\r\n"
				+ "{\r\n" + "\"title\": \"Cypress\",\r\n" + "\"price\": 40,\r\n" + "\"copies\": 4\r\n" + "},\r\n"
				+ "{\r\n" + "\"title\": \"RPA\",\r\n" + "\"price\": 45,\r\n" + "\"copies\": 10\r\n" + "}\r\n" + "]\r\n"
				+ "}\r\n" + "";
	}

	public static String AddBook(String isbn, String aisle) {
		String payload = "{\r\n" + "\r\n" + "\"name\":\"API Automation Project\",\r\n" + "\"isbn\":\"" + isbn
				+ "\",\r\n" + "\"aisle\":\"" + aisle + "\",\r\n" + "\"author\":\"Naveen Singh\"\r\n" + "}";

		return payload;
	}

	public static String DeleteBook(String isbn, String aisle) {
		String payload = "{ \r\n" + "\"ID\" : \"" + isbn + "" + aisle + "\"\r\n" + "} \r\n" + "";
		return payload;
	}

}
