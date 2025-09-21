package com.example.lab10;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
import com.example.lab10.model.Toy;

public class MainActivity extends AppCompatActivity {
    RecyclerView recyclerView;
    MyAdapter myAdapter;
    List<Toy> toy = new ArrayList<>();


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        toy.add(new Toy(
                1,
                "ดินน้ำมันเบา",
                "https://img.wongnai.com/p/1920x0/2025/08/16/16ebaaafabad4581ab2e3a3c95bfe13c.jpg",
                92,
                "เหมาะกับอายุ : 3 ปีขึ้นไป"

        ));
        toy.add(new Toy(
                2,
                "หนังสือเพลง",
                "https://img.wongnai.com/p/1920x0/2025/08/16/990aebe200774e4e8f6ceda299f808da.jpg",
                799,
                "เหมาะกับอายุ : 3 ปีขึ้นไป"

        ));
        toy.add(new Toy(
                3,
                "บล็อคไม้",
                "https://img.wongnai.com/p/1920x0/2025/08/16/fed953a6a70f43d191a76da9ba67ca5a.jpg",
                592,
                "เหมาะกับอายุ : 1 ปีขึ้นไป"

        ));
        toy.add(new Toy(
                4,
                "หยอดสีลงในอ่างวน",
                "https://img.wongnai.com/p/1920x0/2025/08/16/dedac219f2894744bc451c988899b33e.jpg",
                439,
                "เหมาะกับอายุ : 3 ปีขึ้นไป"

        ));
        toy.add(new Toy(
                5,
                "โต๊ะกิจกรรม",
                "https://img.wongnai.com/p/1920x0/2025/08/16/3dedd9e14f644e28aec614c6d7926661.jpg",
                990,
                "เหมาะกับอายุ : 6 เดือน - 3 ปี"

        ));
        toy.add(new Toy(
                6,
                "กล่องรูปบ้าน",
                "https://img.wongnai.com/p/1920x0/2025/08/16/d7ee89b66fbf443ea720abf208062fd7.jpg",
                590,
                "เหมาะกับอายุ : 18 เดือนขึ้นไป"

        ));
        toy.add(new Toy(
                7,
                "สไลเดอร์ชิงช้า",
                "https://img.wongnai.com/p/1920x0/2025/08/16/30edde1eabca4224a1c8d312cfd97ab4.jpg",
                900,
                "เหมาะกับอายุ : 3 ปีขึ้นไป"

        ));
        toy.add(new Toy(
                8,
                "เมจิคแซนด์อียิปต์",
                "https://img.wongnai.com/p/1920x0/2025/08/16/e4b274da310b4d149601c2955cc09bf2.jpg",
                592,
                "เหมาะกับอายุ : 3 ปีขึ้นไป"
        ));
        toy.add(new Toy(
                9,
                "ระนาดเหล็กเด็กเล่น",
                "https://img.th.my-best.com/section_component/sub_contents/f29a7876357c28239af2ecd8d5abd353.jpeg?ixlib=rails-4.3.1&q=70&lossless=0&w=690&fit=max&s=cb10f3afec2ce5e10e50de0d6e8a9bf8",
                450,
                "เหมาะกับอายุ : 7 - 9 เดือนปีขึ้นไป"
        ));



        recyclerView = findViewById(R.id.recyclerView);
        if (recyclerView == null) {
            throw new IllegalStateException("RecyclerView not found");
        }

        myAdapter = new MyAdapter(toy, this);
        recyclerView.setAdapter(myAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
    }
}

