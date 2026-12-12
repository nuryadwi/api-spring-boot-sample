package com.belajar.demo;

import com.belajar.demo.entity.Order;
import com.belajar.demo.entity.OrderItem;
import com.belajar.demo.entity.Product;
import com.belajar.demo.repository.OrderRepository;
import com.belajar.demo.repository.ProductRepository;
import com.belajar.demo.security.JwtService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private JsonMapper jsonMapper;

    @Autowired
    private JwtService jwtService;

    @Test
    @WithMockUser(username = "dwi", authorities = {"ROLE_USER"})
    void getAllOrdersReturnsOkWithoutOuterTransaction() throws Exception {
        mockMvc.perform(get("/api/orders"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());
    }

    @Test
    @WithMockUser(username = "dwi", authorities = {"ROLE_USER"})
    void createOrderReturnsCreatedWithoutOuterTransaction() throws Exception {
        Product before = productRepository.findById(1L).orElseThrow();
        Integer originalStock = before.getStock();
        Long createdOrderId = null;

        try {
            String body = """
                    {
                      "items": [
                        { "productId": 1, "quantity": 1 }
                      ]
                    }
                    """;

            MvcResult result = mockMvc.perform(post("/api/orders")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(body))
                    .andExpect(status().isCreated())
                    .andExpect(jsonPath("$.id").exists())
                    .andExpect(jsonPath("$.items[0].product.id").value(1))
                    .andReturn();

            JsonNode json = jsonMapper.readTree(result.getResponse().getContentAsString());
            createdOrderId = json.get("id").asLong();
        } finally {
            if (createdOrderId != null) {
                orderRepository.deleteById(createdOrderId);
            }
            Product after = productRepository.findById(1L).orElseThrow();
            after.setStock(originalStock);
            productRepository.save(after);
        }
    }

    @Test
    @WithMockUser(username = "dwi", authorities = {"ROLE_USER"})
    void createOrderWithEmptyItemsReturnsBadRequest() throws Exception {
        mockMvc.perform(post("/api/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"items\": []}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").exists());
    }

    @Test
    @WithMockUser(username = "dwi", authorities = {"ROLE_USER"})
    void createOrderWithNullProductIdReturnsBadRequest() throws Exception {
        mockMvc.perform(post("/api/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"items\": [{\"productId\": null, \"quantity\": 1}]}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").exists());
    }

    @Test
    @WithMockUser(username = "dwi", authorities = {"ROLE_USER"})
    void createOrderWithZeroQuantityReturnsBadRequest() throws Exception {
        mockMvc.perform(post("/api/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"items\": [{\"productId\": 1, \"quantity\": 0}]}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").exists());
    }

    @Test
    @WithMockUser(username = "dwi", authorities = {"ROLE_USER"})
    void createOrderWithMissingProductReturnsNotFound() throws Exception {
        mockMvc.perform(post("/api/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"items\": [{\"productId\": 999999, \"quantity\": 1}]}"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").exists());
    }

    @Test
    @WithMockUser(username = "dwi", authorities = {"ROLE_USER"})
    void createOrderWithInsufficientStockReturnsBadRequest() throws Exception {
        mockMvc.perform(post("/api/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"items\": [{\"productId\": 1, \"quantity\": 999999}]}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").exists());
    }

    @Test
    void malformedBearerHeaderReturnsUnauthorizedNot500() throws Exception {
        mockMvc.perform(get("/api/orders")
                        .header("Authorization", "Bearer"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void tokenForMissingUserReturnsUnauthorizedNot500() throws Exception {
        String token = jwtService.generateToken(new User("ghost_user_404", "x", List.of()));
        mockMvc.perform(get("/api/orders")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @WithMockUser(username = "dwi", authorities = {"ROLE_USER"})
    void createOrderWithFlatPayloadReturnsBadRequest() throws Exception {
        mockMvc.perform(post("/api/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"productId\": 1, \"quantity\": 1}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").exists());
    }

    @Test
    void orderToStringDoesNotStackOverflow() {
        Order order = new Order();
        order.setUsername("dwi");
        OrderItem item = new OrderItem();
        item.setQuantity(1);
        item.setUnitPrice(100.0);
        item.setSubtotal(100.0);
        order.addItem(item);

        assertDoesNotThrow(order::toString);
    }
}
