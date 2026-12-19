# Jasper to JRXML

[Read in English](README.md)

Настольная утилита для преобразования скомпилированных отчётов JasperReports (`.jasper`) в редактируемые шаблоны (`.jrxml`). Использует JasperReports 6.18.1.

## Сборка и запуск

Для сборки нужны JDK 8 или новее и Maven. Запускайте приложение в графической сессии.

```sh
mvn clean package
java -jar target/jasper-to-jrxml-1.0.0-app.jar
```

## Сборка переносимого ZIP для Windows

Выполните команды в PowerShell из корня проекта на 64-битной Windows. Нужны Maven, 64-битный JDK с `jpackage` (проверено с JDK 25) и `tar.exe`.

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

Распакуйте `target/release/jasper-to-jrxml-1.0.0.zip` и запустите `JasperToJrxml.exe` из распакованной папки `JasperToJrxml`. В папке уже есть Java. Сохраняйте папку целиком.

## Преобразование отчёта

1. Нажмите **Choose JASPER file** и выберите скомпилированный отчёт.
2. Нажмите **Choose output folder** и выберите папку назначения.
3. Нажмите **Convert JASPER to JRXML**. Например, из `invoice.jasper` получится `invoice.jrxml`. Если выходной файл уже существует, утилита попросит подтвердить замену.

Открывайте только доверенные файлы `.jasper`. JasperReports загружает их через десериализацию Java.

## Лицензия

[GNU General Public License v3.0](LICENSE)

## Author

<a href="https://github.com/Ruslan-Shevyrev">
	<img src="https://github.com/Ruslan-Shevyrev/ruslan-shevyrev/blob/main/logo/ruslan-shevyrev-logo-signature-transparent.svg" width="260" alt="Ruslan Shevyrev on GitHub">
</a>
