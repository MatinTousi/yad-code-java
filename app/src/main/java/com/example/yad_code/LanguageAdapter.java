package com.example.yad_code.adapter;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.yad_code.R;
import com.example.yad_code.data.Language;
import com.google.android.material.card.MaterialCardView;

import java.util.List;

public class LanguageAdapter extends RecyclerView.Adapter<LanguageAdapter.LanguageViewHolder> {

    private List<Language> languageList;


    public interface OnLanguageClickListener {
        void onLanguageClick(Language language);
    }
    private OnLanguageClickListener listener;


    private GradientDrawable createGradient(String color1, String color2) {

        GradientDrawable gradient = new GradientDrawable(
                GradientDrawable.Orientation.LEFT_RIGHT,
                new int[]{
                        Color.parseColor(color1),
                        Color.parseColor(color2)
                }
        );

        gradient.setCornerRadius(40f);

        return gradient;
    }
    public LanguageAdapter(List<Language> languageList, OnLanguageClickListener listener) {
        this.languageList = languageList;
        this.listener = listener;
    }

    public LanguageAdapter(List<Language> languageList) {
        this.languageList = languageList;
    }

    @NonNull
    @Override
    public LanguageViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_language, parent, false);
        return new LanguageViewHolder(view);

    }

    @Override
    public void onBindViewHolder(@NonNull LanguageViewHolder holder, int position) {

        Language language = languageList.get(position);
        holder.tvLanguageName.setText(language.getName());



        boolean isDarkMode =
                (holder.itemView.getContext().getResources()
                        .getConfiguration().uiMode
                        & android.content.res.Configuration.UI_MODE_NIGHT_MASK)
                        == android.content.res.Configuration.UI_MODE_NIGHT_YES;

        switch (language.getName()) {

            case "PHP":
                holder.imgLanguage.setImageResource(R.drawable.phplogo);

                if (isDarkMode) {
                    holder.card.setCardBackgroundColor(
                            Color.parseColor("#2D2A4A"));
                } else {
//                    holder.itemView.setBackgroundColor(
//                            Color.parseColor("#F3F0FF"));
//                    holder.itemView.setBackgroundResource(
//                            R.drawable.php_card);
                    holder.card.setCardBackgroundColor(Color.parseColor("#4F5D95"));
                    holder.tvLanguageName.setTextColor(Color.WHITE);
                }
                break;

            case "Java":
                holder.imgLanguage.setImageResource(R.drawable.javalogo);

                if (isDarkMode) {
                    holder.card.setCardBackgroundColor(
                            Color.parseColor("#3B2A1D"));
                } else {
                    holder.card.setCardBackgroundColor(
                            Color.parseColor("#FFF3E0"));
//                    holder.itemView.setBackgroundResource(
//                            R.drawable.java_card);
                }
                break;

            case "C#":
                holder.imgLanguage.setImageResource(R.drawable.csharplogo);

                if (isDarkMode) {
                    holder.card.setCardBackgroundColor(
                            Color.parseColor("#F3E5F5"));
                    holder.tvLanguageName.setTextColor(Color.BLACK);
                } else {
                    holder.card.setCardBackgroundColor(
                            Color.parseColor("#3A1E4D"));
                    holder.tvLanguageName.setTextColor(Color.WHITE);
                }
                break;


            case "C++":
                holder.imgLanguage.setImageResource(R.drawable.cpluspluslogo);

                if (isDarkMode) {
                    holder.card.setCardBackgroundColor(
                            Color.parseColor("#E8F0FE"));
                    holder.tvLanguageName.setTextColor(Color.BLACK);
                } else {
                    holder.card.setCardBackgroundColor(
                            Color.parseColor("#1A2F4D"));
                    holder.tvLanguageName.setTextColor(Color.WHITE);
                }
                break;


            case "JavaScript":
                holder.imgLanguage.setImageResource(R.drawable.jslogo);

                if (isDarkMode) {
                    holder.card.setCardBackgroundColor(
                            Color.parseColor("#FFFDE7"));
                    holder.tvLanguageName.setTextColor(Color.BLACK);
                } else {
//                    holder.card.setCardBackgroundColor(
//                            Color.parseColor("#4A4600"));

                    holder.card.setBackground(
                            createGradient(
                                    "#F7DF1E",
                                    "#C9B000"
                            )
                    );
                    holder.tvLanguageName.setTextColor(Color.BLACK);
//                    holder.itemView.setBackgroundResource(
//                            R.drawable.javascript_card);
                }
                break;


            case "Python":
                holder.imgLanguage.setImageResource(R.drawable.pythonlogo);

                if (isDarkMode) {
                    holder.card.setCardBackgroundColor(
                            Color.parseColor("#E3F2FD"));
                    holder.tvLanguageName.setTextColor(Color.BLACK);
                } else {
//                    holder.card.setCardBackgroundColor(
//                            Color.parseColor("#1A3A52"));
                    holder.card.setBackground(
                            createGradient(
                                    "#3776AB",
                                    "#FFD43B"
                            )
                    );
                    holder.tvLanguageName.setTextColor(Color.WHITE);
//                    holder.itemView.setBackgroundResource(
//                            R.drawable.python_card);
                }
                break;

            default:
                holder.imgLanguage.setImageResource(R.drawable.programminglogo);

                if (isDarkMode) {
                    holder.card.setBackgroundColor(
                            Color.parseColor("#1E1E1E"));
                } else {
                    holder.card.setBackgroundColor(
                            Color.WHITE);
                }
                break;
        }

        holder.itemView.setOnClickListener(v -> {
            if (listener != null)
                listener.onLanguageClick(language);
        });
    }
    @Override
    public int getItemCount() {
        return languageList.size();
    }

    static class LanguageViewHolder extends RecyclerView.ViewHolder {
        TextView tvLanguageName;
        ImageView imgLanguage;

        MaterialCardView card;

        public LanguageViewHolder(@NonNull View itemView) {
            super(itemView);

            tvLanguageName = itemView.findViewById(R.id.tvLanguageName);
            imgLanguage = itemView.findViewById(R.id.imglanguage);
            card = itemView.findViewById(R.id.cardLanguage);
        }


    }
}
