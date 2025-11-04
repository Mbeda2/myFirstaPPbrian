package com.example.myfirstappbrian;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;

import com.example.myfirstappbrian.R;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Link the activity to the layout XML file
        setContentView(R.layout.activity_main);
    }
}
