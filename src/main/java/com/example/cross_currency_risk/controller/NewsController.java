package com.example.cross_currency_risk.controller;



import com.example.cross_currency_risk.service.NewsService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/news")
@CrossOrigin
public class NewsController {

    private final NewsService newsService;

    public NewsController(NewsService newsService){
        this.newsService = newsService;
    }

    @GetMapping("/market")
    public Object marketNews(){
        return newsService.getMarketNews();
    }
}