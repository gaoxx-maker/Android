package edu.hrbeu.simplepreferencedemo;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.EditText;

public class MainActivity extends Activity {

    private EditText nameText;
    private EditText ageText;
    private EditText heightText;

    public static final String PREFERENCE_NAME = "SaveSetting";
    public static final int MODE = Context.MODE_PRIVATE;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        nameText = findViewById(R.id.name);
        ageText = findViewById(R.id.age);
        heightText = findViewById(R.id.height);
    }

    @Override
    public void onStart(){
        super.onStart();
        loadSharedPreferences();
    }

    @Override
    public void onStop(){
        super.onStop();
        saveSharedPreferences();
    }

    private void loadSharedPreferences(){
        SharedPreferences sharedPreferences = getSharedPreferences(PREFERENCE_NAME, MODE);
        String name = sharedPreferences.getString("名字","");
        int age = sharedPreferences.getInt("年龄", 18);
        float height = sharedPreferences.getFloat("身高",1.81f);

        nameText.setText(name);
        ageText.setText(String.valueOf(age));
        heightText.setText(String.valueOf(height));
    }

    private void saveSharedPreferences(){
        SharedPreferences sharedPreferences = getSharedPreferences(PREFERENCE_NAME, MODE);
        SharedPreferences.Editor editor = sharedPreferences.edit();

        editor.putString("Name", nameText.getText().toString());
        editor.putInt("Age", Integer.parseInt(ageText.getText().toString()));
        editor.putFloat("Height", Float.parseFloat(heightText.getText().toString()));
        editor.apply();
    }


}