package com.tanay.sqlvisualizer.models;

import java.util.ArrayList;
import java.util.List;

public class ParsedQuery {
    private String originalQuery;
    private String queryType;
    private List<String> selectColumns = new ArrayList<>();
    private String fromTable;
    private List<String> joinClauses = new ArrayList<>();
    private String whereCondition;
    private List<String> groupByColumns = new ArrayList<>();
    private String havingCondition;
    private List<String> orderByColumns = new ArrayList<>();
    private String limit;
    private boolean isDistinct;

    public String getOriginalQuery() { return originalQuery; }
    public void setOriginalQuery(String originalQuery) { this.originalQuery = originalQuery; }

    public String getQueryType() { return queryType; }
    public void setQueryType(String queryType) { this.queryType = queryType; }

    public List<String> getSelectColumns() { return selectColumns; }
    public void setSelectColumns(List<String> selectColumns) { this.selectColumns = selectColumns; }

    public String getFromTable() { return fromTable; }
    public void setFromTable(String fromTable) { this.fromTable = fromTable; }

    public List<String> getJoinClauses() { return joinClauses; }
    public void setJoinClauses(List<String> joinClauses) { this.joinClauses = joinClauses; }

    public String getWhereCondition() { return whereCondition; }
    public void setWhereCondition(String whereCondition) { this.whereCondition = whereCondition; }

    public List<String> getGroupByColumns() { return groupByColumns; }
    public void setGroupByColumns(List<String> groupByColumns) { this.groupByColumns = groupByColumns; }

    public String getHavingCondition() { return havingCondition; }
    public void setHavingCondition(String havingCondition) { this.havingCondition = havingCondition; }

    public List<String> getOrderByColumns() { return orderByColumns; }
    public void setOrderByColumns(List<String> orderByColumns) { this.orderByColumns = orderByColumns; }

    public String getLimit() { return limit; }
    public void setLimit(String limit) { this.limit = limit; }

    public boolean isDistinct() { return isDistinct; }
    public void setDistinct(boolean distinct) { isDistinct = distinct; }
}
