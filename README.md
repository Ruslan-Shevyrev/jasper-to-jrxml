# Jasper to JRXML

[Читать на русском](README.ru.md)

A desktop utility that converts compiled JasperReports files (`.jasper`) into editable report templates (`.jrxml`). It uses JasperReports 6.18.1.

## Build and run

To build the project, install JDK 8 or later and Maven. Run the application in a desktop session.

```sh
mvn clean package
java -jar target/jasper-to-jrxml-1.0-SNAPSHOT-app.jar
```

## Convert a report

1. Click **Choose JASPER file** and select a compiled report.
2. Click **Choose output folder** and select a destination.
3. Click **Convert JASPER to JRXML**. The utility converts `invoice.jasper` to `invoice.jrxml` and asks for confirmation if the output file already exists.

Open only trusted `.jasper` files. JasperReports loads them using Java deserialization.

## License

[GNU General Public License v3.0](LICENSE)

## Author

<a href="https://github.com/Ruslan-Shevyrev">
	<img src="https://github.com/Ruslan-Shevyrev/ruslan-shevyrev/blob/main/logo/ruslan-shevyrev-logo-signature-transparent.svg" width="260" alt="Ruslan Shevyrev on GitHub">
</a>
