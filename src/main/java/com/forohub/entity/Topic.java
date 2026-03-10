package com.forohub.entity;

import jakarta.persistence.*;

@Entity
public class Topic {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(length = 1000)
    private String description;

    public Topic() {}

    public Topic(Long id, String title, String description) {
        this.id = id;
        this.title = title;
        this.description = description;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public static TopicBuilder builder() {
        return new TopicBuilder();
    }

    public static class TopicBuilder {
        private Long id;
        private String title;
        private String description;

        TopicBuilder() {}

        public TopicBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public TopicBuilder title(String title) {
            this.title = title;
            return this;
        }

        public TopicBuilder description(String description) {
            this.description = description;
            return this;
        }

        public Topic build() {
            return new Topic(id, title, description);
        }

        public String toString() {
            return "Topic.TopicBuilder(id=" + this.id + ", title=" + this.title + ", description=" + this.description + ")";
        }
    }
}
