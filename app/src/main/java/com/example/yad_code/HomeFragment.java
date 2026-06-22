package com.example.yad_code;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.LayoutAnimationController;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.yad_code.DBHelper;
import com.example.yad_code.adapter.LanguageAdapter;
import com.example.yad_code.data.Language;

import java.util.List;

public class HomeFragment extends Fragment {

    private RecyclerView recyclerLanguages;
    private DBHelper dbHelper;

    public HomeFragment() {

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_home, container, false);

        recyclerLanguages = view.findViewById(R.id.recyclerLanguages);
        recyclerLanguages.setLayoutManager(new LinearLayoutManager(getContext()));

        dbHelper = new DBHelper(getContext());

        List<Language> languages = dbHelper.getAllLanguages();


        LanguageAdapter adapter = new LanguageAdapter(languages, language -> {




            CategoryFragment categoryFragment = new CategoryFragment();
            Bundle args = new Bundle();
            args.putLong("LANGUAGE_ID", language.getId());
            args.putString("LANGUAGE_NAME", language.getName());
            categoryFragment.setArguments(args);


            requireActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, categoryFragment)
                    .addToBackStack(null)
                    .commit();
        });

        recyclerLanguages.setAdapter(adapter);

        LayoutAnimationController controller =
                AnimationUtils.loadLayoutAnimation(
                        getContext(),
                        R.anim.layout_animation);

        recyclerLanguages.setLayoutAnimation(controller);
        recyclerLanguages.scheduleLayoutAnimation();

        return view;
    }
}
