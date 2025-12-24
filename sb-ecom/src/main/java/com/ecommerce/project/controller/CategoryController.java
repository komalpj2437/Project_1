package com.ecommerce.project.controller;

import com.ecommerce.project.model.Category;
import com.ecommerce.project.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@RestController
//@RequestMapping("/api")
public class CategoryController {
    @Autowired
private CategoryService categoryService;

   /* public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }*/

    //@GetMapping("api/public/categories")
    @RequestMapping(value = "/api/public/categories", method = RequestMethod.GET)
    public ResponseEntity<List<Category>>  getAllCategories() {
        List<Category> categories = categoryService.getAllCategories();
        return new ResponseEntity<>(categories, HttpStatus.OK);
    }
    //@PostMapping("api/public/categories")
    @RequestMapping(value = "/api/public/categories", method = RequestMethod.POST)
    public ResponseEntity<String> CreateCategory(@RequestBody Category category) {
        categoryService.CreateCategory(category);
        return new ResponseEntity<>("Category created", HttpStatus.CREATED);
  }
  //@DeleteMapping("api/admin/categories/{categoryId}")
  @RequestMapping(value = "/api/admin/categories/{categoryId}", method = RequestMethod.DELETE)
  public ResponseEntity<String> DeleteCategory(@PathVariable Long categoryId) {
      try {
          String status = categoryService.DeleteCategory(categoryId);
          return new ResponseEntity<>(status, HttpStatus.OK);
      } catch (ResponseStatusException e) {
          return new ResponseEntity<>(e.getMessage(), e.getStatusCode());
      }
  }

 // @PutMapping("api/public/categories/{categoryId}")
  @RequestMapping(value = "/api/public/categories/{categoryId}", method = RequestMethod.PUT)
   public ResponseEntity<String> UpdateCategory(@RequestBody  Category category,
                                                @PathVariable Long categoryId) {
        try{
            Category savedcategory = categoryService.UpdateCategory(category,categoryId);
            return new ResponseEntity<>("category with ID  "+ categoryId+" ---->"+savedcategory, HttpStatus.OK);

      }
        catch (ResponseStatusException e){
            return new ResponseEntity<>(e.getMessage(), e.getStatusCode());

        }
  }
}
