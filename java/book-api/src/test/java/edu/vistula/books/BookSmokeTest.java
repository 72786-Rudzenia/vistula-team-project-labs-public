package edu.vistula.books;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import com.fasterxml.jackson.databind.ObjectMapper;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest @AutoConfigureMockMvc
class BookSmokeTest {
 @Autowired MockMvc mvc; @Autowired ObjectMapper mapper;
 @Test void crud() throws Exception {
  var response=mvc.perform(post("/api/books").contentType("application/json").content("{\"title\":\"Java\",\"description\":\"Intro\"}")).andExpect(status().isCreated()).andReturn();
  long id=mapper.readTree(response.getResponse().getContentAsString()).get("id").asLong();
  mvc.perform(get("/api/books/"+id)).andExpect(status().isOk()).andExpect(jsonPath("$.title").value("Java"));
  mvc.perform(put("/api/books/"+id).contentType("application/json").content("{\"title\":\"Updated\",\"description\":\"New\"}")).andExpect(status().isOk());
  mvc.perform(get("/api/books/"+id)).andExpect(jsonPath("$.title").value("Updated"));
  mvc.perform(delete("/api/books/"+id)).andExpect(status().isNoContent());
  mvc.perform(get("/api/books/"+id)).andExpect(status().isNotFound());
 }
}
