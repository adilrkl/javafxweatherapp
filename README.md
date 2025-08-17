## WeatherApp (JavaFX)

Basit bir JavaFX masaüstü hava durumu uygulaması. Seçtiğiniz şehir için OpenWeatherMap üzerinden anlık hava durumu bilgilerini (sıcaklık, rüzgar hızı, açıklama ve ikon) gösterir.

### Türkçe

- **Teknolojiler**: Java 17, JavaFX 17, Maven, Jackson, Java HTTP Client
- **Ana özellikler**:
  - **Şehir seçimi**: `İstanbul`, `Ankara`, `Eskişehir`, `London`
  - **Gerçek zamanlı veri**: OpenWeatherMap API
  - **Detay penceresi**: Sıcaklık, rüzgar hızı ve ikon
  - **Yükleniyor göstergesi** ve hata bildirimleri

#### Gereksinimler
- Java JDK 17
- Maven 3.8+ (veya projenin Maven Wrapper'ı `mvnw`)
- İnternet bağlantısı (OpenWeatherMap çağrıları için)

#### Kurulum
```bash
# Depoyu klonla
git clone <repo-url>
cd weatherapp

# .env dosyasını oluştur
cp .env.example .env
# .env dosyasını editör ile açıp API anahtarınızı girin
```

#### OpenWeatherMap API Anahtarı
- Ücretsiz API anahtarı alın: `https://openweathermap.org/api`
- `.env` dosyasında `OPENWEATHERMAP_API_KEY` değerini kendi anahtarınızla değiştirin.

#### Çalıştırma
- Maven Wrapper (önerilen):
```bash
# Windows
mvnw.cmd clean javafx:run
# macOS/Linux
./mvnw clean javafx:run
```
- Sistem Maven ile:
```bash
mvn clean javafx:run
```

#### Kullanım
1. Uygulamayı çalıştırın.
2. Açılan pencereden bir şehir seçin ve "Hava Durumunu Getir" butonuna basın.
3. Detay penceresinde sıcaklık, rüzgar hızı ve ilgili hava durumu ikonu görüntülenir.

#### Şehir Listesine Ekleme
- Yeni bir şehir eklemek için `src/main/java/com/example/weatherapp/model/Cities.java` dosyasına yeni bir enum girdisi ekleyin.

#### Teşekkür
- Hava durumu verileri: OpenWeatherMap (`https://openweathermap.org`)

---

### English

- **Tech stack**: Java 17, JavaFX 17, Maven, Jackson, Java HTTP Client
- **Features**:
  - **City selection**: `İstanbul`, `Ankara`, `Eskişehir`, `London`
  - **Real-time data** from OpenWeatherMap API
  - **Details window**: temperature, wind speed and weather icon
  - **Loading indicator** and error dialogs

#### Prerequisites
- Java JDK 17
- Maven 3.8+ (or the project Maven Wrapper `mvnw`)
- Internet connection (for API calls)

#### Setup
```bash
git clone <repo-url>
cd weatherapp

# Create .env file
cp .env.example .env
# Edit .env file and add your API key
```

#### OpenWeatherMap API Key
- Get a free API key: `https://openweathermap.org/api`
- Edit `.env` file and replace `OPENWEATHERMAP_API_KEY` with your actual key.

#### Run
- With Maven Wrapper (recommended):
```bash
# Windows
mvnw.cmd clean javafx:run
# macOS/Linux
./mvnw clean javafx:run
```
- With system Maven:
```bash
mvn clean javafx:run
```

#### Usage
1. Run the app.
2. Select a city and click "Hava Durumunu Getir" (Get Weather).
3. A details window will show temperature, wind speed, description and the related icon.

#### Add New Cities
- Add a new enum entry to `src/main/java/com/example/weatherapp/model/Cities.java`.

#### Acknowledgements
- Weather data by OpenWeatherMap (`https://openweathermap.org`)
