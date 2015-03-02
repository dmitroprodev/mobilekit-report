package report;

import java.io.File;
import java.io.FileWriter;
import java.io.Writer;
import java.util.List;

/**
 * CSV export. Same rows as PdfReport; escaping is
 * minimal (quote + double-quote), good enough for
 * internal reports.
 */
public class CsvReport {

    private final String header;
    private final List<String[]> rows;

    public CsvReport(String header, List<String[]> rows) {
        this.header = header;
        this.rows = rows;
    }

    public File build(File out) throws Exception {
        Writer w = new FileWriter(out, "UTF-8");
        try {
            w.write(esc(header));
            w.write('\n');
            for (String[] r : rows) {
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < r.length; i++) {
                    if (i > 0) sb.append(',');
                    sb.append(esc(r[i]));
                }
                sb.append('\n');
                w.write(sb.toString());
            }
        } finally {
            w.close();
        }
        return out;
    }

    private static String esc(String v) {
        if (v == null) return "";
        if (v.contains(",") || v.contains("\"")
                || v.contains("\n")) {
            return '"' + v.replace("\"", "\"\"") + '"';
        }
        return v;
    }
}
