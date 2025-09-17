//import com.fasterxml.jackson.core.JsonProcessingException;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import entities.Employee;
//import io.restassured.RestAssured;
//import io.restassured.http.ContentType;
//import io.restassured.response.Response;
//import org.hamcrest.Matchers;
//import org.junit.jupiter.api.Test;
//
//import static org.hamcrest.Matchers.hasKey;
//
//public class RestAssuredCrud {
//
//    @Test
//    public void getEmployeesTest(){
//        RestAssured.baseURI = "https://dummy.restapiexample.com/api/v1";
//        Response response = RestAssured.when().get("/employees");
//
//        response.then().assertThat().statusCode(200);
//        response.then().log().body();
//        // Schema verification
//        response.then().assertThat().body("$", hasKey("status"));
//        response.then().assertThat().body("$", hasKey("data"));
//        response.then().assertThat().body("data[0]", hasKey("id"));
//        response.then().assertThat().body("data[0]", hasKey("employee_name"));
//        response.then().assertThat().body("data[0]", hasKey("employee_salary"));
//        response.then().assertThat().body("data[0]", hasKey("employee_age"));
//        response.then().assertThat().body("data[0]", hasKey("profile_image"));
//    }
//
//    @Test
//    public void getEmployeeTest(){
//        RestAssured.baseURI = "https://dummy.restapiexample.com/api/v1";
//        Response response = RestAssured.given().pathParam("id", "2")
//                .when().get("employee/{id}");
//
//        response.then().assertThat().statusCode(200);
//        //Schema verification - prop exist?
//        response.then().log().body();
//
//        response.then().assertThat().body("$", hasKey("status"));
//        response.then().assertThat().body("$", hasKey("data"));
//        response.then().assertThat().body("$", hasKey("message"));
//        response.then().assertThat().body("data", hasKey("id"));
//        response.then().assertThat().body("data", hasKey("employee_name"));
//        response.then().assertThat().body("data", hasKey("employee_salary"));
//        response.then().assertThat().body("data", hasKey("employee_age"));
//        response.then().assertThat().body("data", hasKey("profile_image"));
//
//
//        // Data verification
//        response.then().assertThat().body("data.id", Matchers.equalTo(2));
//        response.then().assertThat().body("data.employee_name", Matchers.equalTo("Garrett Winters"));
//    }
//
//    @Test
//    public void postEmployeeTest() throws JsonProcessingException {
//        RestAssured.baseURI = "https://dummy.restapiexample.com/api/v1";
//
//        Employee employee = new Employee();
//        employee.setName("Jorge");
//        employee.setSalary("6000");
//        employee.setAge("28");
//
//        ObjectMapper mapper = new ObjectMapper();
//        String payload = mapper.writeValueAsString(employee);
//        System.out.println(payload);
//
//        Response response = RestAssured.given().contentType(ContentType.JSON).accept(ContentType.JSON).body(payload)
//                .when().post("/create");
//
//        response.then().assertThat().statusCode(200);
//        response.then().assertThat().body("data.name", Matchers.equalTo(employee.getName()));
//        response.then().assertThat().body("data.salary", Matchers.equalTo(employee.getSalary()));
//        response.then().assertThat().body("data.age", Matchers.equalTo(employee.getAge()));
//        response.then().assertThat().body("message", Matchers.equalTo("Successfully! Record has been added."));
//        response.then().log().body();
//    }
//
//    @Test
//    public void putEmployee() throws JsonProcessingException {
//        RestAssured.baseURI = "https://dummy.restapiexample.com/api/v1";
//
//        Employee employee = new Employee();
//        employee.setName("Updated");
//        employee.setSalary("3500");
//        employee.setAge("29");
//
//        ObjectMapper mapper = new ObjectMapper();
//        String payload = mapper.writeValueAsString(employee);
//        System.out.println(payload);
//
//        Response response = RestAssured.given().contentType(ContentType.JSON).accept(ContentType.JSON).body(payload)
//                .and().pathParam("id", "1")
//                .when().put("/update/{id}");
//
//        response.then().log().body();
//
//        response.then().assertThat().statusCode(200);
//
//        response.then().assertThat().body("status", Matchers.equalTo("success"));
//        response.then().assertThat().body("message", Matchers.equalTo("Successfully! Record has been updated."));
//        response.then().assertThat().body("data.name", Matchers.equalTo(employee.getName()));
//        response.then().assertThat().body("data.salary", Matchers.equalTo(employee.getSalary()));
//        response.then().assertThat().body("data.age", Matchers.equalTo(employee.getAge()));
//    }
//
//    @Test
//    public void deleteEmployeeTest(){
//        RestAssured.baseURI = "https://dummy.restapiexample.com/api/v1";
//        String idToDelete = "3";
//
//        Response response = RestAssured.given().pathParam("id", idToDelete)
//                .when().delete("/delete/{id}");
//
//        response.then().log().body();
//
//        response.then().assertThat().statusCode(200);
//
//        response.then().assertThat().body("status", Matchers.equalTo("success"));
//        response.then().assertThat().body("data", Matchers.equalTo(idToDelete));
//        response.then().assertThat().body("message", Matchers.equalTo("Successfully! Record has been deleted"));
//
//    }
//
//}
