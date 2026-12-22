import com.example.cicd1_catalog_service.controller.ProductController;
import com.example.cicd1_catalog_service.dto.CreateProductRequest;
import com.example.cicd1_catalog_service.model.Category;
import com.example.cicd1_catalog_service.model.Product;
import com.example.cicd1_catalog_service.service.ProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import java.math.BigDecimal;
import java.util.List;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

// Cant get this to work, wierd errors
@WebMvcTest(value = ProductController.class)
class ProductControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @MockitoBean
    private ProductService productService;

    @Test
    void returnsProductsAsJson() throws Exception {
        BigDecimal price = new BigDecimal("100");
        Product laptop = new Product();
        laptop.setName("Laptop");
        laptop.setPrice(new BigDecimal("799.99"));
        when(productService.getByMinPrice(price)).thenReturn(List.of(laptop));

        mockMvc.perform(get("/products/min-price").param("price","100"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Laptop"));
        verify(productService).getByMinPrice(price);
    }

    // 7. Missing Price parameter
    /*@Test
    void missingPriceReturnsBadRequest() throws Exception {
        Product laptop = new Product();
        laptop.setName("Laptop");

        mockMvc.perform(get("/products/min-price"))
                .andExpect(status().isBadRequest());
        verifyNoInteractions(productService);
    }*/

    // 8. Find products by category
    /*@Test
    void returnsProductsByCategory(){
        Product laptop = new Product();
        laptop.setName("Laptop");
        laptop.setCategory(1L, "Computers"));

        when(productService.getByCategoryName("Computers")).thenReturn(List.of(laptop));
        mockMvc.perform(get("/products/by-category").param("name","Computers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Laptop"))
                .andExpect(jsonPath("$[0].category.name").value("Computers"));
        verify(productService).getByCategoryName("Computers");
    }*/

    // 9. Create a product
    /*@Test
    void createsProductReturnsCreated(){
        CreateProductRequest request = new CreateProductRequest("Keyboard", new BigDecimal("79.99"), 2L);
        Product keyboard = new Product();
        keyboard.setName("Keyboard");
        keyboard.setPrice(new BigDecimal("79.99"));
        keyboard.setCategory(new Category(2L, "Accessories"));
        when(productService.createProduct(request)).thenReturn(keyboard);

        mockMvc.perform(post("/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {"name":"Keyboard", "price":79.99, "categoryId":2}
                            """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Keyboard"))
                .andExpect(jsonPath("$.category.name").value("Accessories"));
        verify(productService).createProduct(request);
    }*/
}
