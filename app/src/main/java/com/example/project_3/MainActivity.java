package com.example.project_3;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    //inisialisasi
    private EditText editText;
    private TextView textView;
    public static final String EXTRA_MESSAGE = "Pesan";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        //dapat inputan pesan dari main activity
        editText=findViewById(R.id.editText);
        //out balasan dari second activity
        textView=findViewById(R.id.MassageText2);

        Intent intent = getIntent();
        String massage = intent.getStringExtra(EXTRA_MESSAGE);
        textView.setText(massage);
    }

    public void OpenSecondActivity(View view) {
        //ke second activity dan mencetak pesan
        Intent intent = new Intent(this, SecondActivitty.class);
        String massage = editText.getText().toString();
        intent.putExtra(EXTRA_MESSAGE, massage);
        startActivity(intent);
    }
}