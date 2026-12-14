# herokuapp_NemchenkoY

UI-автотесты на Java + Selenium для https://the-internet.herokuapp.com

## Тесты
1. **InputsTest** — Chrome headless, ввод 42 в поле, проверка значения.
2. **DialogTest** — Chrome kiosk, открытие модального окна на /dialog.
3. **LoginTest** — Chrome fullscreen, вход tomsmith / SuperSecretPassword!.

## Запуск
```
mvn test
```

При проблемах с корпоративным TLS-прокси:
```
mvn test -Dmaven.resolver.transport=wagon -Dmaven.wagon.http.ssl.insecure=true -Dmaven.wagon.http.ssl.allowall=true -Dmaven.wagon.http.ssl.ignore.validity.dates=true
```

Драйвер Chrome скачивается автоматически (Selenium Manager).
