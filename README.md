# java-maven-multimodule 🔴

Maven **multi-module**: parent (pom) + `lib` (jar) + `app` (Spring Boot, depends on lib).

## Expected on deploy
Kök `mvn package` tüm modülleri kurar; deployable fat-jar **`app/target/app.jar`**'da — kök `target/`'da değil (parent pom packaging). komuta'nın `COPY /build/target/*.jar` (kök) varsayımı burada **boşa düşer** → hangi artifact deploy edilecek? `BP_MAVEN_BUILT_ARTIFACT` belirsizliği. Doğrula: app modülü seçiliyor mu, yoksa "jar bulunamadı" mı?

## Run
```bash
mvn package
java -jar app/target/app.jar   # serves on :8080
```

Pinned: Spring Boot 3.4.1, Java release 21.
