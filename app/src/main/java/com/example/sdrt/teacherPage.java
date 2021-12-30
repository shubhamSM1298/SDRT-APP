package com.example.sdrt;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

public class teacherPage extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_teacherpage);
        LinearLayout receive,search,issue,issue2,borrow,logout;
        receive=findViewById(R.id.receive);
        search=findViewById(R.id.search);
        issue=findViewById(R.id.issue);
        issue2=findViewById(R.id.issue2);
        borrow=findViewById(R.id.borrow);
        logout=findViewById(R.id.logout);
        setTitle("Librarian");
        receive.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //Intent it=new Intent(AdminPage.this, addTeacher.class);
                //startActivity(it);
            }
        });
        issue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent it=new Intent(teacherPage.this,BookIssue.class);
                startActivity(it);
            }
        });
        borrow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent it=new Intent(teacherPage .this,HistoryPage.class);
                startActivity(it);
            }
        });
        search.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent it=new Intent(teacherPage.this,SearchPage.class);
                startActivity(it);
            }
        });
        issue2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent it=new Intent(teacherPage.this, issue.class);
                startActivity(it);
            }
        });

        logout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent it=new Intent(teacherPage.this, feedback.class);
                startActivity(it);
            }
        });


    }
}