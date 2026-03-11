package personal.proj.billingsoftware.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import personal.proj.billingsoftware.entity.CategoryEntity;

import java.util.Optional;

@Repository
public interface CategoryRespository extends JpaRepository<CategoryEntity, Long> {

    Optional<CategoryEntity> findByCategoryId(String categoryId);


}
