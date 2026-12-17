# Модуль 20 · Hibernate и Spring Data JPA

JDK 21. Откройте Gradle-проект в IntelliJ IDEA и запустите `course.db.Application`.
Из терминала: `./gradlew bootRun`. По умолчанию API доступен на `127.0.0.1:8080`.
H2 создаёт локальный файл `course20.mv.db` в рабочем каталоге. SQL создаёт таблицы,
Hibernate проверяет соответствие схеме. Файл базы не входит в Git.

| Метод | Путь | Вход |
| --- | --- | --- |
| POST | `/account` | `{"firstName":"Иван","lastName":"Иванов","socialNetworkId":1}` |
| GET | `/account/{id}` | ID аккаунта |
| GET | `/account?firstName=иван` | Имя без учёта регистра |
| DELETE | `/account/{id}` | ID аккаунта |
| POST | `/networks` | `{"name":"Учебная сеть"}` |
| GET / DELETE | `/networks/{id}` | ID сети |
| POST | `/people` | `{"phoneNumber":"+70000000001"}` |
| GET / DELETE | `/people/{id}` | ID человека |
| PUT / DELETE | `/people/{id}/networks/{networkId}` | Добавить / убрать членство |

Сначала создайте сеть или опустите необязательное поле `socialNetworkId`.
Сеть с живыми аккаунтами удалять нельзя. Если аккаунтов нет, при удалении сеть
исключается из членств, а люди остаются в БД.

`./gradlew test` проверяет связь Department ↔ Employee на H2.
