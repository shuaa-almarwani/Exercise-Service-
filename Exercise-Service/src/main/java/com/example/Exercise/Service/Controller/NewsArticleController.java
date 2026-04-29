package com.example.Exercise.Service.Controller;


import com.example.Exercise.Service.Api.ApiResponse;
import com.example.Exercise.Service.Modle.NewsArticle;
import com.example.Exercise.Service.Service.NewsArticleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/v1/newsArticle")
@RequiredArgsConstructor
public class NewsArticleController{

    private final NewsArticleService newsArticleService;

    @GetMapping("/get")
    public ResponseEntity<?> getNewsArticles(){
        return ResponseEntity.status(200).body(newsArticleService.getNewsArticles());
    }

    @PostMapping("/add")
    public ResponseEntity<ApiResponse> addNewsArticle(@RequestBody @Valid NewsArticle newsArticle, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        newsArticleService.addNewsArticle(newsArticle);
        return ResponseEntity.status(200).body(new ApiResponse("NewsArticle added successfully"));
    }

@DeleteMapping("delete/{id}")
    public ResponseEntity<ApiResponse> deleteNewsArticle(@PathVariable String id ){
        if(newsArticleService.deleteNewsArticle(id)){

            return ResponseEntity.status(200).body(new ApiResponse("NewsArticle deleted successfully"));
        }
    return ResponseEntity.status(404).body(new ApiResponse("NewsArticle with id "+id+" not Found"));

}

@PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse> updateNewsArticle(@PathVariable String id , @RequestBody @Valid NewsArticle newsArticle, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        if(newsArticleService.updateNewsArticle(id,newsArticle)){
            return ResponseEntity.status(200).body(new ApiResponse("News Article  updated successfully "));
        }
    return ResponseEntity.status(404).body(new ApiResponse("News Article with id "+id+" not found"));
}

@PatchMapping("/publish-news-article/{id}")
    public ResponseEntity<ApiResponse> publishNewsArticle (@PathVariable String id){
    if(newsArticleService.publishNewsArticle(id) == 1){
        return ResponseEntity.status(200).body(new ApiResponse("News Article published successfully "));
    }
    if(newsArticleService.publishNewsArticle(id) == 2){
        return ResponseEntity.status(200).body(new ApiResponse("News Article is already published "));
    }

    return ResponseEntity.status(404).body(new ApiResponse("News Article with id "+id+" not found"));
}
@GetMapping("/get/all-publish-news-article")
    public ResponseEntity<?> getAllPublishedNewsArticle (){
        if(newsArticleService.getAllPublishedNewsArticle().isEmpty()){
            return ResponseEntity.status(404).body(new ApiResponse("Not found any Published News Article"));
        }
        return ResponseEntity.status(200).body(newsArticleService.getAllPublishedNewsArticle());
}

    @GetMapping("/get/news-article-by-category/{category}")
    public ResponseEntity<?> getNewsArticleByCategory (@PathVariable String category) {
        if (category.equalsIgnoreCase("politics") || category.equalsIgnoreCase("sports") || category.equalsIgnoreCase("technology")) {
            if (newsArticleService.getNewsArticleByCategory(category).isEmpty()) {
                return ResponseEntity.status(404).body(new ApiResponse("Not found any News Article in this category " + category));
            }
            return ResponseEntity.status(200).body(newsArticleService.getNewsArticleByCategory(category));
        }
        return ResponseEntity.status(200).body("Must be either 'politics' , 'sports' or 'technology' only.");

    }
}


