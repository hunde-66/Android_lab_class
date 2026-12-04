package com.example.lab_5;

import android.annotation.SuppressLint;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class MainActivity extends AppCompatActivity {
    private static final String TAG = "MainActivity";
    @SuppressLint("StaticFieldLeak")
    static TextView txtView;
    EditText editTextName, editTextEmail;
    Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtView = findViewById(R.id.ebba_3);
        editTextName = findViewById(R.id.ebba_1);
        editTextEmail = findViewById(R.id.ebba_2);
        btnSubmit = findViewById(R.id.btnSubmit);

        btnSubmit.setOnClickListener(v -> {
            String name = editTextName.getText().toString();
            String email = editTextEmail.getText().toString();
            @SuppressWarnings("deprecation")
            PostDataTask task = new PostDataTask();
            task.execute("register", name, email);
        });
    }

    @SuppressWarnings("deprecation")
    private static class PostDataTask extends AsyncTask<String, Void, String> {

        @Override
        protected String doInBackground(String... params) {
            String url_rgister = "https://abajifartech.com/mad/insert_data.php";
            String operation = params[0];
            String name = params[1];
            String email = params[2];
            @SuppressWarnings("StringEquality")
            boolean isRegister = (operation == "register");
            if (isRegister){
                try {
                    // Create URL object
                    URL url = new URL(url_rgister);

                    // Open connection
                    HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                    connection.setRequestMethod("POST");
                    connection.setDoOutput(true);
                    connection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");

                    // Prepare POST data
                    String postData = "name=" + name + "&email=" + email;

                    // Write data to output stream
                    OutputStream outputStream = connection.getOutputStream();
                    outputStream.write(postData.getBytes());
                    outputStream.flush();
                    outputStream.close();

                    // Read the response
                    BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
                    StringBuilder response = new StringBuilder();
                    String line;

                    while ((line = reader.readLine()) != null) {
                        response.append(line);
                    }

                    reader.close();
                    connection.disconnect();

                    return response.toString();

                } catch (Exception e) {
                    Log.e(TAG, "Error posting data", e);
                    return null;
                }
            }

            return null;
        }

        @Override
        protected void onPostExecute(String result) {
            super.onPostExecute(result);

            if (result != null) {
                txtView.setText(result);
                Log.d(TAG, "Server Response: " + result);

            } else {
                Log.e(TAG, "Failed to get server response");
            }
        }
    }
}
