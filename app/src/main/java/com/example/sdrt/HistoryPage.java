package com.example.sdrt;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class HistoryPage extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_borrow);
        String name="Name\n";
        String title="Book name\n";
        String Date="Date\n";
        TextView n,p,e;
        n=findViewById(R.id.stunames);
        p=findViewById(R.id.stucontacts);
        e=findViewById(R.id.stuemails);
        DBHelper DB=new DBHelper(this);
        Cursor result=DB.getStudents();
        Cursor result2=DB.getName();
        String l[] = new String[100];
        while(result2.moveToNext()) {

                    name = name + result2.getString(1) + "\n";
                    title = title + result2.getString(0) + "\n";
                    Date = Date + result2.getString(2) + "\n";

        }
        n.setText(name);
        p.setText(title);
        e.setText(Date);

    }
}