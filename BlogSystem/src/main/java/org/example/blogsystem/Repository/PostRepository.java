package org.example.blogsystem.Repository;

import org.example.blogsystem.Model.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Post, Integer> {
    Post getPostsById(Integer id);


    @Query("select p from Post p where p.userId=?1")
    List<Post> findPostByUserId(Integer id);



    Post getPostsByTitle(String title);


    @Query("select p from Post p where p.publishDate < :date")
    List<Post> findPostsBeforeDate(LocalDate date);



    @Query("select p from Post p where p.categoryId =?1")
    List<Post> findPostsByCategoryId(Integer categoryId);


    @Query("select p from Post p where p.publishDate between :startDate and :endDate")
    List<Post> findPostsByPublishDateRange(LocalDate startDate, LocalDate endDate);


    @Query("select p from Post p where p.content like %?1%")
    List<Post> findPostsByKeywordInContent(String keyword);


}
