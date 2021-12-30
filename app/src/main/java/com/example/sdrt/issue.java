package com.example.sdrt;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class issue extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.issue);
        EditText name = (EditText) findViewById(R.id.name);
        EditText dob = (EditText) findViewById(R.id.dob);
        EditText l = (EditText) findViewById(R.id.dob2);
        Button insert = findViewById(R.id.btnInsert);
        DBHelper DB=new DBHelper(this);
        insert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String nameTXT = name.getText().toString();
                String dobTXT = dob.getText().toString();
                String p = l.getText().toString();
                boolean A = DB.issueBook(nameTXT, dobTXT, p);
                if(A==true)
                    Toast.makeText(issue.this, "New Entry Inserted", Toast.LENGTH_SHORT).show();
                else
                    Toast.makeText(issue.this, "New Entry Not Inserted", Toast.LENGTH_SHORT).show();
            }

        });
    }
}
