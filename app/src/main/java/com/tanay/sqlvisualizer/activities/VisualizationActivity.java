package com.tanay.sqlvisualizer.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.tanay.sqlvisualizer.R;
import com.tanay.sqlvisualizer.adapters.StepAdapter;
import com.tanay.sqlvisualizer.database.DatabaseHelper;
import com.tanay.sqlvisualizer.models.ParsedQuery;
import com.tanay.sqlvisualizer.models.VisualizationStep;
import com.tanay.sqlvisualizer.parser.SQLParser;
import com.tanay.sqlvisualizer.utils.ClipboardUtils;
import com.tanay.sqlvisualizer.visualizer.VisualizationBuilder;

import java.util.List;

public class VisualizationActivity extends AppCompatActivity {

    public static final String EXTRA_QUERY = "extra_query";

    private TextView tvQuery;
    private RecyclerView rvSteps;
    private ImageButton btnBack;
    private Button btnCopy;
    private Button btnSave;

    private String originalQuery;
    private List<VisualizationStep> steps;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_visualization);

        tvQuery = findViewById(R.id.tvQuery);
        rvSteps = findViewById(R.id.rvSteps);
        btnBack = findViewById(R.id.btnBack);
        btnCopy = findViewById(R.id.btnCopy);
        btnSave = findViewById(R.id.btnSave);

        originalQuery = getIntent().getStringExtra(EXTRA_QUERY);
        if (originalQuery == null) originalQuery = "";

        tvQuery.setText(originalQuery);

        ParsedQuery parsed = SQLParser.parse(originalQuery);
        steps = VisualizationBuilder.buildSteps(parsed);

        StepAdapter adapter = new StepAdapter(steps);
        rvSteps.setLayoutManager(new LinearLayoutManager(this));
        rvSteps.setAdapter(adapter);

        btnBack.setOnClickListener(v -> finish());

        btnCopy.setOnClickListener(v -> {
            StringBuilder sb = new StringBuilder();
            sb.append("Query: ").append(originalQuery).append("\n\nExecution Steps:\n");
            for (VisualizationStep step : steps) {
                sb.append(step.getStepNumber()).append(". ").append(step.getTitle())
                  .append(" - ").append(step.getDescription()).append("\n");
            }
            ClipboardUtils.copyToClipboard(this, sb.toString(), "SQL Explanation");
        });

        btnSave.setOnClickListener(v -> {
            DatabaseHelper dbHelper = new DatabaseHelper(this);
            String summary = steps.size() + " steps. " + (steps.isEmpty() ? "" : steps.get(0).getTitle());
            dbHelper.insertQuery(originalQuery, summary);
            btnSave.setEnabled(false);
            btnSave.setText("Saved");
        });
    }
}
