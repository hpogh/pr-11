package com.example.sunrise;

import android.os.Bundle;
import android.app.Activity;
import android.view.Menu;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Получим ссылку на солнце
        ImageView sunImageView = findViewById(R.id.sun);
        // Анимация для восхода солнца
        Animation sunRiseAnimation = AnimationUtils.loadAnimation(this, R.anim.sun_rise);
        // Подключаем анимацию к нужному View
        sunImageView.startAnimation(sunRiseAnimation);

        // Получим ссылку на часы
        ImageView clockImageView = findViewById(R.id.clock);
        // Анимация для вращения часов
        Animation clockTurnAnimation = AnimationUtils.loadAnimation(this, R.anim.clock_turn);
        clockImageView.startAnimation(clockTurnAnimation);

        // получим ссылку на часовую стрелку
        ImageView hourImageView = findViewById(R.id.hour_hand);
        // анимациядлястрелки
        Animation hourTurnAnimation = AnimationUtils.loadAnimation(this, R.anim.hour_turn);
        // присоединяеманимацию
        hourImageView.startAnimation(hourTurnAnimation);

        // Получим ссылку на траву
        ImageView grassImageView = findViewById(R.id.grass);
        // Анимация мигания травы
        Animation grassBlinkAnimation = AnimationUtils.loadAnimation(this, R.anim.grass_blink);
        // Подключаем анимацию
        grassImageView.startAnimation(grassBlinkAnimation);

        // Получим ссылку на снежинку 1
        ImageView snow1ImageView = findViewById(R.id.snow1);
        // Анимация падения снега
        Animation snowFallAnimation1 = AnimationUtils.loadAnimation(this, R.anim.snow_fall);
        // Подключаем анимацию
        snow1ImageView.startAnimation(snowFallAnimation1);

        // Получим ссылку на снежинку 2
        ImageView snow2ImageView = findViewById(R.id.snow2);
        // Анимация падения снега
        Animation snowFallAnimation2 = AnimationUtils.loadAnimation(this, R.anim.snow_fall);
        // Подключаем анимацию
        snow2ImageView.startAnimation(snowFallAnimation2);

        // Получим ссылку на снежинку 3
        ImageView snow3ImageView = findViewById(R.id.snow3);
        // Анимация падения снега
        Animation snowFallAnimation3 = AnimationUtils.loadAnimation(this, R.anim.snow_fall);
        // Подключаем анимацию
        snow3ImageView.startAnimation(snowFallAnimation3);

    }
}
