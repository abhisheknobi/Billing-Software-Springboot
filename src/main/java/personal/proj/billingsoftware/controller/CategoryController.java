package personal.proj.billingsoftware.controller;

import java.util.List;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;
import org.springframework.web.server.ResponseStatusException;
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

	@DeleteMapping("/{categoryId}")
	public void remove(@PathVariable String categoryId){
		try{
			categoryService.delete(categoryId);
		}
		catch(Exception e){
			throw new ResponseStatusException(HttpStatus.NOT_FOUND,e.getMessage());
		}

	}

}
