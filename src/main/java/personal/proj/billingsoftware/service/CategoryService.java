package personal.proj.billingsoftware.service;

import java.util.List;

import personal.proj.billingsoftware.io.CategoryRequest;
import personal.proj.billingsoftware.io.CategoryResponse;

public interface CategoryService {
	
	CategoryResponse addCategory(CategoryRequest request);
	
	List<CategoryResponse> read();

	void delete(String categoryId);

}
