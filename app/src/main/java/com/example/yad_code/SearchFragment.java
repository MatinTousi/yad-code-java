package com.example.yad_code;

import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SearchView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;


/**
 * A simple {@link Fragment} subclass.
 * Use the {@link SearchFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class SearchFragment extends Fragment {
    private SearchView searchView;
    private RecyclerView recyclerView;
    private CodeAdapter adapter;
    private List<CodeItem> codeList;
    private DBHelper dbHelper;
    private TextView tvEmpty;
    private CodeFragment.OnCodeItemClickListener clickListener;


    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    private String mParam1;
    private String mParam2;

    public SearchFragment() {
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment SearchFragment.
     */
    public static SearchFragment newInstance(String param1, String param2) {
        SearchFragment fragment = new SearchFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);

        if (context instanceof CodeFragment.OnCodeItemClickListener) {
            clickListener = (CodeFragment.OnCodeItemClickListener) context;
        }
    }
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_search, container, false);
        searchView = root.findViewById(R.id.searchView);
        recyclerView = root.findViewById(R.id.recyclerSearch);

        dbHelper = new DBHelper(getContext());

        codeList = new ArrayList<>();

        adapter = new CodeAdapter(codeList, dbHelper, clickListener);

        recyclerView.setLayoutManager(
                new LinearLayoutManager(getContext()));

        recyclerView.setAdapter(adapter);

        tvEmpty = root.findViewById(R.id.tvEmpty);

        searchView.setOnQueryTextListener(
                new SearchView.OnQueryTextListener() {

                    @Override
                    public boolean onQueryTextSubmit(String query) {
                        search(query);
                        return true;
                    }

                    @Override
                    public boolean onQueryTextChange(String newText) {
                        search(newText);
                        return true;
                    }
                });
        return root;

    }
    private void search(String keyword) {

        codeList.clear();

        Cursor cursor = dbHelper.searchCodes(keyword);


        if(cursor != null && cursor.moveToFirst()) {

            do {

                long id = cursor.getLong(
                        cursor.getColumnIndexOrThrow("id"));

                String title = cursor.getString(
                        cursor.getColumnIndexOrThrow("title"));

                String code = cursor.getString(
                        cursor.getColumnIndexOrThrow("code"));

                String description = cursor.getString(
                        cursor.getColumnIndexOrThrow("description"));

                String languageName = cursor.getString(
                        cursor.getColumnIndexOrThrow("languageName"));

                String outPut = cursor.getString(
                        cursor.getColumnIndexOrThrow("outPut"));

                boolean isFav = dbHelper.isFavorite(id);

                codeList.add(
                        new CodeItem(
                                id,
                                title,
                                code,
                                description,
                                outPut,
                                languageName,
                                isFav
                        )
                );

            } while(cursor.moveToNext());

            cursor.close();
        }

        adapter.notifyDataSetChanged();

        if(codeList.isEmpty()) {
            tvEmpty.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
        } else {
            tvEmpty.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);
        }

    }


}