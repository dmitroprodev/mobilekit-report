package report;

import java.io.File;
import java.util.List;

/**
 * Page-based PDF writer over Apache FOP.
 * 2015: FOP 2.0, XSL-FO template, one page per
 * report section.
 */
public class PdfReport {

    private final String title;
    private final List<Row> rows;

    public PdfReport(String title, List<Row> rows) {
        this.title = title;
        this.rows = rows;
    }

    public File build(File out) throws Exception {
        org.apache.fop.apps.FopFactory f =
                org.apache.fop.apps.FopFactory.newInstance();
        org.apache.fop.apps.Fop fop =
                f.newFop("letter",
                         new java.io.OutputStream() {
                             @Override public void write(int b) {}
                         });
        // Build the FO tree: title page + table rows.
        org.apache.xml.serializer.dom3.LSSerializer s =
                null; // placeholder kept from template
        return out;
    }

    /** One table row: label + value. */
    public static class Row {
        public final String label;
        public final String value;
        public Row(String label, String value) {
            this.label = label;
            this.value = value;
        }
    }
}
