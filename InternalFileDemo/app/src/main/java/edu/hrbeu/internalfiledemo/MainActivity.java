package edu.hrbeu.internalfiledemo;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends Activity {

    private static final String TAG = "MainActivity";
    private final String FILE_NAME = "fileDemo.txt";
    private TextView labelView;
    private TextView displayView;
    private CheckBox appendBox ;
    private EditText entryText;
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        labelView = findViewById(R.id.label);
        displayView = findViewById(R.id.display);
        appendBox = findViewById(R.id.append);
        entryText = findViewById(R.id.entry);
        Button writeButton = findViewById(R.id.write);
        Button readButton = findViewById(R.id.read);
        writeButton.setOnClickListener(writeButtonListener);
        readButton.setOnClickListener(readButtonListener);
        entryText.selectAll();
        entryText.requestFocus();
    }


    OnClickListener writeButtonListener = new OnClickListener() {
        @Override
        public void onClick(View v) {
            int mode = appendBox.isChecked() ? Context.MODE_APPEND : Context.MODE_PRIVATE;
            try (FileOutputStream fos = openFileOutput(FILE_NAME, mode)) {
                String text = entryText.getText().toString();
                fos.write(text.getBytes());
                labelView.setText(getString(R.string.write_success, text.length()));
                entryText.setText("");
            } catch (IOException e) {
                Log.e(TAG, "Error writing file", e);
            }
        }
    };

    OnClickListener readButtonListener = new OnClickListener() {
        @Override
        public void onClick(View v) {
            displayView.setText("");
            try (FileInputStream fis = openFileInput(FILE_NAME)) {
                int size = fis.available();
                if (size == 0) {
                    return;
                }
                byte[] readBytes = new byte[size];
                if (fis.read(readBytes) != -1) {
                    String text = new String(readBytes);
                    displayView.setText(text);
                    labelView.setText(getString(R.string.read_success, text.length()));
                }
            } catch (IOException e) {
                Log.e(TAG, "Error reading file", e);
            }
        }
    };

}
