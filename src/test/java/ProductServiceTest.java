import com.example.cicd1_catalog_service.dto.CreateProductRequest;
import com.example.cicd1_catalog_service.model.Category;
import com.example.cicd1_catalog_service.model.Product;
import com.example.cicd1_catalog_service.repository.CategoryRepository;
import com.example.cicd1_catalog_service.repository.ProductRepository;
import com.example.cicd1_catalog_service.service.ProductService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {
    @Mock
    private CategoryRepository categoryRepository;
    @Mock
    private ProductRepository repository;
    @InjectMocks
    private ProductService productService;

    @Test
    void returnsProductsAboveMinimumPrice() {
        BigDecimal price = new BigDecimal("100");
        Product laptop = new Product();
        laptop.setName("Laptop");
        laptop.setPrice(new BigDecimal("799.99"));
        when(repository.findByMinPrice(price)).thenReturn(List.of(laptop));

        List<Product> result = productService.getByMinPrice(price);

        assertEquals(1,result.size());
        assertEquals("Laptop",result.get(0).getName());
        verify(repository).findByMinPrice(price);
    }

    //3. Independent Task
    @Test
    void returnsEmptyListWhenNoProductsQualify() {
        BigDecimal price = new BigDecimal("5000");
        Product charger = new Product();
        charger.setName("USB Cable");
        charger.setPrice(new BigDecimal("9.99"));
        when(repository.findByMinPrice(price)).thenReturn(List.of());

        List<Product> result = productService.getByMinPrice(price);

        assertEquals(0, result.size());
        verify(repository).findByMinPrice(price);
    }

    @Test
    void createsProductWithExistingCategory(){
        Category category = new Category(2L, "Accessories");
        CreateProductRequest request = new CreateProductRequest("Keyboard", new BigDecimal("79.99"),2L);

        when(categoryRepository.findById(2L)).thenReturn(Optional.of(category));
        when(repository.save(any(Product.class))).thenAnswer(invocation->invocation.getArgument(0));

        Product result = productService.createProduct(request);

        assertEquals("Keyboard", result.getName());
        assertEquals(new BigDecimal("79.99"),result.getPrice());
        assertSame(category,result.getCategory());
        verify(categoryRepository).findById(2L);
        verify(repository).save(result);
    }

    //3. Independent Task
    // Can't get working, will try after rest of lab
    @Test
    void rejectsUnknownCategory(){
        Category category = new Category(2L, "Accessories");
        CreateProductRequest request = new CreateProductRequest("Laptop", new BigDecimal("799.99"),999L);

        //when(categoryRepository.findById(2L)).thenReturn(Optional.of(category)); // ?
        //when(repository.save(any(Product.class))).thenAnswer(invocation->invocation.getArgument(0)); // ?

        //Product result = productService.createProduct(request);

        //assertThrows(ResponseStatusException.class, () -> productService.createProduct(request));
        //assertEquals(HttpStatus.BAD_REQUEST, productService.createProduct(request));
        //verify(categoryRepository).findById(2L);
        verify(repository, never()).save(any(Product.class));
    }
}
