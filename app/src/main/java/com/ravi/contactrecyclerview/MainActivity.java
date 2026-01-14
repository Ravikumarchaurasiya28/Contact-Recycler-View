package com.ravi.contactrecyclerview;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class MainActivity extends AppCompatActivity {
    Contact c1 = new Contact(1, "Ravi", "+91 9876543210");
    Contact c2 = new Contact(2, "Aryan", "+91 9876543211");
    Contact c3 = new Contact(3, "Ram", "+91 9876543212");
    Contact c4 = new Contact(4, "Ramu", "+91 9876543213");
    Contact c5 = new Contact(5, "Rahul", "+919876543214");
    Contact c6 = new Contact(6, "Niraj", "+91 9876543215");
    Contact c7 = new Contact(7, "Sachin", "+91 9876543216");
    Contact c8 = new Contact(8, "Awadh", "+91 9876543217");

    RecyclerView recyclerView;
    Contact[] contacts = {c1, c2, c3, c4, c5, c6, c7, c8};
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        CustomAdapter ca = new CustomAdapter(contacts);
        recyclerView.setAdapter(ca);
        recyclerView.addItemDecoration(new DividerItemDecoration(this, DividerItemDecoration.VERTICAL));
    }
}