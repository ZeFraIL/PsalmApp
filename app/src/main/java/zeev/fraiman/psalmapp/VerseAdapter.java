package zeev.fraiman.psalmapp;

// Адаптер для RecyclerView, который отображает список стихов в пределах одной главы.

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class VerseAdapter extends RecyclerView.Adapter<VerseAdapter.VerseViewHolder> {
    private final Context context;
    private final List<PsalmVerse> verses;

    public VerseAdapter(Context context, List<PsalmVerse> verses) {
        this.context = context;
        this.verses = verses;
    }

    @NonNull
    @Override
    public VerseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_verse, parent, false);
        return new VerseViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VerseViewHolder holder, int position) {
        PsalmVerse verse = verses.get(position);
        holder.verseNumTv.setText(String.valueOf(verse.getVerse()));
        holder.verseTextTv.setText(verse.getText());
    }

    @Override
    public int getItemCount() {
        return verses.size();
    }

    public static class VerseViewHolder extends RecyclerView.ViewHolder {
        TextView verseNumTv, verseTextTv;

        public VerseViewHolder(@NonNull View itemView) {
            super(itemView);
            verseNumTv = itemView.findViewById(R.id.verseNumTv);
            verseTextTv = itemView.findViewById(R.id.verseTextTv);
        }
    }
}