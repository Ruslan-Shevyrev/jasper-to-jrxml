# Jasper-to-jrxml

Настольная утилита для преобразования скомпилированных отчётов JasperReports (`.jasper`) в редактируемые шаблоны (`.jrxml`). Использует JasperReports 6.18.1.

## Сборка и запуск

Для сборки нужны JDK 8 или новее и Maven. Для запуска нужна Java с поддержкой графического интерфейса.

```sh
mvn clean package
java -jar target/jasper-to-jrxml-1.0-SNAPSHOT-app.jar
```

В окне выберите файл `.jasper` и папку назначения, затем нажмите **Convert JASPER to JRXML**. Например, из `invoice.jasper` получится `invoice.jrxml`. Если файл уже существует, утилита попросит подтвердить замену.

Открывайте только доверенные файлы `.jasper`. JasperReports загружает их через десериализацию Java.
