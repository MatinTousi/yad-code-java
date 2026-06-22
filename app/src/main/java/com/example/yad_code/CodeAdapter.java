package com.example.yad_code;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.yad_code.DBHelper;
import com.google.android.material.card.MaterialCardView;

import java.util.List;

public class CodeAdapter extends RecyclerView.Adapter<CodeAdapter.CodeViewHolder> {

    private List<CodeItem> codeList;

    private DBHelper dbHelper;
    private CodeFragment.OnCodeItemClickListener listener;

    public CodeAdapter(List<CodeItem> codeList, DBHelper dbHelper, CodeFragment.OnCodeItemClickListener listener) {
        this.codeList = codeList;
        this.dbHelper = dbHelper;
        this.listener = listener;
    }

    @NonNull
    @Override
    public CodeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_code, parent, false);
        return new CodeViewHolder(view);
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

    private GradientDrawable createSolid(String color) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(Color.parseColor(color));
        drawable.setCornerRadius(40f);
        return drawable;
    }

    @Override
    public void onBindViewHolder(@NonNull CodeViewHolder holder, int position) {
        CodeItem codeItem = codeList.get(position);

        holder.tvLanguageName.setText(codeItem.getTitle());

        boolean isDarkMode =
                (holder.itemView.getContext().getResources()
                        .getConfiguration().uiMode
                        & android.content.res.Configuration.UI_MODE_NIGHT_MASK)
                        == android.content.res.Configuration.UI_MODE_NIGHT_YES;
//        holder.tvLanguageName.setTextColor(
//                isDarkMode ? Color.WHITE : Color.BLACK
//        );
//        holder.card.setBackground(null);

        switch (codeItem.getLanguageName()) {

            case "PHP":
                holder.imgLanguage.setImageResource(R.drawable.phplogo);
                if (isDarkMode) {
                    holder.card.setCardBackgroundColor(
                            Color.parseColor("#2D2A4A"));
                    holder.tvLanguageName.setTextColor(Color.WHITE);
                } else {
//                    holder.itemView.setBackgroundColor(
//                            Color.parseColor("#F3F0FF"));
//                    holder.itemView.setBackgroundResource(
//                            R.drawable.php_card);
//                    holder.card.setCardBackgroundColor(Color.parseColor("#FFF3E0"));
                    holder.card.setBackground(
                            createSolid("#4F5D95")
                    );
                    holder.tvLanguageName.setTextColor(Color.WHITE);
                }
                break;

            case "Java":
                holder.imgLanguage.setImageResource(R.drawable.javalogo);

                if (isDarkMode) {
                    holder.card.setCardBackgroundColor(
                            Color.parseColor("#3B2A1D"));
                    holder.tvLanguageName.setTextColor(Color.WHITE);
                } else {
//                    holder.card.setCardBackgroundColor(
//                            Color.parseColor("#FFF3E0"));
                    holder.card.setBackground(
                            createSolid("#FFF3E0"));
                    holder.tvLanguageName.setTextColor(Color.BLACK);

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
//                    holder.card.setCardBackgroundColor(
//                            Color.parseColor("#3A1E4D"));
                    holder.card.setBackground(
                            createSolid("#3A1E4D"));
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
//                    holder.card.setCardBackgroundColor(
//                            Color.parseColor("#1A2F4D"));
                    holder.card.setBackground(
                            createSolid("#1A2F4D"));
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
                    holder.card.setCardBackgroundColor(
                            Color.parseColor("#1E1E1E"));
                } else {
                    holder.card.setCardBackgroundColor(
                            Color.WHITE);
                }
                break;
        }


        if (codeItem.isFavorite()) {
            holder.favoriteIcon.setImageResource(R.drawable.heart_filled);
        } else {
            holder.favoriteIcon.setImageResource(R.drawable.heart_empty);
        }

        holder.favoriteIcon.setOnClickListener(v -> {
            boolean newState = !codeItem.isFavorite();
            codeItem.setFavorite(newState);

            if (newState) {
                dbHelper.addFavorite(codeItem.getId());
                holder.favoriteIcon.setImageResource(R.drawable.heart_filled);
            } else {
                dbHelper.removeFavorite(codeItem.getId());
                holder.favoriteIcon.setImageResource(R.drawable.heart_empty);
            }
        });

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onCodeItemClick(codeItem);
            }
        });
    }

    @Override
    public int getItemCount() {
        return codeList != null ? codeList.size() : 0;
    }

    static class CodeViewHolder extends RecyclerView.ViewHolder {
        TextView tvLanguageName;
        ImageView favoriteIcon;
        ImageView imgLanguage;
        MaterialCardView card;

        public CodeViewHolder(@NonNull View itemView) {


            super(itemView);
            imgLanguage = itemView.findViewById(R.id.imglanguage);
            tvLanguageName = itemView.findViewById(R.id.tvLanguageName);
            favoriteIcon = itemView.findViewById(R.id.favoriteIcon);
            card = itemView.findViewById(R.id.cardLanguage);
        }
    }
}
