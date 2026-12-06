package kentv.shopSimulatorBE;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class ShopSimulatorBETests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void contextLoadsAndFullJwtFlowWorks() throws Exception {
        // 1. Public /products returns all 8 catalog items
        mockMvc.perform(get("/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(8)))
                .andExpect(jsonPath("$[0].name", is("Kettle-Cooked Sea Salt Chips")));

        // 2. Protected routes reject unauthenticated calls with 401
        mockMvc.perform(post("/account"))
                .andExpect(status().isUnauthorized());
        mockMvc.perform(post("/purchase/history")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"username\":\"alice\"}"))
                .andExpect(status().isUnauthorized());

        // 3. Register user -> 201, duplicate register -> 409
        String credentials = "{\"username\":\"alice\",\"password\":\"secret123\"}";
        mockMvc.perform(post("/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(credentials))
                .andExpect(status().isCreated());

        mockMvc.perform(post("/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(credentials))
                .andExpect(status().isConflict());

        // 4. Wrong password -> 401
        mockMvc.perform(post("/authenticate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"username\":\"alice\",\"password\":\"wrong\"}"))
                .andExpect(status().isUnauthorized());

        // 5. Valid login -> 200 + JWT token
        MvcResult authResult = mockMvc.perform(post("/authenticate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(credentials))
                .andExpect(status().isOk())
                .andReturn();
        String jwt = authResult.getResponse().getContentAsString();

        // 6. Verify /account with JWT -> 200
        mockMvc.perform(post("/account")
                        .header("Authorization", "Bearer " + jwt))
                .andExpect(status().isOk());

        // 7. Add cart item with JWT -> 200
        mockMvc.perform(post("/addCart")
                        .header("Authorization", "Bearer " + jwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"username\":\"alice\",\"item\":\"Kettle-Cooked Sea Salt Chips\"}"))
                .andExpect(status().isOk());

        // 8. Submit purchase with decimal price -> 201 and preserved in /purchase/history
        mockMvc.perform(post("/purchase/add")
                        .header("Authorization", "Bearer " + jwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"username\":\"alice\",\"price\":12.87}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.username", is("alice")))
                .andExpect(jsonPath("$.price", is(12.87)));

        mockMvc.perform(post("/purchase/history")
                        .header("Authorization", "Bearer " + jwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"username\":\"alice\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].price", is(12.87)));
    }

}
