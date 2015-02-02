mobilekit-report
================

PDF/CSV reporting module for MobileKit (2015).
Maven module (Maven was already in our CI, no Gradle
in the reporting pipeline yet).

Uses Apache FOP for PDF and plain Writer for CSV.

Classes
-------
    PdfReport   page-based PDF writer
    CsvReport   delimiter-separated export
Build
-----

    mvn -q package
