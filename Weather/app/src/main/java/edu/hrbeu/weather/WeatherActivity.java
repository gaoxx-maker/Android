package edu.hrbeu.weather;

import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import edu.hrbeu.weather.http.HttpGetTool;

public class WeatherActivity extends AppCompatActivity implements Runnable {

    TextView txtCity, txtTemp, txtWeather;
    ImageView imgWeather;
    Thread th;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_weather);
        txtCity = (TextView) findViewById(R.id.txtCity);
        txtTemp = (TextView) findViewById(R.id.txtTemp);
        txtWeather = (TextView) findViewById(R.id.txtWeather);
        imgWeather = (ImageView) findViewById(R.id.imgWeather);
        th = new Thread(this);
        th.start();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_stop) {
            if (th != null) {
                th.interrupt();
                th = null;
            }
            Toast.makeText(this, "已停止自动刷新", Toast.LENGTH_SHORT).show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public void run() {
        while (!Thread.interrupted()) {
            try {
                HttpGetTool tool = new HttpGetTool(txtCity, txtTemp, txtWeather, imgWeather);
                String url = "https://wttr.in/Xiamen?format=j1";
                tool.execute(url);
                Thread.sleep(10000);
            } catch (InterruptedException e) {
                break;
            }
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (th != null) {
            th.interrupt();
            th = null;
        }
        Log.i("WeatherActivity", "onDestroy");
    }
}
