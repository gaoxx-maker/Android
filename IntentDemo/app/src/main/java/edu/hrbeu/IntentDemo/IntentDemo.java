package edu.hrbeu.IntentDemo;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;

public class IntentDemo extends Activity {
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button button = (Button)findViewById(R.id.btn);
        button.setOnClickListener(new OnClickListener(){
            public void onClick(View view){
                Intent intent = new Intent(IntentDemo.this, ActivityToStart.class);
                startActivity(intent);
            }
        });
    }
}