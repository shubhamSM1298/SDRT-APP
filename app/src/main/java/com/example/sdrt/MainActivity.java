package com.example.sdrt;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        LinearLayout teacherCard;
        LinearLayout studentCard;
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        LinearLayout adminCard =findViewById(R.id.student);

        adminCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent it;
                it = new Intent(MainActivity.this, AdminLogin.class);
                startActivity(it);
                finish();
            }

        });
        teacherCard=findViewById(R.id.borrow);
        teacherCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(MainActivity.this,TeacherLogin.class);
                startActivity(intent);
                finish();

            }
        });   studentCard=findViewById(R.id.studentCard);
        studentCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               Intent intent=new Intent(MainActivity.this,StudentLogin.class);
               startActivity(intent);
                finish();

            }
        });

    }
}