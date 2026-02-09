package com.example.listycity;

import android.app.AlertDialog;
import android.app.Dialog;
import android.os.Bundle;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

public class AddEditCityFragment extends DialogFragment {

    public interface OnCityConfirmedListener {
        void onCityConfirmed(@Nullable City cityToEdit, String name, String province);
    }

    private static final String ARG_CITY = "city";

    public static AddEditCityFragment newInstance(@Nullable City city) {
        AddEditCityFragment frag = new AddEditCityFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_CITY, city); // City implements Serializable
        frag.setArguments(args);
        return frag;
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        City cityToEdit = null;
        if (getArguments() != null) {
            cityToEdit = (City) getArguments().getSerializable(ARG_CITY);
        }

        EditText nameInput = new EditText(getContext());
        nameInput.setHint("City name");

        EditText provinceInput = new EditText(getContext());
        provinceInput.setHint("Province");

        // Simple vertical container
        android.widget.LinearLayout layout = new android.widget.LinearLayout(getContext());
        layout.setOrientation(android.widget.LinearLayout.VERTICAL);
        int pad = (int) (16 * getResources().getDisplayMetrics().density);
        layout.setPadding(pad, pad, pad, pad);
        layout.addView(nameInput);
        layout.addView(provinceInput);

        boolean editing = (cityToEdit != null);
        if (editing) {
            nameInput.setText(cityToEdit.getName());
            provinceInput.setText(cityToEdit.getProvince());
        }

        City finalCityToEdit = cityToEdit;

        return new AlertDialog.Builder(getContext())
                .setTitle(editing ? "EDIT CITY" : "ADD CITY")
                .setView(layout)
                .setPositiveButton("CONFIRM", (dialog, which) -> {
                    String name = nameInput.getText().toString().trim();
                    String province = provinceInput.getText().toString().trim();

                    OnCityConfirmedListener listener = (OnCityConfirmedListener) getActivity();
                    if (listener != null) {
                        listener.onCityConfirmed(finalCityToEdit, name, province);
                    }
                })
                .setNegativeButton("CANCEL", null)
                .create();
    }
}
