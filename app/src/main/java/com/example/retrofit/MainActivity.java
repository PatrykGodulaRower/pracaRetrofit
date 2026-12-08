package com.example.retrofit;

import android.os.Bundle;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/**
 * Glowna aktywnosc aplikacji.
 * Odpowiada za polaczenie z API przez Retrofit, pobranie pliku JSON
 * oraz wyswietlenie listy zadan w komponencie ListView.
 */
public class MainActivity extends AppCompatActivity {

    /** Tag uzywany do logowania zdarzen i bledow w konsoli Logcat. */
    private static final String TAG = "MainActivityRetrofit";

    /**
     * Adres bazowy serwera z plikiem JSON.
     * Musi konczyc sie znakiem ukosnika.
     */
    private static final String BASE_URL = "https://gist.githubusercontent.com/TWOJ_USER/TWOJ_ID/raw/";

    /** Komponent interfejsu wyswietlajacy pobrana liste zadan. */
    private ListView listViewTasks;

    /**
     * Inicjalizuje widok aktywnosci i uruchamia pobieranie danych z sieci.
     *
     * @param savedInstanceState zapisany stan aktywnosci przy ponownym tworzeniu
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listViewTasks = findViewById(R.id.listViewTasks);
        loadTasksFromJson();
    }

    /**
     * Tworzy instancje klienta Retrofit z konwerterem Gson
     * i wykonuje asynchroniczne zapytanie GET po liste zadan.
     */
    private void loadTasksFromJson() {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiService apiService = retrofit.create(ApiService.class);
        Call<List<Task>> call = apiService.getTasks();

        call.enqueue(new Callback<List<Task>>() {
            @Override
            public void onResponse(Call<List<Task>> call, Response<List<Task>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    displayTasks(response.body());
                } else {
                    Log.e(TAG, "Blad odpowiedzi serwera: " + response.code());
                    Toast.makeText(MainActivity.this, "Blad serwera: " + response.code(), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Task>> call, Throwable t) {
                Log.e(TAG, "Blad polaczenia sieciowego", t);
                Toast.makeText(MainActivity.this, "Brak polaczenia z API", Toast.LENGTH_SHORT).show();
            }
        });
    }

    /**
     * Przetwarza liste obiektow Task na czytelne napisy
     * i podpina je do ListView za pomoca prostego adaptera.
     *
     * @param tasks lista pobranych zadan z pliku JSON
     */
    private void displayTasks(List<Task> tasks) {
        List<String> formattedItems = new ArrayList<>();

        for (Task task : tasks) {
            String status = task.isDone() ? "[WYKONANE]" : "[DO ZROBIENIA]";
            formattedItems.add(task.getId() + ". " + task.getTitle() + " " + status);
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                formattedItems
        );
        listViewTasks.setAdapter(adapter);
    }
}