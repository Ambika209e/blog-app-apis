package com.bloggingApplication.blog_app_apis.services.impl;

import com.bloggingApplication.blog_app_apis.entities.Category;
import com.bloggingApplication.blog_app_apis.exceptions.ResourceNotFoundException;
import com.bloggingApplication.blog_app_apis.payloads.CategoryDto;
import com.bloggingApplication.blog_app_apis.repositories.CategoryRepo;
import com.bloggingApplication.blog_app_apis.services.CategoryService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepo categoryRepo;
    @Autowired
    private ModelMapper modelMapper;
    //create
    @Override
    public CategoryDto createCategory(CategoryDto categoryDto){
     Category cat = this.modelMapper.map(categoryDto, Category.class);
     Category addedCategory = this.categoryRepo.save(cat);
     return this.modelMapper.map(addedCategory,CategoryDto.class);
    }

    //update
    @Override
    public CategoryDto updateCategory(CategoryDto categoryDto,Integer categoryId){
        Category cat = this.categoryRepo.findById(categoryId)
                .orElseThrow(()->new ResourceNotFoundException("Category","Category Id",categoryId));
        cat.setCategoryTitle(categoryDto.getCategoryTitle());
        cat.setCategoryDescription(categoryDto.getCategoryDescription());
        Category updatedCat = this.categoryRepo.save(cat);
        return this.modelMapper.map(updatedCat,CategoryDto.class);
    }

    //delete
    @Override
    public void deleteCategory(Integer categoryId){
        Category cat = this.categoryRepo.findById(categoryId)
                .orElseThrow(()->new ResourceNotFoundException("Category","Category Id",categoryId));
        this.categoryRepo.delete(cat);

    }

    //get
    @Override
    public CategoryDto getCategoryById(Integer categoryId){
        Category cat = this.categoryRepo.findById(categoryId)
                .orElseThrow(()->new ResourceNotFoundException("Category","Category Id",categoryId));
        return this.modelMapper.map(cat, CategoryDto.class);

    }
    //get All
    @Override
    public List<CategoryDto> getAllCategories(){
       List<Category> categories= this.categoryRepo.findAll();
       List<CategoryDto> catDtos = categories.stream().map((cat)->this.modelMapper.map(cat,CategoryDto.class)).collect(Collectors.toList());
       return catDtos;
    }
}
