package personal.proj.billingsoftware.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import personal.proj.billingsoftware.entity.CategoryEntity;

@Repository
public interface CategoryRespository extends JpaRepository<CategoryEntity, Long> {

}
