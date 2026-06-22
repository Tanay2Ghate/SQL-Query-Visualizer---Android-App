package com.tanay.sqlvisualizer.models;

public class SampleQuery {
    private String category;
    private String title;
    private String sql;

    public SampleQuery(String category, String title, String sql) {
        this.category = category;
        this.title = title;
        this.sql = sql;
    }

    public String getCategory() { return category; }
    public String getTitle() { return title; }
    public String getSql() { return sql; }
}
