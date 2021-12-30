package com.example.sdrt;


import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;


public class addStudent extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_addstudent);
        EditText name,contact,email,id,password,address,gender;

        name=findViewById(R.id.addStudentName);
        address=findViewById(R.id.addStudentAddress);
        contact=findViewById(R.id.addStudentPhone);
        password=findViewById(R.id.addStudentpass);
        email=findViewById(R.id.addStudentEmail);
        gender =findViewById(R.id.addStudentgender);

        Button submit=findViewById(R.id.addSbtn);
        DBHelper DB=new DBHelper(this);
        submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                boolean x=DB.AddStudent(name.getText().toString(),email.getText().toString(),address.getText().toString(),contact.getText().toString(), gender.getText().toString(),password.getText().toString());
                if(x==true) {
                    Toast.makeText(getApplicationContext(), "Student Addded", Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(getApplicationContext(),"Not added",Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}