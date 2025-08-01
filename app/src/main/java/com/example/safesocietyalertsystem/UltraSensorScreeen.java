package com.example.safesocietyalertsystem;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.google.firebase.database.ChildEventListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.io.ByteArrayOutputStream;

import pl.droidsonroids.gif.GifImageView;

public class UltraSensorScreeen extends AppCompatActivity {


    ImageView img_ultra_back,img_fire;


    FirebaseDatabase database;
    DatabaseReference myRef;
    String fireValue,img;

    TextView tv_fire;
    GifImageView gif;

    Button btn_back;
    TextView tv_date,tv_time;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ultra_sensor_screeen);

        tv_date = findViewById(R.id.tv_date);
        tv_time = findViewById(R.id.tv_time);

        img_ultra_back=findViewById(R.id.img_ultra_back);
        img_fire=findViewById(R.id.img_fire);
        tv_fire=findViewById(R.id.tv_fire);
        btn_back=findViewById(R.id.btn_back);





        img_ultra_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent backIntent=new Intent(UltraSensorScreeen.this,DashboardScreen.class);
                startActivity(backIntent);
                finish();
            }
        });

        btn_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent backIntent=new Intent(UltraSensorScreeen.this,DashboardScreen.class);
                startActivity(backIntent);
                finish();
            }
        });


        database = FirebaseDatabase.getInstance();
        myRef = database.getReference("CurrentData");
        DatabaseReference callref=myRef.child("1000");


        myRef.addChildEventListener(new ChildEventListener() {
            @Override
            public void onChildAdded(@NonNull DataSnapshot snapshot, @Nullable String previousChildName) {
                fireValue=snapshot.child("Waterlavel").getValue(String.class);
//                img=snapshot.child("img").getValue(String.class);
                tv_date.setText(snapshot.child("Dated").getValue(String.class));
                tv_time.setText(snapshot.child("Timed").getValue(String.class));

                int waterLevel = Integer.parseInt(fireValue);
//                Toast.makeText(UltraSensorScreeen.this, ""+fireValue, Toast.LENGTH_SHORT).show();

                if (waterLevel > 4)
                {
                    tv_fire.setText("Water level is Low in Dispenser");
                    img_fire.setImageResource(R.drawable.empty);
                }
                else if (waterLevel > 2 && waterLevel <= 4) {
                    tv_fire.setText("Water level is Nomral in Dispenser");
                    img_fire.setImageResource(R.drawable.normal);
                }
                else {
                    tv_fire.setText("Water level is High in Dispenser");
                    img_fire.setImageResource(R.drawable.full);
                }

            }

            @Override
            public void onChildChanged(@NonNull DataSnapshot snapshot, @Nullable String previousChildName) {
                fireValue=snapshot.child("Waterlavel").getValue(String.class);
//                img=snapshot.child("img").getValue(String.class);
                tv_date.setText(snapshot.child("Dated").getValue(String.class));
                tv_time.setText(snapshot.child("Timed").getValue(String.class));

                int waterLevel = Integer.parseInt(fireValue);
//                Toast.makeText(UltraSensorScreeen.this, ""+fireValue, Toast.LENGTH_SHORT).show();

                if (waterLevel > 4)
                {
                    tv_fire.setText("Water level is Low in Dispenser");
                    img_fire.setImageResource(R.drawable.empty);
                }
                else if (waterLevel > 2 && waterLevel <= 4) {
                    tv_fire.setText("Water level is Nomral in Dispenser");
                    img_fire.setImageResource(R.drawable.normal);
                }
                else {
                    tv_fire.setText("Water level is High in Dispenser");
                    img_fire.setImageResource(R.drawable.full);
                }
            }

            @Override
            public void onChildRemoved(@NonNull DataSnapshot snapshot) {

            }

            @Override
            public void onChildMoved(@NonNull DataSnapshot snapshot, @Nullable String previousChildName) {

            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });



    }


}