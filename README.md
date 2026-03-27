# Selenium Test Project

Bu proje, **Selenium WebDriver** ve **JUnit 5** kullanarak basit bir login testini çalıştırır.

## Özellikler

- Chrome tarayıcısı ile test
- WebDriverManager ile otomatik driver yönetimi
- CAPTCHA sorunu olmayan demo site kullanımı
- Maven projesi (pom.xml ile bağımlılık yönetimi)

## Çalıştırma

1. Java 21 yüklü olmalı.
2. IntelliJ IDEA veya başka bir IDE ile projeyi açın.
3. Maven bağımlılıklarını yükleyin (`pom.xml` üzerinden).
4. `LoginTest` sınıfını çalıştırın.

## Demo Site

Test, [The Internet Demo Login](https://the-internet.herokuapp.com/login) sitesinde çalışmaktadır.
- Kullanıcı adı: `tomsmith`
- Şifre: `SuperSecretPassword!`

> Bu site test amaçlıdır ve CAPTCHA içermez. Otomatik testler için güvenlidir.
> 