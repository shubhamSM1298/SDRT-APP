package com.example.sdrt;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

public class AdminPage extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_adminpage);
        LinearLayout addTeacher,addStudent,issue,logout,borrow;
        addTeacher=findViewById(R.id.teacher);
        addStudent=findViewById(R.id.student);
        issue=findViewById(R.id.issue);
        logout=findViewById(R.id.logout);
        borrow=findViewById(R.id.borrow);
        setTitle("Admin");
        addTeacher.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent it=new Intent(AdminPage.this, addTeacher.class);
                startActivity(it);
            }
        });
        issue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent it=new Intent(AdminPage.this, BookIssue.class);
                startActivity(it);
            }
        });
        borrow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent it=new Intent(AdminPage.this, HistoryPage.class);
                startActivity(it);
            }
        });
        addStudent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent it=new Intent(AdminPage.this, addStudent.class);
                startActivity(it);
            }
        });

        logout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent it=new Intent(AdminPage.this, MainActivity.class);
                startActivity(it);
            }
        });

    }
}