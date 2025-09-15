# Учебный проект selenium-spring-java-randewoo

<p align="center"><a href="https://selenium.dev"><img src="https://selenium.dev/images/selenium_logo_square_green.png" width="100" alt="Selenium"/></a></p>

<p align="center"><b>All-in-one Browser Automation Framework:<br />Web Crawling / Scraping / Testing / Reporting</b></p>

<p align="center"><a href="https://www.selenium.dev/"><img src="https://img.shields.io/badge/docs-seleniumbase.io-11BBAA.svg" alt="SeleniumBase Docs"/></a></p>

[Selenium Server](https://www.selenium.dev/downloads/) поддерживает два набора команд одновременно - новая версия (`WebDriver`, `Google Chrome`) и старая версия (`Selenium RC`).

# Установка JDK (Eclipse Temurin)

Краткое руководство по установке Java Development Kit и настройке окружения.

## 📥 Скачивание

1.  Перейдите на официальную страницу загрузки:  
    [https://adoptium.net/temurin/releases](https://adoptium.net/temurin/releases)

2.  Выберите параметры:
    *   **Версия**: Рекомендуется последняя LTS (например, 21, 17, 11)
    *   **Операционная система**: Windows, macOS, Linux
    *   **Архитектура**: x64, arm64 (обычно определяется автоматически)
    *   **Тип пакета**: JDK (не JRE)

3.  Скачайте установщик (.msi, .pkg, .tar.gz, .deb или .rpm).

## ⚙️ Установка

### Windows
Запустите скачанный файл **`.msi`** и следуйте инструкциям мастера установки.

### macOS
*   **Вариант A**: Установите скачанный файл **`.pkg`**
*   **Вариант B** (через Homebrew):
    ```bash
    brew install --cask temurin
    ```

### Linux
*   **Для .deb-пакетов** (Ubuntu/Debian):
    ```bash
    sudo dpkg -i *.deb
    ```
*   **Для .rpm-пакетов** (RedHat/Fedora):
    ```bash
    sudo rpm -Uvh *.rpm
    ```
*   **Для универсального .tar.gz архива**:
    ```bash
    sudo tar xzf OpenJDK*.tar.gz -C /opt
    ```

## 🔧 Настройка переменных окружения

Чтобы система могла находить исполняемые файлы Java, нужно задать две переменные.

### 1. Переменная `JAVA_HOME`
Указывает на корневую папку, куда установлен JDK.

*   **Windows**:
    ```bash
    setx JAVA_HOME "C:\Program Files\Eclipse Adoptium\jdk-17.0.10.7-hotspot"
    ```
*   **Linux/macOS** (добавить в `~/.bashrc`, `~/.zshrc` или другой профиль):
    ```bash
    export JAVA_HOME="/opt/jdk-17.0.10.7"
    # Или, например, на macOS:
    # export JAVA_HOME=$(/usr/libexec/java_home)
    ```

### 2. Добавление в `PATH`
**`PATH`** — это системная переменная, в которой перечислены пути ко всем папкам с исполняемыми файлами (бинарникам). Добавление пути `%JAVA_HOME%\bin` (Windows) или `$JAVA_HOME/bin` (Linux/macOS) позволяет запускать команды `java`, `javac` и другие из любой директории в терминале.

*   **Windows**:
    ```bash
    setx Path "%JAVA_HOME%\bin;%Path%"
    ```
*   **Linux/macOS** (добавить в тот же файл профиля, что и `JAVA_HOME`):
    ```bash
    export PATH="$JAVA_HOME/bin:$PATH"
    ```

> **⚠️ Важно:** После изменения переменных необходимо перезапустить все открытые терминалы/командные строки.

## ✅ Проверка установки

Откройте новое окно терминала (командной строки) и выполните:

```bash
java -version
javac -version
```

# Установка IntelliJ IDEA Ultimate

Руководство по установке профессиональной IDE для разработки на Java и других языках.

## 🌐 Важная информация для пользователей из РФ

Официальный сайт JetBrains может быть недоступен с некоторых российских IP-адресов.  
**Решение:** Используйте VPN для скачивания и активации лицензии.

## 📥 Скачивание

1.  Перейдите на официальный сайт:  
    [https://www.jetbrains.com/idea/download/](https://www.jetbrains.com/idea/download/)

2.  **Рекомендуется скачать Ultimate версию** — она предоставляет полный набор инструментов для профессиональной разработки, включая поддержку фреймворков, баз данных и веб-технологий.

3.  Выберите версию для вашей ОС (Windows, macOS, Linux).

## ⚙️ Установка

### Windows
1.  Запустите скачанный файл **`.exe`**.
2.  Следуйте шагам мастера установки.
3.  На этапе выбора компонентов отметьте нужные ассоциации файлов и создание ярлыков.

### macOS
1.  Откройте скачанный файл **`.dmg`**.
2.  Перетащите IntelliJ IDEA в папку `Applications`.

### Linux
1.  Распакуйте скачанный архив **`.tar.gz`** в нужную директорию (например, `/opt`):
    ```bash
    sudo tar -xzf ideaIU-*.tar.gz -C /opt
    ```
2.  Для запуска перейдите в папку установки и выполните:
    ```bash
    ./bin/idea.sh
    ```

## 🔐 Активация

IntelliJ IDEA Ultimate является платным продуктом. Доступны следующие варианты лицензии:

*   **Пробная версия (Trial)**: 30 дней бесплатного использования
*   **Для студентов**: бесплатная лицензия через [JetBrains Education](https://www.jetbrains.com/community/education/#students)
*   **Корпоративная лицензия**: через организацию
*   **Индивидуальная подписка**: покупка на официальном сайте

## 🚀 Первый запуск

1.  Отклоните предложение импортировать настройки (выберите `Do not import settings`), если вы устанавливаете IntelliJ IDEA впервые.
2.  Примите лицензионное соглашение.
3.  Настройте тему (Light/Dark) и плагины (можно оставить по умолчанию).
4.  Активируйте лицензию (при необходимости используя VPN).

## 📦 Создание первого проекта

1.  Нажмите `New Project`.
2.  Выберите `Java` → `JDK` → укажите путь к установленному JDK (см. раздел выше).
3.  Убедитесь, что выбран фреймворк (например, Maven/Gradle) и нажмите `Create`.

## 💡 Дополнительно

*   **Обновления**: IDEA уведомляет о доступных обновлениях — рекомендуется поддерживать актуальную версию.
*   **Плагины**: Большой выбор плагинов доступен в `Settings` → `Plugins`.
*   **Настройка**: Программа обладает высокой степенью настройки — настройте под себя в `Settings`/`Preferences`.

---
*IntelliJ IDEA — мощная IDE, значительно ускоряющая процесс разработки за счет умного автодополнения, рефакторинга и отладки.*







## 1. Установка JDK (РАСПИСАТЬ где скачать и как это сделать!!!) рассказать про переменную пути https://adoptium.net/temurin/releases
* Download `Java Platform JDK 17`
  ```
  https://www.oracle.com/java/technologies/downloads/
  ```
    *
  <img width="800" height="400" alt="image" src="https://github.com/user-attachments/assets/1268c509-862b-407d-a048-13dbd03ef0df" />

## 2. Установка Intellij Idea (НЕОБХОДИМО УПОМЯНУТЬ ИСПОЛЬЗОВАНИЕ VPN!!!)
  РЕКОМЕНДУЕТСЯ ULTIMATE VERSION

## 3. ЗАГРУЗКА Selenium Java Client Driver (КАК СКАЧАТЬ selenium для java архивом)

## 4. Driver браузера, установка под windows

![Chrome](https://raw.githubusercontent.com/alrra/browser-logos/main/src/chrome/chrome_24x24.png)

```bash
dfguadgfug
```

## 5. Selenium Server Standolone
# 1.1 Selenium + Java
## 1.1.1 Connect Selenium to Intellij project

НУЖНО ЗАКОММЕНТИРОВАТЬ КОД!!!
```java
System.setProperty("webdriver.chrome.driver", "C:\\webdrivers\\chromedriver.exe");
        driver.manage().window().maximize();
```

**жирный текст**

*курсив*

~~перечеркиваем текст~~

**жирный _курсив_ текст**

**жирный <sub>_курсив_</sub> текст**

**жирный <sup>_курсив_</sup> текст**

<ins>подчеркивание</ins>

Text text text Text text text Text text text
> Text text text (заметка)

[Link text](#5-selenium-server-standolone)

Text text text<br/> перенос Text text text Text text text

- [x] Text text text
- [x] Text text text
- [ ] Text text text

@github/support What do you think of these updates? :relaxed:


СНОСКИ Text text text[^1]
Text text text[^2] 
Text text text[^3]


[^1]: Text
[^2]: Text text text 
[^3]: Text text text


> [!NOTE]
> Test test test

> [!TIP]
> Test test test

> [!IMPORTANT]
> Test test test

> [!WARNING]
> Test test test

> [!CAUTION]
> Test test test


| Rank | Languages |
|-----:|-----------|
|     1| JavaScript|
|     2| Python    |
|     3| SQL       |




  
