package com.example.sdrt;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;


public class addTeacher extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_addteacher);
        EditText name,contact,email,id,password,address,gender;

        name=findViewById(R.id.addTeacherName);
        address=findViewById(R.id.addTeacherAddress);
        contact=findViewById(R.id.addTeacherPhone);
        password=findViewById(R.id.addTeacherpass);
        email=findViewById(R.id.addTeacherEmail);
        gender =findViewById(R.id.addTeachergender);

       Button submit=findViewById(R.id.addTbtn);
     DBHelper DB=new DBHelper(this);
        submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                boolean x=DB.AddTeacher(name.getText().toString(),email.getText().toString(),address.getText().toString(),contact.getText().toString(), gender.getText().toString(),password.getText().toString());
                if(x==true) {
                    Toast.makeText(getApplicationContext(), "Teacher Addded", Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(getApplicationContext(),"Not added",Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}