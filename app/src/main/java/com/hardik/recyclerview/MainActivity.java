package com.hardik.recyclerview;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    MyAdapter adapter;
    List<MyModel> list;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        list = new ArrayList<>();

        list.add(new MyModel("Android", "Mobile App Development"));
        list.add(new MyModel("Android", "Mobile App Development"));
        list.add(new MyModel("Android", "Mobile App Development"));
        list.add(new MyModel("Java", "Object Oriented Programming"));
        list.add(new MyModel("Java", "Object Oriented Programming"));
        list.add(new MyModel("Java", "Object Oriented Programming"));
        list.add(new MyModel("Python", "Data Science Language"));
        list.add(new MyModel("Python", "Data Science Language"));
        list.add(new MyModel("Python", "Data Science Language"));
        list.add(new MyModel("Kotlin", "Modern Android Language"));
        list.add(new MyModel("Kotlin", "Modern Android Language"));
        list.add(new MyModel("Kotlin", "Modern Android Language"));
        list.add(new MyModel("Kotlin", "Modern Android Language"));
        list.add(new MyModel("Kotlin", "Modern Android Language"));
        list.add(new MyModel("Kotlin", "Modern Android Language"));
        list.add(new MyModel("Kotlin", "Modern Android Language"));
        list.add(new MyModel("Kotlin", "Modern Android Language"));
        list.add(new MyModel("Kotlin", "Modern Android Language"));
        list.add(new MyModel("Kotlin", "Modern Android Language"));


        adapter = new MyAdapter(list);
        recyclerView.setAdapter(adapter);
    }
}
