package com.example.preullum;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

import java.util.List;
import java.util.Locale;

public class PreuAdapter extends ArrayAdapter<PreuHora> {

    private double minimo;
    private double maximo;

    public PreuAdapter(Context context, List<PreuHora> preus) {
        super(context, 0, preus);
    }

    public void calcularRango() {
        if (getCount() == 0) {
            return;
        }
        minimo = getItem(0).getPrecio();
        maximo = getItem(0).getPrecio();
        for (int i = 1; i < getCount(); i++) {
            double p = getItem(i).getPrecio();
            minimo = Math.min(minimo, p);
            maximo = Math.max(maximo, p);
        }
    }

    @Override
    public void notifyDataSetChanged() {
        calcularRango();
        super.notifyDataSetChanged();
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_fila, parent, false);
        }

        PreuHora p = getItem(position);

        TextView franja = convertView.findViewById(R.id.franja);
        TextView precio = convertView.findViewById(R.id.precio);

        franja.setText(p.getFranja());
        precio.setText(String.format(Locale.getDefault(), "%.4f €/kWh", p.getPrecioKwh()));

        precio.setTextColor(ContextCompat.getColor(getContext(), R.color.barato));

        return convertView;
    }
}