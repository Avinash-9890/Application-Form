package com.example.androiduiwidgetsform;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText edtName,edtPassword,edtPhone;
    RadioButton rb1,rb2;
    CheckBox cb1,cb2,cb3;
    Spinner sp;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        edtName = findViewById(R.id.edtName);
        edtPassword = findViewById(R.id.edtPassword);
        edtPhone = findViewById(R.id.edtPhone);

        rb1 = findViewById(R.id.rb1);
        rb2 = findViewById(R.id.rb2);

        cb1= findViewById(R.id.cb1);
        cb2 = findViewById(R.id.cb2);
        cb3 = findViewById(R.id.cb3);

        sp = findViewById(R.id.sp);


    }

    public void getAllValues(View view) {


        //---------  get value from edittext-----------------

        String name = edtName.getText().toString();
        String password = edtPassword.getText().toString();
        String phone = edtPhone.getText().toString();


        //---------  get value from Radio Button-----------------

        String gender ="";

        if (rb1.isChecked()){

            gender= rb1.getText().toString();
        }
        if (rb2.isChecked()){
            gender = rb2.getText().toString();
        }

        //---------  get value from check Box-----------------


        String interest="";

        if (cb1.isChecked()){
            interest+=cb1.getText().toString();

        }
        if (cb2.isChecked()){
           interest+= cb2.getText().toString();
        }
        if (cb3.isChecked()){
            interest+= cb3.getText().toString();

        }

        //---------  get value from Cities-----------------

        String cities = sp.getSelectedItem().toString();



        //---------  Print all value in Toast-----------------

        String res = name+"\n"+password+"\n"+phone+"\n"+gender+"\n"+interest+"\n"+cities;

        Toast.makeText(this, res, Toast.LENGTH_SHORT).show();

    }
}