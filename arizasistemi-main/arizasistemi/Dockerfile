# 1. Aşama: Build (Derleme) Aşaması
FROM eclipse-temurin:17-jdk-alpine AS build
WORKDIR /app

# Maven sargı dosyalarını ve pom.xml'i kopyala
COPY .mvn/ .mvn
COPY mvnw pom.xml ./

# Bağımlılıkları indir (önbellekleme için)
RUN ./mvnw dependency:go-offline

# Kaynak kodların tamamını kopyala
COPY src ./src

# Projeyi testleri atlayarak paketle (JAR dosyasını oluştur)
RUN ./mvnw clean package -DskipTests

# 2. Aşama: Çalıştırma (Run) Aşaması
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

# İlk aşamada üretilen jar dosyasını çalışma dizinine kopyala
COPY --from=build /app/target/*.jar app.jar

# Uygulamanın çalışacağı port (Render otomatik ayarlar ama standart olarak bırakılır)
EXPOSE 8080

# Uygulamayı başlat
ENTRYPOINT ["java", "-jar", "app.jar"]