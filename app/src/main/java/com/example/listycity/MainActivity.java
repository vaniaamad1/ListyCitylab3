package com.example.listycity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity implements AddEditCityFragment.OnCityConfirmedListener {

    ListView cityList;
    Button addCityButton;
    Button deleteCityButton;

    ArrayList<City> dataList;
    CustomList cityAdapter;

    int selectedIndex = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cityList = findViewById(R.id.cityList);
        addCityButton = findViewById(R.id.btn_add_city);
        deleteCityButton = findViewById(R.id.btn_delete_city);

        dataList = new ArrayList<>();
        dataList.add(new City("Edmonton", "AB"));
        dataList.add(new City("Vancouver", "BC"));
        dataList.add(new City("Toronto", "ON"));

        cityAdapter = new CustomList(this, dataList);
        cityList.setAdapter(cityAdapter);

        // Tap city -> EDIT (this is the Lab 3 participation exercise)
        cityList.setOnItemClickListener((parent, view, position, id) -> {
            selectedIndex = position;
            City clicked = dataList.get(position);

            AddEditCityFragment.newInstance(clicked)
                    .show(getSupportFragmentManager(), "EDIT_CITY");
        });

        // ADD CITY -> open fragment with null
        addCityButton.setOnClickListener(v ->
                AddEditCityFragment.newInstance(null)
                        .show(getSupportFragmentManager(), "ADD_CITY")
        );

        // DELETE CITY -> delete selected (or last tapped)
        deleteCityButton.setOnClickListener(v -> {
            if (selectedIndex < 0 || selectedIndex >= dataList.size()) {
                Toast.makeText(this, "Tap a city first", Toast.LENGTH_SHORT).show();
                return;
            }
            dataList.remove(selectedIndex);
            cityAdapter.notifyDataSetChanged();
            selectedIndex = -1;
        });
    }

    // Called when user hits CONFIRM in fragment
    @Override
    public void onCityConfirmed(City cityToEdit, String name, String province) {
        if (name.isEmpty()) {
            Toast.makeText(this, "Name can't be empty", Toast.LENGTH_SHORT).show();
            return;
        }
        if (province.isEmpty()) province = ""; // allow blank if you want

        if (cityToEdit == null) {
            // ADD
            dataList.add(new City(name, province));
        } else {
            // EDIT (Hint #1 setters)
            cityToEdit.setName(name);
            cityToEdit.setProvince(province);
        }

        cityAdapter.notifyDataSetChanged();
    }
}
