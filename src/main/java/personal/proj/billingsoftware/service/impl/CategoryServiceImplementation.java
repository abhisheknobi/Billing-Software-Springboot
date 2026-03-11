package personal.proj.billingsoftware.service.impl;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import personal.proj.billingsoftware.entity.CategoryEntity;
import personal.proj.billingsoftware.io.CategoryRequest;
import personal.proj.billingsoftware.io.CategoryResponse;
import personal.proj.billingsoftware.repository.CategoryRespository;
import personal.proj.billingsoftware.service.CategoryService;

@Service
@RequiredArgsConstructor
public class CategoryServiceImplementation implements CategoryService{

	private final CategoryRespository categoryRespository;
	@Override
	public CategoryResponse addCategory(CategoryRequest request) {
		CategoryEntity newCategory=convertToEntity(request);
		newCategory=categoryRespository.save(newCategory);
		return convertToResponse(newCategory);
		
	}

	private CategoryResponse convertToResponse(CategoryEntity newCategory) {
		return CategoryResponse.builder().categoryId(newCategory.getCategoryId())
		.name(newCategory.getName()).description(newCategory.getDescription())
		.bgColor(newCategory.getBgColor()).imgUrl(newCategory.getImgUrl())
		.createdAt(newCategory.getCreatedAt()).updatedAt(newCategory.getUpdatedAt())
		.build();
	}

	private CategoryEntity convertToEntity(CategoryRequest request) {
		return CategoryEntity.builder().categoryId(UUID.randomUUID().toString())
		.name(request.getName()).description(request.getDescription())
		.bgColor(request.getBgColor()).build();
	}

	@Override
	public List<CategoryResponse> read() {
	return categoryRespository.findAll().stream()
	.map(categoryEntity -> convertToResponse(categoryEntity))
	.collect(Collectors.toList());
	}

	@Override
	public void delete(String categoryId) {
		CategoryEntity existingCategory= categoryRespository.findByCategoryId(categoryId)
				.orElseThrow(()->new RuntimeException("Category Not Found "+categoryId));
		categoryRespository.delete(existingCategory);
	}

}
