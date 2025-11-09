package com.vieir4ndo.cambiocalc.adapters;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.vieir4ndo.cambiocalc.R;
import com.vieir4ndo.cambiocalc.models.Cambio;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class HistoricoAdapter extends RecyclerView.Adapter<HistoricoAdapter.HistoricoViewHolder> {

    private final List<Cambio> cambioList;
    private final SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.getDefault());

    public HistoricoAdapter(List<Cambio> cambioList) {
        this.cambioList = cambioList;
    }

    @NonNull
    @Override
    public HistoricoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_cambio_historico, parent, false);
        return new HistoricoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HistoricoViewHolder holder, int position) {
        Cambio cambio = cambioList.get(position);

        holder.textViewCotacao.setText("1 " + cambio.getFromCurrency() + " = " + cambio.getRate() + " " + cambio.getToCurrency());
        holder.textViewTimestamp.setText(dateFormat.format(cambio.getDate()));

        switch (cambio.getFromCurrency()) {
            case "USD":
                holder.imgFlag.setImageResource(R.drawable.ic_flag_us);
                break;
            case "EUR":
                holder.imgFlag.setImageResource(R.drawable.ic_flag_eu);
                break;
            case "BRL":
                holder.imgFlag.setImageResource(R.drawable.ic_flag_br);
                break;
            case "GBP":
                holder.imgFlag.setImageResource(R.drawable.ic_flag_gb);
                break;
        }

        holder.viewVariation.setBackgroundColor(cambio.getVariation() >= 0 ? Color.parseColor("#4CAF50") : Color.parseColor("#F44336"));
    }


    @Override
    public int getItemCount() {
        return cambioList.size();
    }

    static class HistoricoViewHolder extends RecyclerView.ViewHolder {
        private final TextView textViewCotacao;
        private final TextView textViewTimestamp;
        private final View viewVariation;
        private final ImageView imgFlag;
        private final SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.getDefault());

        public HistoricoViewHolder(@NonNull View itemView) {
            super(itemView);
            textViewCotacao = itemView.findViewById(R.id.txt_title);
            textViewTimestamp = itemView.findViewById(R.id.txt_date);
            viewVariation = itemView.findViewById(R.id.view_variation);
            imgFlag = itemView.findViewById(R.id.img_flag);
        }

        public void bind(Cambio cambio) {
            String cotacao = "1 " + cambio.getFromCurrency() + " = " + cambio.getRate() + " " + cambio.getToCurrency();
            textViewCotacao.setText(cotacao);

            Date date = new Date(cambio.getDate());
            textViewTimestamp.setText(dateFormat.format(date));
        }
    }
}
