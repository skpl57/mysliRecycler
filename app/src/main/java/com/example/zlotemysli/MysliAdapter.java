package com.example.zlotemysli;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MysliAdapter extends RecyclerView.Adapter<MysliAdapter.MyslViewHolder> {

    private ArrayList<Mysl> mysli;
    private LayoutInflater inflater;

    public MysliAdapter(Context context, ArrayList<Mysl> mysli){
        this.mysli = mysli;
        inflater =  LayoutInflater.from(context);
    }

    @NonNull
    @Override
    public MyslViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = inflater.inflate(R.layout.mysl_layout, parent, false);
        return new MyslViewHolder(itemView, this);
    }

    @Override
    public void onBindViewHolder(@NonNull MyslViewHolder holder, int position) {

    }

    @Override
    public int getItemCount() { return mysli.size(); }

    public class MyslViewHolder extends RecyclerView.ViewHolder {
        MysliAdapter mysliAdapter;
        ImageView zdjecie;
        TextView text;
        public MyslViewHolder(@NonNull View itemView, MysliAdapter adapter) {
            super(itemView);
            mysliAdapter = adapter;
            zdjecie = itemView.findViewById(R.id.zdjecie);
            text = itemView.findViewById(R.id.text);
        }
    }
}
