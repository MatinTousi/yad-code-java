package com.example.yad_code;

import android.database.Cursor;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.LayoutAnimationController;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;


public class CategoryFragment extends Fragment {

    private static final String ARG_LANGUAGE_ID = "LANGUAGE_ID";

    private long languageId;
    private String languageName;
    private DBHelper dbHelper;
    private RecyclerView recyclerCategories;

    public static CategoryFragment newInstance(long languageId, String languageName) {
        CategoryFragment fragment = new CategoryFragment();
        Bundle args = new Bundle();
        args.putLong(ARG_LANGUAGE_ID, languageId);
        args.putString("LANGUAGE_NAME", languageName);

        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if (getArguments() != null) {
            languageId = getArguments().getLong(ARG_LANGUAGE_ID);
            languageName = getArguments().getString("LANGUAGE_NAME");
        }

        dbHelper = new DBHelper(requireContext());
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_category, container, false);

        recyclerCategories = view.findViewById(R.id.recyclerCategories);
        recyclerCategories.setLayoutManager(new LinearLayoutManager(getContext()));

        // 1) گرفتن categoryها بر اساس زبان
        Cursor cursor = dbHelper.getCategoriesByLanguage(languageId);

        List<Category> categories = new ArrayList<>();
        if (cursor != null && cursor.moveToFirst()) {

            int idColumn = cursor.getColumnIndexOrThrow("id");
            int nameColumn = cursor.getColumnIndexOrThrow("name");
            int languageIdColumn = cursor.getColumnIndexOrThrow("language_id");

            do {
                long id = cursor.getLong(idColumn);
                String name = cursor.getString(nameColumn);
                long langId = cursor.getLong(languageIdColumn);

                categories.add(new Category(id, name, langId));
            } while (cursor.moveToNext());
        }
        if (cursor != null) {
            cursor.close();
        }

        CategoryAdapter adapter = new CategoryAdapter(categories, languageName, category -> {
            CodeFragment codeFragment = CodeFragment.newInstance(category.getId());

            requireActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, codeFragment)
                    .addToBackStack(null)
                    .commit();
        });

        recyclerCategories.setAdapter(adapter);
        LayoutAnimationController controller =
                AnimationUtils.loadLayoutAnimation(
                        getContext(),
                        R.anim.layout_animation);

        recyclerCategories.setLayoutAnimation(controller);
        recyclerCategories.scheduleLayoutAnimation();

        return view;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (dbHelper != null) {
            dbHelper.close();
        }
    }
}
