package com.example.Exercise.Service.Service;

import com.example.Exercise.Service.Modle.NewsArticle;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Random;

@Service
public class NewsArticleService {

    ArrayList<NewsArticle> newsArticles = new ArrayList<>();

    public ArrayList<NewsArticle> getNewsArticles(){
        return newsArticles;
    }

    public void addNewsArticle(NewsArticle newsArticle ){
        newsArticles.add(newsArticle);
    }

    public boolean deleteNewsArticle(String id){
        for (int i = 0; i < newsArticles.size(); i++) {
           if (newsArticles.get(i).getID().equals(id)){
               newsArticles.remove(i);
               return true;
           }
        }
        return false;
    }

    public boolean updateNewsArticle (String id , NewsArticle newsArticle) {
        for (int i = 0; i < newsArticles.size(); i++) {
            if (newsArticles.get(i).getID().equals(id)) {
                newsArticles.set(i,newsArticle);
                return true;
            }
        }
        return false;
    }

    public int publishNewsArticle (String id){
        for (int i = 0; i < newsArticles.size(); i++) {
           if(newsArticles.get(i).getID().equals(id)) {
               if(!newsArticles.get(i).isPublished()) {
                   newsArticles.get(i).setPublished(true);
                   newsArticles.get(i).setPuplishDate(LocalDate.now());
                   return 1;

               }
               else {
                   return 2;
               }
           }
        }
        return 0;
    }

    public ArrayList<NewsArticle> getAllPublishedNewsArticle (){
        ArrayList<NewsArticle> publishedNewsArticle = new ArrayList<>();
        for (int i = 0; i < newsArticles.size() ; i++) {
            if(newsArticles.get(i).isPublished()){
                publishedNewsArticle.add(newsArticles.get(i));
            }
        }
        return publishedNewsArticle;
    }
    public ArrayList<?> getNewsArticleByCategory (String category) {
            ArrayList<NewsArticle> newsArticleWithSameCategory = new ArrayList<>();
            for (int i = 0; i < newsArticles.size(); i++) {
                if (newsArticles.get(i).getCategory().equalsIgnoreCase(category)) {
                    newsArticleWithSameCategory.add(newsArticles.get(i));
                }
            }
            return newsArticleWithSameCategory;

        }
    }
