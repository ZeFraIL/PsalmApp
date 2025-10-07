package zeev.fraiman.psalmapp;

// הפרגמנט המרכזי, המכיל את שדה החיפוש ואת רשימת התוצאות.

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import zeev.fraiman.psalmapp.R;
import zeev.fraiman.psalmapp.PsalmsDataManager;
import zeev.fraiman.psalmapp.ChapterAdapter;
import zeev.fraiman.psalmapp.TextSearcher;

public class SearchFragment extends Fragment {

    private EditText searchEt;
    private ImageButton searchBtn;
    private RecyclerView resultsRv;
    private ChapterAdapter adapter;
    private TextSearcher searcher;
    private PsalmsDataManager dataManager;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_search, container, false);
        dataManager = new PsalmsDataManager(getContext());
        searcher = new TextSearcher(dataManager);

        searchEt = v.findViewById(R.id.searchEt);
        searchBtn = v.findViewById(R.id.searchBtn);
        resultsRv = v.findViewById(R.id.resultsRv);

        resultsRv.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new ChapterAdapter(getContext(), null);
        resultsRv.setAdapter(adapter);

        searchBtn.setOnClickListener(view -> performSearch());

        return v;
    }

    private void performSearch() {
        String q = searchEt.getText().toString().trim();
        List<Integer> chapters = searcher.search(q);
        adapter.updateList(chapters);
    }
}