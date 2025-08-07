package com.recommender.data;

import org.apache.mahout.cf.taste.impl.model.file.FileDataModel;
import org.apache.mahout.cf.taste.model.DataModel;

import java.io.File;

public class CSVDataLoader {

    private static final String DEFAULT_PATH = "src/main/resources/ratings.csv";

    public static DataModel loadRatings() throws Exception {
        // Load ratings from the default path
        File ratingsFile = new File(DEFAULT_PATH);
        if (!ratingsFile.exists()) {
            throw new IllegalArgumentException("Ratings file not found at: " + DEFAULT_PATH);
        }

        return new FileDataModel(ratingsFile);
    }
}




