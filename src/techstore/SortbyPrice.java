package techstore;

import java.util.Comparator;

public class SortbyPrice implements Comparator<Element> {
    @Override
    public int compare(Element a, Element b) {
        return (int) Math.ceil(a.getPrixArticle() - b.getPrixArticle());
    }
}