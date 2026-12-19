# Jasper to JRXML

[Read in English](README.md)

Настольная утилита для преобразования скомпилированных отчётов JasperReports (`.jasper`) в редактируемые шаблоны (`.jrxml`). Использует JasperReports 6.18.1.

## Сборка и запуск

Для сборки нужны JDK 8 или новее и Maven. Запускайте приложение в графической сессии.

```sh
mvn clean package
java -jar target/jasper-to-jrxml-1.0-SNAPSHOT-app.jar
```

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
