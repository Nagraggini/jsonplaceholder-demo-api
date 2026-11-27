package api.posts.postList;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.List;

import base.BaseApiTest;

class PostListTest extends BaseApiTest{

	@Test
	@DisplayName("Tast 501 – ")
	void test() {
		given()
		.when()
			.get("posts/")
		.then()
			.log().ifValidationFails()
			.statusCode(200)
			.body("$", notNullValue())
			.body("$",instanceOf(List.class))
			.body("size()",greaterThan(0))
			.body("$", everyItem(allOf(hasKey("userId"),hasKey("title"))));
		
	}

}
