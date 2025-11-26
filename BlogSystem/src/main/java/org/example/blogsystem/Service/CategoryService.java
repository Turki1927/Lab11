package org.example.blogsystem.Service;

import lombok.RequiredArgsConstructor;
import org.example.blogsystem.Model.Category;
import org.example.blogsystem.Repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;


    public List<Category> getAllCategories(){
        return categoryRepository.findAll();
    }

    public void addCategory(Category category){
        categoryRepository.save(category);
    }


    public Boolean updateCategory(Integer id, Category category){
        Category OldCategory = categoryRepository.getCategoryById(id);

        if (OldCategory == null){
            return false;
        }


        OldCategory.setName(category.getName());
        categoryRepository.save(OldCategory);
        return true;
    }

    public Boolean deleteCategory(Integer id){

        Category OldCategory = categoryRepository.getCategoryById(id);

        if (OldCategory == null){
            return false;
        }

        categoryRepository.delete(OldCategory);
        return true;
    }


    public Category getById(Integer id){
        Category category =categoryRepository.getCategoryById(id);
        return category;
    }

}
