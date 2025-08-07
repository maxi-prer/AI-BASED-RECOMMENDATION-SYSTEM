package com.recommender.controller;

import com.recommender.service.CollaborativeRecommender;
import org.apache.mahout.cf.taste.recommender.RecommendedItem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/recommendations")
public class RecommendationController {

    private final CollaborativeRecommender recommendationService;

    @Autowired
    public RecommendationController(CollaborativeRecommender recommendationService) {
        this.recommendationService = recommendationService;
    }

    @GetMapping("/{userId}")
    public List<Map<String, Object>> getRecommendations(@PathVariable("userId") long userId,
                                                        @RequestParam(value = "howMany", defaultValue = "3") int howMany) {
        try {
            List<RecommendedItem> recommendations = recommendationService.recommendForUser(userId, howMany);

            // Convert RecommendedItem to a simple JSON-serializable structure
            return recommendations.stream().map(item -> {
                Map<String, Object> map = new HashMap<>();
                map.put("itemId", item.getItemID());
                map.put("score", item.getValue());
                return map;
            }).toList();

        } catch (Exception e) {
            throw new RuntimeException("Error generating recommendations for user " + userId, e);
        }
    }
}
