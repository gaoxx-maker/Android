package edu.hrbeu.weather.http;

import android.os.AsyncTask;
import android.util.Log;
import android.widget.ImageView;
import android.widget.TextView;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.net.MalformedURLException;

import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class HttpGetTool extends AsyncTask<String, Integer, String> {
    TextView txtCity, txtTemp, txtWeather;
    ImageView imgWeather;

    public HttpGetTool(TextView txtCity, TextView txtTemp, TextView txtWeather, ImageView imgWeather) {
        this.txtCity = txtCity;
        this.txtTemp = txtTemp;
        this.txtWeather = txtWeather;
        this.imgWeather = imgWeather;
    }

    @Override
    protected String doInBackground(String... params) {
        OkHttpClient client = new OkHttpClient();
        try {
            final Request request = new Request.Builder()
                    .url(params[0])
                    .build();
            final Call call = client.newCall(request);
            Response response = call.execute();
            return response.body().string();
        } catch (MalformedURLException e) {
            e.printStackTrace();
            return null;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    protected void onPostExecute(String result) {
        super.onPostExecute(result);
        Log.i("HttpConn", result);

        try {
            JSONObject jsonObject = new JSONObject(result);
            JSONArray currentCondition = jsonObject.getJSONArray("current_condition");
            JSONObject current = currentCondition.getJSONObject(0);

            String temp = current.getString("temp_C");
            JSONArray weatherDescArr = current.getJSONArray("weatherDesc");
            String weatherDesc = weatherDescArr.getJSONObject(0).getString("value");
            String weatherCode = current.getString("weatherCode");

            // 从请求的 URL 中提取城市名
            String city = "";
            JSONArray requestArr = jsonObject.optJSONArray("request");
            if (requestArr != null && requestArr.length() > 0) {
                city = requestArr.getJSONObject(0).optString("query", "");
            }

            txtCity.setText(city);
            txtTemp.setText("温度: " + temp + "°C");
            txtWeather.setText("天气: " + weatherDesc);

            int code = Integer.parseInt(weatherCode);
            if (code == 113) {
                // 晴
                imgWeather.setImageResource(android.R.drawable.ic_menu_send);
            } else if (code >= 116 && code <= 122 || code >= 326 && code <= 332 || code >= 395) {
                // 多云/阴/雪
                imgWeather.setImageResource(android.R.drawable.ic_menu_view);
            } else if (code >= 176 && code <= 185 || code >= 263 && code <= 266 ||
                       code >= 293 && code <= 314 || code >= 353 && code <= 359) {
                // 雨/毛毛雨
                imgWeather.setImageResource(android.R.drawable.ic_menu_compass);
            } else if (code >= 386 && code <= 389) {
                // 雷阵雨
                imgWeather.setImageResource(android.R.drawable.ic_menu_gallery);
            } else if (code >= 200 && code <= 208 || code >= 230 && code <= 260) {
                // 雾/霾/沙尘
                imgWeather.setImageResource(android.R.drawable.ic_menu_help);
            } else if (code >= 179 && code <= 182 || code >= 317 && code <= 325 || code >= 371) {
                // 雪
                imgWeather.setImageResource(android.R.drawable.ic_menu_gallery);
            } else {
                imgWeather.setImageResource(android.R.drawable.ic_menu_help);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}
