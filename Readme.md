# Работа студии аутсорсинга трёхмерной графики

Учебная практика, Ларионов Д. Д. Система автоматизирует регистрацию заказов, расчёт стоимости,
контроль этапов выполнения и проверку комплектности файлов 3D-актива.

## Структура

- `JavaRealization/StudyPractice` – Java-проект (Gradle): код в `src/main`, тесты в `src/test`
- `PythonRealization` – процедурная реализация на Python
- `data/database.json` – рабочие данные
- `database` – физическая модель SQLite: `schema.sql`, `import_json.py`, `queries.sql`
- `TestFolder` – набор файлов 3D-актива для проверки комплектности

## Запуск

- Java: запустить `org.example.Main`, аргумент программы – путь к `data/database.json`.
- Тесты: `gradlew test` в папке `JavaRealization/StudyPractice`.
- База данных: `python database/import_json.py` создаёт `database/studio.db` из `data/database.json`.

## Хранение

Код, тесты, схема базы и данные хранятся в Git. Файл `studio.db` создаётся скриптом и в репозиторий
не добавляется. Файлы сборки и настройки среды исключены через `.gitignore`.
