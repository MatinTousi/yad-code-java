package com.example.yad_code.ui.favorites;

import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.LayoutAnimationController;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.yad_code.CodeAdapter;
import com.example.yad_code.CodeFragment;
import com.example.yad_code.CodeItem;
import com.example.yad_code.DBHelper;
import com.example.yad_code.R;

import java.util.ArrayList;
import java.util.List;

public class FavoritesFragment extends Fragment {

    private RecyclerView recyclerViewFavorites;
    private CodeAdapter favoriteAdapter;
    private DBHelper dbHelper;
    private TextView tvEmptyFavorites;
    private List<CodeItem> favoriteCodeItemList;

    private CodeFragment.OnCodeItemClickListener clickListener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof CodeFragment.OnCodeItemClickListener) {
            clickListener = (CodeFragment.OnCodeItemClickListener) context;
        }
    }


    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        dbHelper = new DBHelper(getContext());
        favoriteCodeItemList = new ArrayList<>();
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_favorites, container, false);
        tvEmptyFavorites = root.findViewById(R.id.tvEmptyFavorites);
        recyclerViewFavorites = root.findViewById(R.id.recyclerViewFavorites);
        recyclerViewFavorites.setLayoutManager(new LinearLayoutManager(getContext()));

        loadFavoriteCodes();

        favoriteAdapter = new CodeAdapter(favoriteCodeItemList, dbHelper, clickListener);
        recyclerViewFavorites.setAdapter(favoriteAdapter);
        LayoutAnimationController controller =
                AnimationUtils.loadLayoutAnimation(
                        getContext(),
                        R.anim.layout_animation);
        recyclerViewFavorites.setLayoutAnimation(controller);
        recyclerViewFavorites.scheduleLayoutAnimation();

        return root;
    }

    private void loadFavoriteCodes() {
        favoriteCodeItemList.clear();
        Cursor cursor = dbHelper.getFavorites();

        if (cursor != null && cursor.moveToFirst()) {
            do {
                long id = cursor.getLong(cursor.getColumnIndexOrThrow("id"));
                String title = cursor.getString(cursor.getColumnIndexOrThrow("title"));
                String codeContent = cursor.getString(cursor.getColumnIndexOrThrow("code"));
                String description = cursor.getString(cursor.getColumnIndexOrThrow("description"));
                String languageName = cursor.getString(cursor.getColumnIndexOrThrow("languageName"));
                String outPut = cursor.getString(cursor.getColumnIndexOrThrow("outPut"));
//                int languageId = cursor.getInt(cursor.getColumnIndexOrThrow("languageId"));

                CodeItem item = new CodeItem(id, title, codeContent, description,outPut,languageName, true);
                favoriteCodeItemList.add(item);

            } while (cursor.moveToNext());
            cursor.close();
        }

        if (favoriteCodeItemList.isEmpty()) {
            tvEmptyFavorites.setVisibility(View.VISIBLE);
            recyclerViewFavorites.setVisibility(View.GONE);
        } else {
            tvEmptyFavorites.setVisibility(View.GONE);
            recyclerViewFavorites.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public void onResume() {
        super.onResume();

        loadFavoriteCodes();

        favoriteAdapter.notifyDataSetChanged();

        recyclerViewFavorites.scheduleLayoutAnimation();
    }


    @Override
    public void onDestroy() {
        super.onDestroy();
        if (dbHelper != null) {
            dbHelper.close();
        }
    }
}
