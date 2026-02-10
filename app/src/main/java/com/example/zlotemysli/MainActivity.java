package com.example.zlotemysli;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ArrayList<Mysl> mysli = new ArrayList<>();

    private RecyclerView recyclerView;
    private EditText myslInput;
    private Button dodajBtn;
    private MysliAdapter adapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        ArrayList<Integer> listaZdjec = new ArrayList<>();
        listaZdjec.add(R.drawable.kot);

        myslInput = findViewById(R.id.myslInput);
        dodajBtn = findViewById(R.id.dodajBtn);
        recyclerView = findViewById(R.id.recyclerView);

        mysli.add(new Mysl(R.drawable.kot, "opis"));


        adapter = new MysliAdapter(MainActivity.this, mysli);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        dodajBtn.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        mysli.add(new Mysl(listaZdjec.get(0), myslInput.getText().toString()));
                        Toast.makeText(MainActivity.this, mysli.size() + " ", Toast.LENGTH_SHORT).show();

                    }
                }
        );
    }


}