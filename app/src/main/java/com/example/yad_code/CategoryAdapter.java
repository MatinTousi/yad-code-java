package com.example.yad_code;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.yad_code.Category;
import com.google.android.material.card.MaterialCardView;

import java.util.List;

public class CategoryAdapter extends RecyclerView.Adapter<CategoryAdapter.VH> {

    public interface OnCategoryClickListener {
        void onClick(Category category);
    }

    private final List<Category> categories;
    private final OnCategoryClickListener listener;
    private String languageName;

    public CategoryAdapter(List<Category> categories, String languageName, OnCategoryClickListener listener) {
        this.categories = categories;
        this.listener = listener;
        this.languageName = languageName;
    }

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

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_language, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        Category category = categories.get(position);
        holder.title.setText(category.getName());

        boolean isDarkMode =
                (holder.itemView.getContext().getResources()
                        .getConfiguration().uiMode
                        & android.content.res.Configuration.UI_MODE_NIGHT_MASK)
                        == android.content.res.Configuration.UI_MODE_NIGHT_YES;

        holder.itemView.setOnClickListener(view -> {
            if (listener != null) listener.onClick(category);
        });


        switch (languageName) {

            case "PHP":


                if (isDarkMode) {
                    holder.card.setCardBackgroundColor(
                            Color.parseColor("#2D2A4A"));
                } else {
//                    holder.itemView.setBackgroundColor(
//                            Color.parseColor("#F3F0FF"));
//                    holder.itemView.setBackgroundResource(
//                            R.drawable.php_card);
                    holder.card.setCardBackgroundColor(Color.parseColor("#4F5D95"));
                    holder.title.setTextColor(Color.WHITE);
                }
                break;

            case "Java":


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


                if (isDarkMode) {
                    holder.card.setCardBackgroundColor(
                            Color.parseColor("#F3E5F5"));
                    holder.title.setTextColor(Color.BLACK);
                } else {
                    holder.card.setCardBackgroundColor(
                            Color.parseColor("#3A1E4D"));
                    holder.title.setTextColor(Color.WHITE);
                }
                break;


            case "C++":


                if (isDarkMode) {
                    holder.card.setCardBackgroundColor(
                            Color.parseColor("#E8F0FE"));
                    holder.title.setTextColor(Color.BLACK);
                } else {
                    holder.card.setCardBackgroundColor(
                            Color.parseColor("#1A2F4D"));
                    holder.title.setTextColor(Color.WHITE);
                }
                break;


            case "JavaScript":


                if (isDarkMode) {
                    holder.card.setCardBackgroundColor(
                            Color.parseColor("#FFFDE7"));
                    holder.title.setTextColor(Color.BLACK);
                } else {
//                    holder.card.setCardBackgroundColor(
//                            Color.parseColor("#4A4600"));

                    holder.card.setBackground(
                            createGradient(
                                    "#F7DF1E",
                                    "#C9B000"
                            )
                    );
                    holder.title.setTextColor(Color.BLACK);
//                    holder.itemView.setBackgroundResource(
//                            R.drawable.javascript_card);
                }
                break;


            case "Python":


                if (isDarkMode) {
                    holder.card.setCardBackgroundColor(
                            Color.parseColor("#E3F2FD"));
                    holder.title.setTextColor(Color.BLACK);
                } else {
//                    holder.card.setCardBackgroundColor(
//                            Color.parseColor("#1A3A52"));
                    holder.card.setBackground(
                            createGradient(
                                    "#3776AB",
                                    "#FFD43B"
                            )
                    );
                    holder.title.setTextColor(Color.WHITE);
//                    holder.itemView.setBackgroundResource(
//                            R.drawable.python_card);
                }
                break;

            default:


                if (isDarkMode) {
                    holder.card.setBackgroundColor(
                            Color.parseColor("#1E1E1E"));
                } else {
                    holder.card.setBackgroundColor(
                            Color.WHITE);
                }
                break;
        }


    }

    @Override
    public int getItemCount() {
        return categories != null ? categories.size() : 0;
    }

    static class VH extends RecyclerView.ViewHolder {
        TextView title;
        MaterialCardView card;

        VH(@NonNull View itemView) {
            super(itemView);

            title = itemView.findViewById(R.id.tvLanguageName);
            card = itemView.findViewById(R.id.cardLanguage);

        }
    }
}
