package com.example.fooddelivery.myproject.Adapter;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.fooddelivery.R;

import com.example.fooddelivery.myproject.Activity.ShowDetailActivity;
import com.example.fooddelivery.myproject.Domain.FoodDomain;

import java.util.ArrayList;

public class RecommendedAdapter extends RecyclerView.Adapter<RecommendedAdapter.ViewHolder> {
    ArrayList<FoodDomain> RecommendedDomain;

    public RecommendedAdapter(ArrayList<FoodDomain> RecommendedDomain) {
        this.RecommendedDomain = RecommendedDomain;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.viewholder_recommended, parent , false);

        return new ViewHolder(inflate);

    }
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, @SuppressLint("RecyclerView") int position) {
        holder.title.setText(RecommendedDomain.get(position).getTitle());

        int drawableResourceId= holder.itemView.getResources()
                .getIdentifier(RecommendedDomain.get(position).getPic(),"drawable",
                        holder.itemView.getContext().getPackageName());

        Glide.with(holder.itemView.getContext())
                .load(drawableResourceId)
                .into(holder.Pic);

        holder.addon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(holder.itemView.getContext(), ShowDetailActivity.class);
                intent.putExtra("Object",RecommendedDomain.get(position));
                holder.itemView.getContext().startActivity(intent);
            }
        });

    }
    public int getItemCount(){return RecommendedDomain.size();}
    public static class ViewHolder extends RecyclerView.ViewHolder{
        TextView title,fee;
        ImageView Pic;
        ImageView addon;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            title =itemView.findViewById(R.id.Title);
            fee=itemView.findViewById(R.id.fee);
            Pic=itemView.findViewById(R.id.Pic);
            addon =itemView.findViewById(R.id.addbtn);
        }
    }
}