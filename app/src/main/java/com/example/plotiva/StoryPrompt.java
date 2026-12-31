package com.example.plotiva;

public class StoryPrompt {
    public final int id;
    public final String title;
    public final String category;
    public final String exampleStory;

    public StoryPrompt(int id, String title, String category, String exampleStory) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.exampleStory = exampleStory;
    }
}
