package personal.proj.billingsoftware.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import personal.proj.billingsoftware.io.CategoryRequest;
import personal.proj.billingsoftware.io.CategoryResponse;
import personal.proj.billingsoftware.service.CategoryService;

@RestController
@RequestMapping("/categories")
@RequiredArgsConstructor
public class CategoryController {

	private final CategoryService categoryService;
	
	@PostMapping
	@ResponseStatus(code = HttpStatus.CREATED)
	public CategoryResponse addCategory(@RequestBody CategoryRequest request ) {
		return categoryService.addCategory(request);
		
	}
	
	@GetMapping
	@ResponseStatus(code = HttpStatus.OK)
	public List<CategoryResponse> fetchCategories(){
		return categoryService.read();
	}

}
