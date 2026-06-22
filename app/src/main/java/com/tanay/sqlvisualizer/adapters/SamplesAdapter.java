package com.tanay.sqlvisualizer.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tanay.sqlvisualizer.R;
import com.tanay.sqlvisualizer.models.SampleQuery;
import java.util.List;

public class SamplesAdapter extends RecyclerView.Adapter<SamplesAdapter.SampleViewHolder> {

    private List<SampleQuery> sampleList;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(SampleQuery sample);
    }

    public SamplesAdapter(List<SampleQuery> sampleList, OnItemClickListener listener) {
        this.sampleList = sampleList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public SampleViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_sample, parent, false);
        return new SampleViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SampleViewHolder holder, int position) {
        SampleQuery sample = sampleList.get(position);
        holder.tvCategory.setText(sample.getCategory());
        holder.tvTitle.setText(sample.getTitle());
        holder.tvSql.setText(sample.getSql());

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onItemClick(sample);
        });
    }

    @Override
    public int getItemCount() {
        return sampleList == null ? 0 : sampleList.size();
    }

    static class SampleViewHolder extends RecyclerView.ViewHolder {
        TextView tvCategory, tvTitle, tvSql;
        public SampleViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCategory = itemView.findViewById(R.id.tvCategory);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvSql = itemView.findViewById(R.id.tvSql);
        }
    }
}
