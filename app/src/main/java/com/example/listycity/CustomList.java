package com.example.listycity;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;

import java.util.ArrayList;

public class CustomList extends ArrayAdapter<City> {

    private final Activity context;
    private final ArrayList<City> cities;

    public CustomList(Activity context, ArrayList<City> cities) {
        super(context, 0, cities);
        this.context = context;
        this.cities = cities;
    }

    @NonNull
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View view = convertView;

        if (view == null) {
            LayoutInflater inflater = context.getLayoutInflater();
            view = inflater.inflate(R.layout.city_item, parent, false);
        }

        City city = cities.get(position);

        TextView name = view.findViewById(R.id.city_name);
        TextView province = view.findViewById(R.id.city_province);

        name.setText(city.getName());
        province.setText(city.getProvince());

        return view;
    }
}
