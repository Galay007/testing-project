# Testing Project

Автоматизированные UI-тесты для веб- и мобильного приложений:
- **Веб-тесты**: главная страница Яндекса (`YaHomePageTests`)
- **Мобильные тесты**: приложение Wikipedia Alpha (`MobilePageTests`)

Проект использует:
- **Selenium WebDriver** + **Appium** для автоматизации
- **TestNG**
- **Page Object Model** + **Fluent API**
- **WebDriverManager** для управления драйверами
- Поддержка **локального и удалённого запуска** (через capability-параметры)

---

## Структура проекта
```
src/
├── main/
│   └── java/
│       └── ru.ui/
│           ├── config/
│           │   └── ConfigWebMobile.java # конфигурация для веб и мобильных драйверов.
│           └── pages/
│               ├── MobilePage.java # Page Object классы для приложения
│               └── YaHomePage.java # Page Object классы для веб
│  
└── test/
    └── java/
        └── ru.ui/
            ├── mobile/
            │   └── MobilePageTests.java # мобильные тесты
            └── web/
                └── YaHomePageTests.java # веб тесты
```

## Требуемое окружение

| Компонент | Версия 
|----------|---------------------|
| **Java** | 21 |
| **Maven** | 4.0.0 |
| **Appium Server** | 3.1.2 |
| **Android SDK** | с `platform-tools`, `emulator`, `system-images` (API ≥ 28) |
| **Эмулятор / Устройство** | Android 9+ (включённый `adb` и `developer options`) |
| **Браузер (для веб)** | Chrome  |

💡 Для мобильных тестов:  

- Установить Appium сервер: 

> ```bash
> npm install -g appium@latest
> appium driver install uiautomator2@latest

- Установите Android Studio: https://developer.android.com/studio
- Создайте виртуальный Adroid эмулятор (в моем проекте это Pixel_9)
- Установите на эмулятор `org.wikipedia.alpha` на устройство/эмулятор (скачать https://github.com/wikimedia/apps-android-wikipedia/releases?spm=a2ty_o01.29997173.0.0.39bf5171VaBsXW)

            
## Запуск веб-тестов (YaHomePageTests)

```bash
mvn test -Dtest=YaHomePageTests
```
#### Методы веб-тестов:
```java
1. testPageLoadsSuccessfullyByTitle() // Сценарий 1: Проверка успешной загрузки страницы по Title
2. testSearchFunctionality()          // Сценарий 2: Проверка работы строки поиска
3. testLogoIsDisplayed()              // Сценарий 3: Проверка отображения логотипа
4. testNavigationToAboutUs()          // Сценарий 4: Проверка перехода по первой найденной ссылке
```
#### Результаты веб тестирования:

<p align="left">
  <img src="web-tests-result.png" alt="Результаты веб-тестов" width="400"/>
</p>



## Запуск мобильных-тестов (MobilePageTests)

- Запустить Appium сервер:

```bash
appium --address 127.0.0.1 -p4723
```
<p align="left">
  <img src="appium-server-run.png" alt="Результаты веб-тестов" width="1000"/>
</p>

- Запустить эмулятор:

```bash
emulator -avd Pixel_9
```
<p align="left">
  <img src="android-emulator-run.png" alt="Результаты веб-тестов" width="1000"/>
</p>

- Запустить тесты:

```bash
mvn test -Dtest=MobilePageTests
```

#### Методы мобильных тестов:

```java
1. testAppIsRunning()                   // Сценарий 1: Сценарий 1: Проверка на то, что приложение открыто
2. testArticleOpensAndTitleIsVisible()  // Сценарий 2: Поиск статьи по ключевому слову
3. testArticleTitleContainsKeyword()    // Сценарий 3: Проверка заголовка открытой статьи
4. testClearSearchInputInput()          // Сценарий 4: Удаление текста в строке поиска
```

#### Результаты мобильного тестирования:

<p align="left">
  <img src="mobile-tests-result.png" alt="Результаты веб-тестов" width="1000"/>
</p>




