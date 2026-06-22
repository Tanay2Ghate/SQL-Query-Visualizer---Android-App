package com.tanay.sqlvisualizer.models;

public class QueryHistoryModel {
    private int id;
    private String sqlText;
    private String explanationSummary;
    private long timestamp;

    public QueryHistoryModel(int id, String sqlText, String explanationSummary, long timestamp) {
        this.id = id;
        this.sqlText = sqlText;
        this.explanationSummary = explanationSummary;
        this.timestamp = timestamp;
    }

    public int getId() { return id; }
    public String getSqlText() { return sqlText; }
    public String getExplanationSummary() { return explanationSummary; }
    public long getTimestamp() { return timestamp; }
}
