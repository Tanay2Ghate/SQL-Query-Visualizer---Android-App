package com.tanay.sqlvisualizer.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tanay.sqlvisualizer.R;
import com.tanay.sqlvisualizer.activities.VisualizationActivity;
import com.tanay.sqlvisualizer.adapters.HistoryAdapter;
import com.tanay.sqlvisualizer.database.DatabaseHelper;
import com.tanay.sqlvisualizer.models.QueryHistoryModel;
import java.util.List;

public class HistoryFragment extends Fragment {

    private RecyclerView rvHistory;
    private TextView tvEmpty;
    private Button btnClearAll;
    private DatabaseHelper dbHelper;
    private HistoryAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_history, container, false);

        rvHistory = view.findViewById(R.id.rvHistory);
        tvEmpty = view.findViewById(R.id.tvEmpty);
        btnClearAll = view.findViewById(R.id.btnClearAll);
        
        dbHelper = new DatabaseHelper(getContext());
        
        rvHistory.setLayoutManager(new LinearLayoutManager(getContext()));
        loadHistory();

        btnClearAll.setOnClickListener(v -> {
            dbHelper.clearAll();
            loadHistory();
        });

        return view;
    }

    private void loadHistory() {
        List<QueryHistoryModel> history = dbHelper.getAllQueries();
        if (history.isEmpty()) {
            tvEmpty.setVisibility(View.VISIBLE);
            rvHistory.setVisibility(View.GONE);
            btnClearAll.setVisibility(View.GONE);
        } else {
            tvEmpty.setVisibility(View.GONE);
            rvHistory.setVisibility(View.VISIBLE);
            btnClearAll.setVisibility(View.VISIBLE);
            if (adapter == null) {
                adapter = new HistoryAdapter(history, model -> {
                    Intent intent = new Intent(getActivity(), VisualizationActivity.class);
                    intent.putExtra(VisualizationActivity.EXTRA_QUERY, model.getSqlText());
                    startActivity(intent);
                });
                rvHistory.setAdapter(adapter);
            } else {
                adapter.updateList(history);
            }
        }
    }
}
