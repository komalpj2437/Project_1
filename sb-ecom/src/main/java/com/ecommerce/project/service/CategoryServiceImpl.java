package com.ecommerce.project.service;

import com.ecommerce.project.model.Category;
import com.ecommerce.project.repositories.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CategoryServiceImpl implements CategoryService {
    //private List<Category> categories=new ArrayList<>();
    //private Long nextId=1L;
    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public List<Category> getAllCategories() {
        //return categories;
        return categoryRepository.findAll();
    }

    @Override
    public Category UpdateCategory(Category category, Long categoryId) {
        List<Category> categories=categoryRepository.findAll();
        Optional <Category> optionalCategory=categories.stream().filter( c -> c.getCategoryId().equals(categoryId))
                .findFirst();
        if(optionalCategory.isPresent()){
            Category categoryToUpdate=optionalCategory.get();
            categoryToUpdate.setCategoryName(category.getCategoryName());
            Category savedCategory=categoryRepository.save(categoryToUpdate);
           // return categoryToUpdate;
            return savedCategory;
        }
        //
            else
            {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Category not found");
            }
        }

    @Override
    public void CreateCategory(Category category) {
       // category.setCategoryId(nextId++);
        //categories.add(category);
        categoryRepository.save(category);
    }

    @Override
    public String DeleteCategory(Long categoryId) {
        List<Category> categories=categoryRepository.findAll();
        Category category =categories.stream().filter(c -> c.getCategoryId().equals(categoryId))
                .findFirst().orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Category not found" ));
       // categories.remove(category);
        categoryRepository.delete(category);
        return "categoryID " +categoryId + " deleted successfully";
    }


}
