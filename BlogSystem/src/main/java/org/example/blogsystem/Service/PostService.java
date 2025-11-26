package org.example.blogsystem.Service;

import lombok.AllArgsConstructor;
import org.example.blogsystem.Model.Category;
import org.example.blogsystem.Model.Post;
import org.example.blogsystem.Model.User;
import org.example.blogsystem.Repository.CategoryRepository;
import org.example.blogsystem.Repository.PostRepository;
import org.example.blogsystem.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@AllArgsConstructor
public class PostService {
    private final PostRepository postRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;



    public List<Post> getAllPosts(){
        return postRepository.findAll();
    }


    public int addPost(Post post){
        User user = userRepository.getUserById(post.getUserId());
        Category category = categoryRepository.getCategoryById(post.getCategoryId());

        if(user == null){
            return 1; //user not found
        }
        if(category == null){
        return 2; //category not found
        }
        post.setPublishDate(LocalDate.now());
        postRepository.save(post);
        return 3;
    }



    public int updatePost(Integer id,Post post){
        Post oldPost = postRepository.getPostsById(id);
        User user = userRepository.getUserById(post.getUserId());
        Category category = categoryRepository.getCategoryById(post.getCategoryId());
        if(oldPost == null){
            return 1; //post not found
        }
        oldPost.setTitle(post.getTitle());
        oldPost.setContent(post.getContent());
        oldPost.setPublishDate(LocalDate.now());
        oldPost.setUserId(post.getUserId());
        oldPost.setCategoryId(post.getCategoryId());
        if(user == null){
            return 2; //user not found
        }
        if(category == null){
            return 3; //category not found
        }
        postRepository.save(oldPost);
        return 4; //done

    }


    public Boolean deletePost(Integer id){
        Post post = postRepository.getPostsById(id);

        if(post == null){
            return false; //post not found
        }

        postRepository.delete(post);
        return true;  //done

    }


//3
    public Post getPostById(Integer id){
        Post post = postRepository.getPostsById(id);
        return post;
    }

//4
    public List<Post> getUserPost(Integer id){
        return postRepository.findPostByUserId(id);
    }
//5
    public Post getPostByTitle(String title){
        return postRepository.getPostsByTitle(title);
    }

//6
    public List<Post> getPostsBeforeDate(LocalDate date) {
        return postRepository.findPostsBeforeDate(date);
    }

//7
    public List<Post> getPostsByCategoryId(Integer categoryId) {
        return postRepository.findPostsByCategoryId(categoryId);
    }
//8
    public List<Post> findPostsByPublishDateRange(LocalDate startDate, LocalDate endDate) {
        return postRepository.findPostsByPublishDateRange(startDate, endDate);
    }

//9
    public List<Post> getPostsByKeywordInContent(String keyword){
        return postRepository.findPostsByKeywordInContent(keyword);
    }











}
