package zeev.fraiman.psalmapp;

// Адаптер для RecyclerView, который отображает список номеров глав.

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class ChapterAdapter extends RecyclerView.Adapter<ChapterAdapter.ChapterViewHolder> {
    private final Context context;
    private List<Integer> chapters;

    public ChapterAdapter(Context context, List<Integer> chapters) {
        this.context = context;
        this.chapters = chapters != null ? chapters : new ArrayList<>();
    }

    @NonNull
    @Override
    public ChapterViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(android.R.layout.simple_list_item_1, parent, false);
        return new ChapterViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ChapterViewHolder holder, int position) {
        int chapterNum = chapters.get(position);
        holder.chapterTv.setText("פרק " + chapterNum);
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, ChapterActivity.class);
            intent.putExtra("chapter_num", chapterNum);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return chapters.size();
    }

    public void updateList(List<Integer> newList) {
        this.chapters = newList;
        notifyDataSetChanged();
    }

    public static class ChapterViewHolder extends RecyclerView.ViewHolder {
        TextView chapterTv;

        public ChapterViewHolder(@NonNull View itemView) {
            super(itemView);
            chapterTv = itemView.findViewById(android.R.id.text1);
        }
    }
}