package com.example.lab10;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import java.util.List;
import com.example.lab10.model.Toy;

public class MyAdapter extends RecyclerView.Adapter<MyAdapter.ViewHolder> {
    private List<Toy> values;
    private Context context;

    public MyAdapter(List<Toy> values, Context context) {
        this.values = values;
        this.context = context;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public ImageView imgView;
        public TextView txtHeader;
        public TextView txtFooter;
        public View layout;

        public ViewHolder(View v) {
            super(v);
            layout = v;
            imgView = v.findViewById(R.id.imgView);
            txtHeader = v.findViewById(R.id.txtHeader);
            txtFooter = v.findViewById(R.id.txtFooter);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        View v = inflater.inflate(R.layout.row_layout, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        final Toy toy = values.get(position);
        holder.txtHeader.setText(toy.getToyName());
        String footerText = String.format("%d บาท\n%s", toy.getToyPrice(), toy.getToyType());
        holder.txtFooter.setText(footerText);

        android.util.Log.d("MyAdapter", "Loading image: " + toy.getToyImage());
        Glide.with(context)
                .load(toy.getToyImage())
                .placeholder(R.drawable.ic_launcher_background) // แสดงตอนกำลังโหลด
                .error(R.drawable.ic_launcher_foreground)       // แสดงถ้าโหลดไม่ได้
                .into(holder.imgView);

        holder.imgView.setOnClickListener(v -> {
            Toast.makeText(context, toy.getToyName(), Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() {
        return values.size();
    }
}