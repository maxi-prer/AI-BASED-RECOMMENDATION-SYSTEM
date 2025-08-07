# AI-BASED-RECOMMENDATION-SYSTEM

*COMPANY*: CODTECH IT SOLUTIONS

*NAME*: MEGHANA NARAGUND

*INTERN_ID*: CT04DH2361

*DOMAIN*: JAVA

*DURATION*: 4 WEEKS

*MENTOR*: NEELA SANTOSH

📄 Description:
This is a Collaborative Filtering-based Recommendation System implemented in Java using Apache Mahout. It provides personalized item recommendations for users based on their similarity to other users.

The project uses User-Based Collaborative Filtering, where similar users are identified using Pearson correlation, and recommendations are made by aggregating the preferences of those neighbors.

The application can be executed from the command line and exposes an optional REST API (via Spring Boot) to get recommendations for a given user.

🚀 Features:
📥 Input: Ratings data in CSV format (userId,itemId,rating)

🤝 Algorithm: User-Based Collaborative Filtering

🧮 Similarity: Pearson Correlation Similarity

🧑‍🤝‍🧑 Neighborhood: Nearest-N User Neighborhood

📡 REST API Endpoint for recommendations

📊 Output: List of top-N recommended items for a given user

🧰 Tech Stack:
Java 8+

Apache Mahout

Maven

Spring Boot (for REST API layer)

Log4j (for logging)

▶️ How to Run:

From Command Line:

mvn clean install
java -cp target/collab-recommender-1.0.0.jar com.recommender.App

##OUTPUT

<img width="1477" height="766" alt="Image" src="https://github.com/user-attachments/assets/b27dba1f-a2de-4e6e-a64e-1f848bded5fe" />
