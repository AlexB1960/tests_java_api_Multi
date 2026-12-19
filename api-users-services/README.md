# Homework N3

Проводится API-тестирование (по свагеру https://users.dev.practic.ordocrm.online/swagger-ui/index.html#/user-controller).
Используются спецификации RequestSpecification и ResponseSpecification, а также валидация
json-схем postpetschema.json и getpetschema.json.

mvn allure:report - собирает аллюр-отчет.

mvn allure:serve - собирает и открывает аллюр-отчет.

mvn test allure:aggregate - только сборка результатов + один агрегированный отчёт в корне.
А корневой отчёт (target/site/allure-maven-plugin в корне проекта) открыть любым сервером,
например:
cd target\site\allure-maven-plugin
python -m http.server 8080