package com.example.newsletter;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private AutoCompleteTextView emailList;
    private TextView subscriptionText;
    private ListView subList;
    private Button confirmBtn;
    private String selectedFromList;

    private String[] emails = {"email1@example.com", "email2@example.com", "email3@example.com"};
    private String[] subscriptions = {"Daily", "Weekly", "Monthly"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        emailList = findViewById(R.id.emailList);
        subscriptionText = findViewById(R.id.sub);
        subList = findViewById(R.id.subList);
        confirmBtn = findViewById(R.id.confirmBtn);

        // Lier l'AutoCompleteTextView à la liste des emails
        ArrayAdapter<String> emailAdapter = new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, emails);
        emailList.setAdapter(emailAdapter);

        // Lier la ListView au tableau des abonnements
        ArrayAdapter<String> subscriptionAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_single_choice, subscriptions);
        subList.setAdapter(subscriptionAdapter);

        subList.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                selectedFromList = (String) subList.getItemAtPosition(position);
            }
        });

        confirmBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (selectedFromList != null) {
                    String email = emailList.getText().toString();
                    Toast.makeText(MainActivity.this, "Email: " + email + "\nSubscription: " + selectedFromList, Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(MainActivity.this, "Please select a subscription", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
