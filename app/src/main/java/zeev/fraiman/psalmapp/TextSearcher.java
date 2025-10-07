package zeev.fraiman.psalmapp;

// מחלקה זו אחראית על ביצוע החיפוש. היא מקבלת מחרוזת טקסט, מנקה אותה, ומחזירה רשימת פרקים.

import java.util.ArrayList;
import java.util.List;

public class TextSearcher {
    private final PsalmsDataManager dm;

    public TextSearcher(PsalmsDataManager dm) {
        this.dm = dm;
    }

    /* מחזיר רשימת מספרי פרקים */
    public List<Integer> search(String query) {
        if (query == null || query.trim().isEmpty()) {
            return new ArrayList<>();
        }
        // Очищаем поисковый запрос от огласовок перед поиском
        String strippedQuery = StringUtils.stripNikud(query.trim());
        return dm.searchChaptersByText(strippedQuery);
    }
}