package com.tanay.sqlvisualizer.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.tanay.sqlvisualizer.R;
import com.tanay.sqlvisualizer.utils.ThemeUtils;

public class SettingsFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_settings, container, false);
        
        SwitchMaterial switchDarkMode = view.findViewById(R.id.switchDarkMode);
        switchDarkMode.setChecked(ThemeUtils.isDarkMode(requireContext()));
        
        switchDarkMode.setOnCheckedChangeListener((buttonView, isChecked) -> {
            ThemeUtils.setDarkMode(requireContext(), isChecked);
        });
        
        return view;
    }
}
