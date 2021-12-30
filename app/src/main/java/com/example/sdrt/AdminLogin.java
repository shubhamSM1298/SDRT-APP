package com.example.sdrt;


import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AdminLogin extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        final EditText[] user = new EditText[1];
        final EditText[] pass = new EditText[1];
        Button submit;
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_adminlogin);
        submit=findViewById(R.id.adminLoginBtn);
        submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                user[0] =findViewById(R.id.adminSignInEmailET);
                pass[0] =findViewById(R.id.adminSignInPassET);
                String us= user[0].getText().toString();
                String pa= pass[0].getText().toString();
                if(us.equals("admin")&&pa.equals("admin")) {
                    Intent it = new Intent(AdminLogin.this, AdminPage.class);
                    startActivity(it);
                }
                else{
                    Toast.makeText(getApplicationContext(),"Invalid",Toast.LENGTH_LONG).show();
                }
            }
        });
    }
}