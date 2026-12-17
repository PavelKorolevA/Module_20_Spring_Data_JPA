# Модуль 20 · Hibernate и Spring Data JPA

JDK 21. Откройте Gradle-проект в IntelliJ IDEA и запустите `course.db.Application`.
Из терминала: `./gradlew bootRun`. По умолчанию API доступен на `127.0.0.1:8080`.
H2 создаёт локальный файл `course20.mv.db` в рабочем каталоге. SQL создаёт таблицы,
Hibernate проверяет соответствие схеме. Файл базы не входит в Git.

## Easy

- [Ответы на вопросы](src/main/java/course/db/easy/questions)
- [Связь Department ↔ Employee](src/main/java/course/db/easy/model). Запуск проверки связи: `./gradlew test`.

## Middle

[Hibernate и работа с людьми, соцсетями и членством](src/main/java/course/db/middle).

| Метод | Путь | Вход |
| --- | --- | --- |
| GET / DELETE | `/account/{id}` | ID аккаунта |
| POST | `/networks` | `{"name":"Учебная сеть"}` |
| GET / DELETE | `/networks/{id}` | ID сети |
| POST | `/people` | `{"phoneNumber":"+70000000001"}` |
| GET / DELETE | `/people/{id}` | ID человека |
| PUT / DELETE | `/people/{id}/networks/{networkId}` | Добавить / убрать членство |

Сеть с живыми аккаунтами удалять нельзя. Если аккаунтов нет, при удалении сеть исключается из членств, а люди остаются в БД.

## Hard

[Сохранение и поиск аккаунтов через Spring Data JPA](src/main/java/course/db/hard).

| Метод | Путь | Вход |
| --- | --- | --- |
| POST | `/account` | `{"firstName":"Иван","lastName":"Иванов","socialNetworkId":1}` |
| GET | `/account?firstName=иван` | Имя без учёта регистра |

Сначала создайте сеть или опустите необязательное поле `socialNetworkId`.
