package edu.hrbeu.BroadcastReceiverDemo;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.EditText;

public class BroadcastReceiverDemo extends Activity {
    private EditText entryText;
    private Button button;

    private MyBroadcastReceiver receiver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        entryText = (EditText)findViewById(R.id.entry);
        button = (Button)findViewById(R.id.btn);

        // 动态注册
        receiver = new MyBroadcastReceiver();
        IntentFilter filter = new IntentFilter("edu.hrbeu.BroadcastReceiverDemo");
        registerReceiver(receiver, filter);

        button.setOnClickListener(new OnClickListener(){
            public void onClick(View view){
                Intent intent = new Intent("edu.hrbeu.BroadcastReceiverDemo");
                intent.putExtra("message", entryText.getText().toString());
                sendBroadcast(intent);
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        unregisterReceiver(receiver); // 注销
    }

}