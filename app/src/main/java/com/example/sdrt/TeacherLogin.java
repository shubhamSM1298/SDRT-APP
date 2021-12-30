package com.example.sdrt;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class TeacherLogin extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_teacherlogin);
        DBHelper DB =new DBHelper(this);
        Button submit=findViewById(R.id.teacherLoginBtn);
        submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                EditText user = findViewById(R.id.teacher_Login_id);
                EditText pass = findViewById(R.id.teacherLoginPassword);
                String us=user.getText().toString();
                String pa=pass.getText().toString();
                if (us.equals("") || pa.equals("")) {
                    Toast.makeText(TeacherLogin.this, "Please enter all the fields", Toast.LENGTH_SHORT).show();
                }
                else {
                    try {
                        Boolean checkuserpass = false;
                        Cursor te = DB.getTeachers();
                        while (te.moveToNext()) {
                            if (te.getString(1).equals(us)) {
                                if (te.getString(6).equals(pa)) {
                                    checkuserpass = true;

                                }
                            }
                        }
                        if (checkuserpass == true) {
                            Toast.makeText(getApplicationContext(), "Sign in successfull", Toast.LENGTH_SHORT).show();
                            Intent intent = new Intent(TeacherLogin.this, teacherPage.class);
                            intent.putExtra("S",us);
                            startActivity(intent);

                        } else {
                            Toast.makeText(getApplicationContext(), "Invalid Credentials", Toast.LENGTH_SHORT).show();
                        }
                    }
                    catch (Exception E){
                        Toast.makeText(getApplicationContext(), E.toString(), Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });
    }
}