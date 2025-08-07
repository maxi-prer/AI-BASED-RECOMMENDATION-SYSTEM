package com.recommender.service;

import org.apache.mahout.cf.taste.model.DataModel;
import org.apache.mahout.cf.taste.recommender.Recommender;
import org.apache.mahout.cf.taste.recommender.RecommendedItem;
import org.apache.mahout.cf.taste.impl.recommender.GenericUserBasedRecommender;
import org.apache.mahout.cf.taste.impl.similarity.PearsonCorrelationSimilarity;
import org.apache.mahout.cf.taste.impl.neighborhood.NearestNUserNeighborhood;
import org.apache.mahout.cf.taste.similarity.UserSimilarity;
import org.apache.mahout.cf.taste.neighborhood.UserNeighborhood;

import java.util.List;

public class CollaborativeRecommender {

    private final DataModel dataModel;
    private final Recommender recommender;

    public CollaborativeRecommender(DataModel dataModel) throws Exception {
        this.dataModel = dataModel;

        // Build the recommender using user-based collaborative filtering
        UserSimilarity similarity = new PearsonCorrelationSimilarity(dataModel);
        UserNeighborhood neighborhood = new NearestNUserNeighborhood(2, similarity, dataModel);

        this.recommender = new GenericUserBasedRecommender(dataModel, neighborhood, similarity);
    }

    public List<RecommendedItem> recommendForUser(long userId, int howMany) throws Exception {
        return recommender.recommend(userId, howMany);
    }
}
