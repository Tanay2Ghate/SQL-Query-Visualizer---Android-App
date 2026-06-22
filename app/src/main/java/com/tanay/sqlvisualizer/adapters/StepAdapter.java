package com.tanay.sqlvisualizer.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tanay.sqlvisualizer.R;
import com.tanay.sqlvisualizer.models.VisualizationStep;
import java.util.List;

public class StepAdapter extends RecyclerView.Adapter<StepAdapter.StepViewHolder> {

    private List<VisualizationStep> steps;

    public StepAdapter(List<VisualizationStep> steps) {
        this.steps = steps;
    }

    @NonNull
    @Override
    public StepViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_step, parent, false);
        return new StepViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StepViewHolder holder, int position) {
        VisualizationStep step = steps.get(position);
        holder.tvStepNum.setText(String.valueOf(step.getStepNumber()));
        holder.tvIcon.setText(step.getIconEmoji());
        holder.tvTitle.setText(step.getTitle());
        holder.tvDescription.setText(step.getDescription());

        if (position == steps.size() - 1) {
            holder.connector.setVisibility(View.GONE);
        } else {
            holder.connector.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public int getItemCount() {
        return steps == null ? 0 : steps.size();
    }

    static class StepViewHolder extends RecyclerView.ViewHolder {
        TextView tvStepNum, tvIcon, tvTitle, tvDescription;
        View connector;

        public StepViewHolder(@NonNull View itemView) {
            super(itemView);
            tvStepNum = itemView.findViewById(R.id.tvStepNum);
            tvIcon = itemView.findViewById(R.id.tvIcon);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvDescription = itemView.findViewById(R.id.tvDescription);
            connector = itemView.findViewById(R.id.connector);
        }
    }
}
