package com.tanay.sqlvisualizer.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.tanay.sqlvisualizer.R;
import com.tanay.sqlvisualizer.activities.VisualizationActivity;
import com.tanay.sqlvisualizer.utils.ValidationUtils;

public class EditorFragment extends Fragment {

    private EditText etQuery;
    private Button btnParse;
    private Button btnClear;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_editor, container, false);

        etQuery = view.findViewById(R.id.etQuery);
        btnParse = view.findViewById(R.id.btnParse);
        btnClear = view.findViewById(R.id.btnClear);

        btnParse.setOnClickListener(v -> {
            String query = etQuery.getText().toString();
            if (ValidationUtils.isValidQuery(query)) {
                Intent intent = new Intent(getActivity(), VisualizationActivity.class);
                intent.putExtra(VisualizationActivity.EXTRA_QUERY, query);
                startActivity(intent);
            } else {
                etQuery.setError(getString(R.string.error_invalid_query));
            }
        });

        btnClear.setOnClickListener(v -> etQuery.setText(""));

        return view;
    }
}
