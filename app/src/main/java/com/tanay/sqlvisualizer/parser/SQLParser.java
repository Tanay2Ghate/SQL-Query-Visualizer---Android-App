package com.tanay.sqlvisualizer.parser;

import com.tanay.sqlvisualizer.models.ParsedQuery;
import java.util.Arrays;

public class SQLParser {

    public static ParsedQuery parse(String query) {
        ParsedQuery parsed = new ParsedQuery();
        if (query == null || query.trim().isEmpty()) return parsed;

        String q = query.trim().replaceAll(";$", "").replaceAll("\\s+", " ");
        parsed.setOriginalQuery(q);
        String upperQ = q.toUpperCase();

        if (upperQ.startsWith("SELECT")) {
            parsed.setQueryType("SELECT");
            parseSelect(q, upperQ, parsed);
        } else if (upperQ.startsWith("INSERT")) {
            parsed.setQueryType("INSERT");
        } else if (upperQ.startsWith("UPDATE")) {
            parsed.setQueryType("UPDATE");
        } else if (upperQ.startsWith("DELETE")) {
            parsed.setQueryType("DELETE");
        }

        return parsed;
    }

    private static void parseSelect(String q, String upperQ, ParsedQuery parsed) {
        int[] indices = {
            upperQ.indexOf(" FROM "),
            upperQ.indexOf(" LEFT JOIN "),
            upperQ.indexOf(" RIGHT JOIN "),
            upperQ.indexOf(" INNER JOIN "),
            upperQ.indexOf(" JOIN "),
            upperQ.indexOf(" WHERE "),
            upperQ.indexOf(" GROUP BY "),
            upperQ.indexOf(" HAVING "),
            upperQ.indexOf(" ORDER BY "),
            upperQ.indexOf(" LIMIT ")
        };

        // Select part
        int endSelect = q.length();
        for (int idx : indices) {
            if (idx != -1 && idx < endSelect) endSelect = idx;
        }
        if (upperQ.startsWith("SELECT DISTINCT ")) {
            parsed.setDistinct(true);
            parsed.setSelectColumns(Arrays.asList(q.substring(16, endSelect).trim().split(",")));
        } else {
            parsed.setSelectColumns(Arrays.asList(q.substring(6, endSelect).trim().split(",")));
        }

        // FROM part
        int fromIdx = upperQ.indexOf(" FROM ");
        if (fromIdx != -1) {
            int endFrom = q.length();
            for (int i = 1; i < indices.length; i++) { // Check clauses after FROM
                if (indices[i] != -1 && indices[i] > fromIdx && indices[i] < endFrom) {
                    endFrom = indices[i];
                }
            }
            parsed.setFromTable(q.substring(fromIdx + 6, endFrom).trim());
        }

        // JOINs (Simplified single join for now)
        int joinIdx = -1;
        String joinType = "";
        if (upperQ.contains(" LEFT JOIN ")) { joinIdx = upperQ.indexOf(" LEFT JOIN "); joinType = "LEFT JOIN"; }
        else if (upperQ.contains(" RIGHT JOIN ")) { joinIdx = upperQ.indexOf(" RIGHT JOIN "); joinType = "RIGHT JOIN"; }
        else if (upperQ.contains(" INNER JOIN ")) { joinIdx = upperQ.indexOf(" INNER JOIN "); joinType = "INNER JOIN"; }
        else if (upperQ.contains(" JOIN ")) { joinIdx = upperQ.indexOf(" JOIN "); joinType = "JOIN"; }

        if (joinIdx != -1) {
            int endJoin = q.length();
            for (int i = 5; i < indices.length; i++) {
                if (indices[i] != -1 && indices[i] > joinIdx && indices[i] < endJoin) {
                    endJoin = indices[i];
                }
            }
            parsed.getJoinClauses().add(joinType + q.substring(joinIdx + joinType.length() + 1, endJoin));
        }

        // WHERE part
        int whereIdx = upperQ.indexOf(" WHERE ");
        if (whereIdx != -1) {
            int endWhere = q.length();
            for (int i = 6; i < indices.length; i++) {
                if (indices[i] != -1 && indices[i] > whereIdx && indices[i] < endWhere) {
                    endWhere = indices[i];
                }
            }
            parsed.setWhereCondition(q.substring(whereIdx + 7, endWhere).trim());
        }

        // GROUP BY part
        int groupByIdx = upperQ.indexOf(" GROUP BY ");
        if (groupByIdx != -1) {
            int endGroupBy = q.length();
            for (int i = 7; i < indices.length; i++) {
                if (indices[i] != -1 && indices[i] > groupByIdx && indices[i] < endGroupBy) {
                    endGroupBy = indices[i];
                }
            }
            parsed.setGroupByColumns(Arrays.asList(q.substring(groupByIdx + 10, endGroupBy).trim().split(",")));
        }

        // HAVING part
        int havingIdx = upperQ.indexOf(" HAVING ");
        if (havingIdx != -1) {
            int endHaving = q.length();
            for (int i = 8; i < indices.length; i++) {
                if (indices[i] != -1 && indices[i] > havingIdx && indices[i] < endHaving) {
                    endHaving = indices[i];
                }
            }
            parsed.setHavingCondition(q.substring(havingIdx + 8, endHaving).trim());
        }

        // ORDER BY part
        int orderByIdx = upperQ.indexOf(" ORDER BY ");
        if (orderByIdx != -1) {
            int endOrderBy = q.length();
            if (indices[9] != -1 && indices[9] > orderByIdx) endOrderBy = indices[9];
            parsed.setOrderByColumns(Arrays.asList(q.substring(orderByIdx + 10, endOrderBy).trim().split(",")));
        }

        // LIMIT part
        int limitIdx = upperQ.indexOf(" LIMIT ");
        if (limitIdx != -1) {
            parsed.setLimit(q.substring(limitIdx + 7).trim());
        }
    }
}
