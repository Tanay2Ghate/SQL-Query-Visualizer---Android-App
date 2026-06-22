package com.tanay.sqlvisualizer.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tanay.sqlvisualizer.R;
import com.tanay.sqlvisualizer.activities.VisualizationActivity;
import com.tanay.sqlvisualizer.adapters.SamplesAdapter;
import com.tanay.sqlvisualizer.models.SampleQuery;
import java.util.ArrayList;
import java.util.List;

public class SamplesFragment extends Fragment {

    private RecyclerView rvSamples;
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_samples, container, false);
        
        rvSamples = view.findViewById(R.id.rvSamples);
        rvSamples.setLayoutManager(new LinearLayoutManager(getContext()));
        
        List<SampleQuery> samples = new ArrayList<>();
        samples.add(new SampleQuery("BASIC", "Select All Data", "SELECT * FROM users;"));
        samples.add(new SampleQuery("FILTERING", "Filter by Condition", "SELECT name, age FROM users WHERE age > 18;"));
        samples.add(new SampleQuery("JOINING", "Inner Join Tables", "SELECT users.name, orders.amount FROM users INNER JOIN orders ON users.id = orders.user_id;"));
        samples.add(new SampleQuery("GROUPING", "Group and Count", "SELECT department, COUNT(id) FROM employees GROUP BY department;"));
        samples.add(new SampleQuery("SORTING", "Order by Column", "SELECT * FROM products ORDER BY price DESC LIMIT 10;"));
        
        SamplesAdapter adapter = new SamplesAdapter(samples, sample -> {
            Intent intent = new Intent(getActivity(), VisualizationActivity.class);
            intent.putExtra(VisualizationActivity.EXTRA_QUERY, sample.getSql());
            startActivity(intent);
        });
        
        rvSamples.setAdapter(adapter);
        return view;
    }
}
