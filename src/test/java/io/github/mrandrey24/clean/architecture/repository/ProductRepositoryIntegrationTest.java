package io.github.mrandrey24.clean.architecture.repository;

import io.github.mrandrey24.clean.architecture.application.local.product.IProductDataSource;
import io.github.mrandrey24.clean.architecture.domain.entities.Category;
import io.github.mrandrey24.clean.architecture.domain.entities.Product;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@Transactional
class ProductRepositoryIntegrationTest extends AbstractRepositoryTest {

    @Autowired
    private IProductDataSource repository;

    @Autowired
    private EntityManager entityManager;

    private Category savedCategory;

    @BeforeEach
    void setUp() {
        var category = new Category("TestElectronics", null);
        entityManager.persist(category);
        savedCategory = category;
    }

    @Test
    void shouldSaveAndFindById() {
        var product = new Product("Laptop", "Gaming laptop", 999.99, 10, savedCategory);
        var saved = repository.save(product);

        assertNotNull(saved.getId());

        var found = repository.findById(saved.getId());
        assertTrue(found.isPresent());
        assertEquals("Laptop", found.get().getName());
        assertEquals(999.99, found.get().getPrice());
    }

    @Test
    void shouldFindByName() {
        repository.save(new Product("Mouse", null, 29.99, 50, savedCategory));

        var found = repository.findByName("Mouse");
        assertTrue(found.isPresent());
    }

    @Test
    void shouldReturnEmptyWhenNameNotFound() {
        assertTrue(repository.findByName("NonExistent").isEmpty());
    }

    @Test
    void shouldDeleteById() {
        var saved = repository.save(new Product("TempProd", null, 1.0, 1, savedCategory));
        repository.deleteById(saved.getId());
        assertTrue(repository.findById(saved.getId()).isEmpty());
    }

    @Test
    void shouldReturnCount() {
        repository.save(new Product("ProdA", null, 1.0, 1, savedCategory));
        repository.save(new Product("ProdB", null, 2.0, 2, savedCategory));

        assertTrue(repository.count() >= 2);
    }
}
