- [x] Java 17 
- [x] Gradle 8.7

Стек технологий:

`Gradle` - сборщик проектов.  \
`JUnit5` - executor тестов.\
`REST Assured` - библиотека для упращения тестирования REST сервисов.\
`Allure Report` - визуализация тестовых результатов.\
`FakerJava` - генерация тестовых данных.\
`AsserJ` - Исполнение ассертов.\
`Lombok` - Создание гетеров и сетеров.

Коротко про структуру:

`java/io/pet_store/api/config` - чтение конфига \
`java/io/pet_store/api/dto` - DTO \
`java/io/pet_store/api/service` - запросы \
`java/io/pet_store/api/specification` - спецификации запросов и ответов \
`java/io/pet_store/steps` - ассерты \
`java/io/pet_store/test` - сами тесты \
`java/io/pet_store/test_data` - генерация тестовых данных 


запустить тесты `./gradlew clean test allureServe` 
