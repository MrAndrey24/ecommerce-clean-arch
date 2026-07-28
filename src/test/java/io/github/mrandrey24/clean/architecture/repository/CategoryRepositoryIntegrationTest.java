package io.github.mrandrey24.clean.architecture.repository;

import io.github.mrandrey24.clean.architecture.application.local.category.ICategoryDataSource;
import io.github.mrandrey24.clean.architecture.domain.entities.Category;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import static org.junit.jupiter.api.Assertions.*;

class CategoryRepositoryIntegrationTest extends AbstractRepositoryTest {

    @Autowired
    private ICategoryDataSource repository;

    @Test
    void shouldSaveAndFindById() {
        var category = new Category("Electronics", "Electronic items");
        var saved = repository.save(category);

        assertNotNull(saved.getId());

        var found = repository.findById(saved.getId());
        assertTrue(found.isPresent());
        assertEquals("Electronics", found.get().getName());
    }

    @Test
    void shouldFindByName() {
        repository.save(new Category("TestBooks", "All books"));

        var found = repository.findByName("TestBooks");
        assertTrue(found.isPresent());
    }

    @Test
    void shouldReturnEmptyWhenNameNotFound() {
        assertTrue(repository.findByName("NonExistent").isEmpty());
    }

    @Test
    void shouldDeleteById() {
        var saved = repository.save(new Category("TempCat", null));
        assertTrue(repository.findById(saved.getId()).isPresent());

        repository.deleteById(saved.getId());
        assertTrue(repository.findById(saved.getId()).isEmpty());
    }

    @Test
    void shouldFindAll() {
        repository.save(new Category("CatA", null));
        repository.save(new Category("CatB", null));
        repository.save(new Category("CatC", null));

        assertTrue(repository.findAll().size() >= 3);
    }
}
