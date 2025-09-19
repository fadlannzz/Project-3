package com.example.project_3;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import android.content.Intent;
import android.view.View;


import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivitty extends AppCompatActivity {
    private TextView textView;
    private EditText editText;
    public static final String EXTRA_MESSAGE2 = "Pesan";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_second_activitty);
        //dapat inputan dari secondactivity
        editText = findViewById(R.id.editText2);

        //text dari main activity/balasan
        textView = findViewById(R.id.MassageText);
        //dapatkan pesan dari main activity
        Intent intent = getIntent();
        String massage = intent.getStringExtra(MainActivity.EXTRA_MESSAGE);
        textView.setText(massage);
    }

    public void OpenMainActivity(View view) {
        //kembali ke main activity dan mencetak balasan
        Intent intent = new Intent(this, MainActivity.class);
        String massage = editText.getText().toString();
        intent.putExtra(MainActivity.EXTRA_MESSAGE, massage);
        startActivity(intent);
    }
}