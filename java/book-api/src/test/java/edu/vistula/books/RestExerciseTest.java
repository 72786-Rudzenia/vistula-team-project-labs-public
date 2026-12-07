package edu.vistula.books;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.test.web.servlet.MockMvc;
import com.fasterxml.jackson.databind.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest @AutoConfigureMockMvc @Tag("exercise") @ExtendWith(OutputCaptureExtension.class)
class RestExerciseTest {
 @Autowired MockMvc mvc; @Autowired ObjectMapper mapper;
 private JsonNode json(String text)throws Exception{return mapper.readTree(text);}
 private JsonNode create(String endpoint,String body)throws Exception{return json(mvc.perform(post(endpoint).contentType("application/json").content(body)).andExpect(status().isCreated()).andReturn().getResponse().getContentAsString());}
 private JsonNode getJson(String path)throws Exception{return json(mvc.perform(get(path)).andExpect(status().isOk()).andReturn().getResponse().getContentAsString());}
 private void checkLogin(String value){assertTrue(value.matches("[A-Za-z0-9][A-Za-z0-9-]{0,38}"));assertNotEquals("TODO",value);assertNotEquals("YOUR-LOGIN",value);String expected=System.getProperty("studentId");if(expected!=null)assertEquals(expected,value);}
 @Test void task01BookStudent()throws Exception{
  long id=create("/api/books","{\"title\":\"A\",\"description\":\"B\"}").path("id").asLong();
  checkLogin(getJson("/api/books/"+id).path("studentId").asText());
  JsonNode list=getJson("/api/books");boolean found=false;for(JsonNode b:list){if(b.path("id").asLong()==id){checkLogin(b.path("studentId").asText());found=true;}}assertTrue(found);
 }
 @Test void task02StudentGet()throws Exception{
  JsonNode s=getJson("/api/student");checkLogin(s.path("studentId").asText());assertTrue(s.path("groupId").asInt()>0);assertEquals("John",s.path("firstName").asText());assertEquals("Doe",s.path("lastName").asText());
 }
 @Test void task03StudentPost(CapturedOutput output)throws Exception{
  String body="{\"studentId\":\"synthetic-visitor\",\"groupId\":6,\"firstName\":\"Ada\",\"lastName\":\"Example\"}";
  JsonNode response=json(mvc.perform(post("/api/student").contentType("application/json").content(body)).andExpect(status().isOk()).andReturn().getResponse().getContentAsString());
  assertEquals(json(body),response);
  String log=output.getAll();String expected=System.getProperty("studentId");
  assertTrue(log.lines().anyMatch(line->line.contains("Info from studentId=")&&line.contains("synthetic-visitor")&&line.contains("Ada")&&line.contains("Example")&&(expected==null||line.contains("Info from studentId="+expected+" " )||line.contains("Info from studentId="+expected+"," )||line.contains("Info from studentId="+expected+";"))),"Expected a log line with own login and incoming student data");
 }
 @Test void task04BookIsbn()throws Exception{
  long id=create("/api/books","{\"title\":\"A\",\"description\":\"B\",\"isbn\":\"111\"}").path("id").asLong();
  assertEquals("111",getJson("/api/books/"+id).path("isbn").asText());
  mvc.perform(put("/api/books/"+id).contentType("application/json").content("{\"title\":\"C\",\"description\":\"D\",\"isbn\":\"222\"}")).andExpect(status().isOk());
  assertEquals("222",getJson("/api/books/"+id).path("isbn").asText());
 }
 @Test void task05Author()throws Exception{
  long id=create("/api/authors","{\"firstName\":\"Ada\",\"lastName\":\"Example\"}").path("id").asLong();
  assertTrue(id>0);assertEquals("Ada",getJson("/api/authors/"+id).path("firstName").asText());
  assertTrue(getJson("/api/authors").isArray());mvc.perform(get("/api/authors/9223372036854775807")).andExpect(status().isNotFound());
 }
 @Test void task06Relation()throws Exception{
  long a=create("/api/authors","{\"firstName\":\"A\",\"lastName\":\"One\"}").path("id").asLong();
  long b=create("/api/authors","{\"firstName\":\"B\",\"lastName\":\"Two\"}").path("id").asLong();
  long x=create("/api/books","{\"title\":\"X\",\"authorId\":"+a+"}").path("id").asLong();
  long y=create("/api/books","{\"title\":\"Y\",\"authorId\":"+a+"}").path("id").asLong();
  assertEquals(a,getJson("/api/books/"+x).path("authorId").asLong());assertEquals(2,getJson("/api/authors/"+a+"/books").size());
  mvc.perform(put("/api/books/"+y).contentType("application/json").content("{\"title\":\"Y\",\"authorId\":"+b+"}")).andExpect(status().isOk());
  assertEquals(1,getJson("/api/authors/"+a+"/books").size());assertEquals(1,getJson("/api/authors/"+b+"/books").size());
  mvc.perform(post("/api/books").contentType("application/json").content("{\"title\":\"Z\",\"authorId\":9223372036854775807}")).andExpect(status().isNotFound());
 }
}
