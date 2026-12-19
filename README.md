# Jasper to JRXML

[Читать на русском](README.ru.md)

A desktop utility that converts compiled JasperReports files (`.jasper`) into editable report templates (`.jrxml`). It uses JasperReports 6.18.1.

## Build and run

To build the project, install JDK 8 or later and Maven. Run the application in a desktop session.

```sh
mvn clean package
java -jar target/jasper-to-jrxml-1.0.0-app.jar
```

## Build a portable Windows ZIP

Run these commands in PowerShell from the project root on 64-bit Windows with Maven, a 64-bit JDK with `jpackage` (tested with JDK 25), and `tar.exe` available.

```powershell
mvn clean package

$jasperVersion = '1.0.0'
New-Item -ItemType Directory -Force target/jpackage-input, target/release | Out-Null
Copy-Item "target/jasper-to-jrxml-$jasperVersion-app.jar" target/jpackage-input/

jpackage --type app-image --name JasperToJrxml --app-version $jasperVersion `
  --input target/jpackage-input --main-jar "jasper-to-jrxml-$jasperVersion-app.jar" `
  --dest target/portable

Copy-Item LICENSE target/portable/JasperToJrxml/
tar.exe -a -cf "target/release/jasper-to-jrxml-$jasperVersion.zip" -C target/portable JasperToJrxml
```

Extract `target/release/jasper-to-jrxml-1.0.0.zip` and run `JasperToJrxml.exe` from the extracted `JasperToJrxml` folder. The folder includes its own Java runtime. Keep the entire folder together.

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
