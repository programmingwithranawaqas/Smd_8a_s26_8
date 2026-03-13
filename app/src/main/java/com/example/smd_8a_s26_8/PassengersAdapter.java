package com.example.smd_8a_s26_8;

import android.animation.RectEvaluator;
import android.content.Context;
import android.media.Image;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class PassengersAdapter extends RecyclerView.Adapter<PassengersAdapter.PassengerViewHolder> {

    Context context;
    ArrayList<Passenger> passengers;

    public PassengersAdapter(Context context, ArrayList<Passenger> passengers)
    {
        this.context = context;
        this.passengers = passengers;
    }

    @NonNull
    @Override
    public PassengerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.single_passenger_item_design, parent, false);
        return new PassengerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PassengerViewHolder holder, int position) {
        Passenger passenger = passengers.get(position);
        holder.tvPhone.setText(passenger.getPhone());
        holder.tvName.setText(passenger.getName());
        String preference = passenger.getPreference();
        if(preference.equals("bus"))
        {
            holder.ivPref.setImageDrawable(context.getResources().getDrawable(R.drawable.bus_icon, null));
        }
        else if(preference.equals("train"))
        {
            holder.ivPref.setImageDrawable(context.getResources().getDrawable(R.drawable.train_icon, null));
        }
        else if(preference.equals("plane"))
        {
            holder.ivPref.setImageDrawable(context.getResources().getDrawable(R.drawable.plane_icon, null));
        }

        holder.itemView.setOnClickListener((v)->{
            String name = passenger.getName();
            passengers.remove(passenger);
            notifyItemRemoved(position);
            Toast.makeText(context, name+" removed successfully", Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() {
        return passengers.size();
    }

    public class PassengerViewHolder extends RecyclerView.ViewHolder
    {
        TextView tvName, tvPhone;
        ImageView ivPref;
        public PassengerViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvName);
            tvPhone = itemView.findViewById(R.id.tvPhone);
            ivPref = itemView.findViewById(R.id.ivPref);
        }
    }
}
