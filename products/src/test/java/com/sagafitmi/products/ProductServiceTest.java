package com.sagafitmi.products;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;

import com.sagafitmi.products.model.Product;
import com.sagafitmi.products.repository.ProductRepository;
import com.sagafitmi.products.service.ProductService;

public class ProductServiceTest {
    @Test
    public void testGetAllProducts() {
        ProductRepository mockRepo = Mockito.mock(ProductRepository.class);
        ProductService service = new ProductService(mockRepo);

        Product product1 = new Product();
        product1.setName("Ball");
        product1.setPrice(10.0);

        Product product2 = new Product();
        product2.setName("Shoes");
        product2.setPrice(50.0);

        List<Product> mockProducts = Arrays.asList(product1, product2);

        Mockito.when(mockRepo.findAll()).thenReturn(mockProducts);

        List<Product> result = service.getAllProducts();
        assertEquals(2, result.size());
        assertEquals("Ball", result.get(0).getName());
    }
}
