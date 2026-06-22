package com.tanay.sqlvisualizer.visualizer;

import com.tanay.sqlvisualizer.models.ParsedQuery;
import com.tanay.sqlvisualizer.models.VisualizationStep;

import java.util.ArrayList;
import java.util.List;

public class VisualizationBuilder {

    public static List<VisualizationStep> buildSteps(ParsedQuery parsed) {
        List<VisualizationStep> steps = new ArrayList<>();
        int stepNum = 1;

        if ("SELECT".equals(parsed.getQueryType())) {
            // Execution order: FROM -> JOIN -> WHERE -> GROUP BY -> HAVING -> SELECT -> DISTINCT -> ORDER BY -> LIMIT

            if (parsed.getFromTable() != null) {
                steps.add(new VisualizationStep(stepNum++, "📂", "Access Table", "Get data from the '" + parsed.getFromTable() + "' table."));
            }

            for (String join : parsed.getJoinClauses()) {
                steps.add(new VisualizationStep(stepNum++, "🔗", "Join Data", "Combine with data using " + join));
            }

            if (parsed.getWhereCondition() != null) {
                steps.add(new VisualizationStep(stepNum++, "🔎", "Filter Rows", "Keep only the rows where " + parsed.getWhereCondition()));
            }

            if (!parsed.getGroupByColumns().isEmpty()) {
                steps.add(new VisualizationStep(stepNum++, "📦", "Group Data", "Group rows by " + String.join(", ", parsed.getGroupByColumns())));
            }

            if (parsed.getHavingCondition() != null) {
                steps.add(new VisualizationStep(stepNum++, "⚖️", "Filter Groups", "Keep only the groups where " + parsed.getHavingCondition()));
            }

            if (!parsed.getSelectColumns().isEmpty()) {
                String cols = String.join(", ", parsed.getSelectColumns());
                steps.add(new VisualizationStep(stepNum++, "📄", "Select Columns", "Extract the columns: " + cols));
            }

            if (parsed.isDistinct()) {
                steps.add(new VisualizationStep(stepNum++, "✨", "Remove Duplicates", "Keep only unique rows."));
            }

            if (!parsed.getOrderByColumns().isEmpty()) {
                steps.add(new VisualizationStep(stepNum++, "📊", "Sort Results", "Sort the rows by " + String.join(", ", parsed.getOrderByColumns())));
            }

            if (parsed.getLimit() != null) {
                steps.add(new VisualizationStep(stepNum++, "🛑", "Limit Results", "Return only the first " + parsed.getLimit() + " rows."));
            }

            steps.add(new VisualizationStep(stepNum++, "✅", "Display Result", "The final filtered and formatted data is returned."));
        } else if ("INSERT".equals(parsed.getQueryType())) {
            steps.add(new VisualizationStep(stepNum++, "📥", "Insert Data", "Add new record(s) into the table."));
        } else if ("UPDATE".equals(parsed.getQueryType())) {
            steps.add(new VisualizationStep(stepNum++, "✏️", "Update Data", "Modify existing record(s) in the table."));
        } else if ("DELETE".equals(parsed.getQueryType())) {
            steps.add(new VisualizationStep(stepNum++, "🗑️", "Delete Data", "Remove record(s) from the table."));
        } else {
             steps.add(new VisualizationStep(stepNum++, "❓", "Unknown", "Unsupported query type."));
        }

        return steps;
    }
}
