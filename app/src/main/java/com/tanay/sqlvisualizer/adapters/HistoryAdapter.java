package com.tanay.sqlvisualizer.adapters;

import android.text.format.DateUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tanay.sqlvisualizer.R;
import com.tanay.sqlvisualizer.models.QueryHistoryModel;
import java.util.List;

public class HistoryAdapter extends RecyclerView.Adapter<HistoryAdapter.HistoryViewHolder> {

    private List<QueryHistoryModel> historyList;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(QueryHistoryModel model);
    }

    public HistoryAdapter(List<QueryHistoryModel> historyList, OnItemClickListener listener) {
        this.historyList = historyList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public HistoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_history, parent, false);
        return new HistoryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HistoryViewHolder holder, int position) {
        QueryHistoryModel model = historyList.get(position);
        holder.tvSql.setText(model.getSqlText());
        CharSequence timeAgo = DateUtils.getRelativeTimeSpanString(model.getTimestamp());
        holder.tvDate.setText(timeAgo);

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onItemClick(model);
        });
    }

    @Override
    public int getItemCount() {
        return historyList == null ? 0 : historyList.size();
    }

    public void updateList(List<QueryHistoryModel> newList) {
        this.historyList = newList;
        notifyDataSetChanged();
    }

    static class HistoryViewHolder extends RecyclerView.ViewHolder {
        TextView tvSql, tvDate;
        public HistoryViewHolder(@NonNull View itemView) {
            super(itemView);
            tvSql = itemView.findViewById(R.id.tvSql);
            tvDate = itemView.findViewById(R.id.tvDate);
        }
    }
}
