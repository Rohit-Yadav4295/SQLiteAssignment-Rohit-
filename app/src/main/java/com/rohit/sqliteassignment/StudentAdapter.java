package com.rohit.sqliteassignment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class StudentAdapter extends RecyclerView.Adapter<StudentAdapter.Holder> {

    interface ClickListener {
        void onClick(StudentModel s);
        void onDelete(StudentModel s);
    }

    ArrayList<StudentModel> list;
    ClickListener listener;

    public StudentAdapter(ArrayList<StudentModel> list, ClickListener listener) {
        this.list = list;
        this.listener = listener;
    }

    @Override
    public Holder onCreateViewHolder(ViewGroup p, int v) {
        return new Holder(LayoutInflater.from(p.getContext())
                .inflate(R.layout.row_student, p, false));
    }

    @Override
    public void onBindViewHolder(Holder h, int i) {
        StudentModel s = list.get(i);
        h.name.setText(s.name + " (" + s.code + ")");
        h.program.setText(s.program + " - " + s.semester);
        h.email.setText(s.email);

        h.itemView.setOnClickListener(v -> listener.onClick(s));
        h.btnDelete.setOnClickListener(v -> listener.onDelete(s));
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class Holder extends RecyclerView.ViewHolder {
        TextView name, program, email;
        Button btnDelete;

        Holder(View v) {
            super(v);
            name = v.findViewById(R.id.txtName);
            program = v.findViewById(R.id.txtProgram);
            email = v.findViewById(R.id.txtEmail);
            btnDelete = v.findViewById(R.id.btnDelete);
        }
    }
}