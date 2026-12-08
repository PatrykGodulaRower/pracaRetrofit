INSTRUKCJA URUCHOMIENIA PROJEKTU I PLIKU JSON NA INNYM KOMPUTERZE

1. Pobierz projekt z GitHuba:
   git clone https://github.com/PatrykGodulaRower/pracaRetrofit.git

2. Otworz folder z projektem w Android Studio (File -> Open) i poczekaj, az Gradle pobierze biblioteki Retrofit i Gson.

3. Udostepnij plik tasks.json w sieci (Retrofit nie czyta plikow z dysku C:\):
   - Opcja A (najprostsza - GitHub / GitHub Gist):
     Wrzuć plik tasks.json na GitHuba lub GitHub Gist, kliknij przycisk "Raw" i skopiuj adres URL.
   - Opcja B (lokalny serwer na komputerze):
     Wejdz w folder z plikiem tasks.json w terminalu i uruchom prosty serwer:
     python -m http.server 8000
     (Wtedy na emulatorze Androida uzywasz adresu: http://10.0.2.2:8000/)

4. Sprawdz adres w kodzie (plik MainActivity.java):
   - Zmienna BASE_URL musi zawierac adres katalogu z plikiem i konczyc sie ukosnikiem "/", np.:
     https://gist.githubusercontent.com/TWOJ_USER/TWOJ_ID/raw/
   - Nazwa pliku "tasks.json" jest wpisana w pliku ApiService.java w @GET("tasks.json").

5. Uruchom aplikacje:
   - Sprawdz czy emulator lub telefon ma wlaczony internet.
   - Kliknij zielony przycisk Run w Android Studio.
