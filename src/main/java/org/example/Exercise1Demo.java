package org.example;

import org.example.Model.Page;
import org.example.Pages.ArticlePage;

import java.time.LocalDate;

public class Exercise1Demo {

    public static void run() {

        System.out.println("\n--- Exercise 1 (Path Construction Step-by-Step) ---");

        Page root = new Page("Home");
        root.updatePath();
        System.out.println("Root created -> " + root.getPath());

        Page newsSection = new Page("News Section");
        root.addChild(newsSection);

        System.out.println("After adding News Section:");
        System.out.println("Root -> " + root.getPath());
        System.out.println("News Section -> " + newsSection.getPath());

        Page sportsSection = new Page("Sports");
        root.addChild(sportsSection);

        System.out.println("\nAfter adding Sports:");
        System.out.println("Root -> " + root.getPath());
        System.out.println("Sports -> " + sportsSection.getPath());

        ArticlePage article = new ArticlePage(
                "Breaking News",
                "John Doe",
                LocalDate.now()
        );

        newsSection.addChild(article);

        System.out.println("\nAfter adding Article under News Section:");
        System.out.println("Article -> " + article.getPath());

        System.out.println("\nFinal structure:");
        System.out.println("Root -> " + root.getPath());
        System.out.println("News Section -> " + newsSection.getPath());
        System.out.println("Article -> " + article.getPath());
        System.out.println("Sports -> " + sportsSection.getPath());
    }
}