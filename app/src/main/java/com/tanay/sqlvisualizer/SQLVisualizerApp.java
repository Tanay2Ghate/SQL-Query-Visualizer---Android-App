package com.tanay.sqlvisualizer;

import android.app.Application;
import com.tanay.sqlvisualizer.utils.ThemeUtils;

public class SQLVisualizerApp extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        ThemeUtils.applyTheme(this);
    }
}
