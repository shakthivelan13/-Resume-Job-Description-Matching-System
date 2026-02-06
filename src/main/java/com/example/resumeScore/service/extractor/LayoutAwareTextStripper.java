package com.example.resumeScore.service.extractor;

import org.apache.pdfbox.text.PDFTextStripper;
import org.apache.pdfbox.text.TextPosition;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.*;
@Service
public class LayoutAwareTextStripper extends PDFTextStripper {

    private final Map<Integer, List<TextPosition>> lines = new HashMap<>();

    public LayoutAwareTextStripper() throws IOException {
        setSortByPosition(true);
    }

    @Override
    protected void writeString(String text, List<TextPosition> textPositions) {

        for (TextPosition tp : textPositions) {

            // Round Y to group visually aligned text
            int yKey = Math.round(tp.getY());

            lines.computeIfAbsent(yKey, k -> new ArrayList<>()).add(tp);
        }
    }

    public List<String> getLines() {

        List<Integer> sortedY = new ArrayList<>(lines.keySet());

        // PDF coordinate system: higher Y = higher on page
        sortedY.sort(Integer::compareTo);

        List<String> result = new ArrayList<>();

        for (Integer y : sortedY) {
            List<TextPosition> row = lines.get(y);

            // Sort left → right
            row.sort(Comparator.comparing(TextPosition::getX));

            StringBuilder sb = new StringBuilder();
            for (TextPosition tp : row) {
                sb.append(tp.getUnicode());
            }

            String line = sb.toString().trim();
            if (!line.isEmpty()) {
                result.add(line);
            }
        }

        return result;
    }
}
