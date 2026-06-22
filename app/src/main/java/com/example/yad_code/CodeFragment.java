package com.example.yad_code;

import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.LayoutAnimationController;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.yad_code.CodeAdapter;
import com.example.yad_code.CodeItem;
import com.example.yad_code.DBHelper;
import com.example.yad_code.R;

import java.util.ArrayList;
import java.util.List;

public class CodeFragment extends Fragment {
    private static final String ARG_CATEGORY_ID = "CATEGORY_ID";


    public static CodeFragment newInstance(long categoryId) {
        CodeFragment fragment = new CodeFragment();
        Bundle args = new Bundle();
        args.putLong(ARG_CATEGORY_ID, categoryId);
        fragment.setArguments(args);
        return fragment;
    }
    private RecyclerView recyclerViewCodes;
    private CodeAdapter codeAdapter;
    private DBHelper dbHelper;
    private List<CodeItem> codeItemList;


    public interface OnCodeItemClickListener {
        void onCodeItemClick(CodeItem codeItem);
    }

    private OnCodeItemClickListener clickListener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);

        if (context instanceof OnCodeItemClickListener) {
            clickListener = (OnCodeItemClickListener) context;
        } else {
            throw new RuntimeException(context.toString()
                    + " must implement OnCodeItemClickListener");
        }
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        dbHelper = new DBHelper(getContext());
        codeItemList = new ArrayList<>();
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_code, container, false);

        recyclerViewCodes = root.findViewById(R.id.recyclerCodes);
        recyclerViewCodes.setLayoutManager(new LinearLayoutManager(getContext()));

        // بارگذاری کدها از دیتابیس
        loadCodes();

        // ساخت و تنظیم Adapter
        codeAdapter = new CodeAdapter(codeItemList, dbHelper, clickListener);
        recyclerViewCodes.setAdapter(codeAdapter);
        recyclerViewCodes.setAdapter(codeAdapter);
        LayoutAnimationController controller =
                AnimationUtils.loadLayoutAnimation(
                        getContext(),
                        R.anim.layout_animation);
        recyclerViewCodes.setLayoutAnimation(controller);
        recyclerViewCodes.scheduleLayoutAnimation();

        return root;
    }


    private void loadCodes() {
        codeItemList.clear();
        long categoryId = getArguments().getLong(ARG_CATEGORY_ID);

        Cursor cursor = dbHelper.getCodesByCategory(categoryId);

        if (cursor != null && cursor.moveToFirst()) {
            do {
                long id = cursor.getLong(cursor.getColumnIndexOrThrow("id"));
                String title = cursor.getString(cursor.getColumnIndexOrThrow("title"));
                String codeContent = cursor.getString(cursor.getColumnIndexOrThrow("code")); // فرض می‌کنیم ستون code داریم
                String description = cursor.getString(cursor.getColumnIndexOrThrow("description")); // فرض می‌کنیم ستون description داریم
                String languageName = cursor.getString(cursor.getColumnIndexOrThrow("languageName")); // فرض می‌کنیم ستون languageName داریم
                String outPut = cursor.getString(cursor.getColumnIndexOrThrow("outPut"));


                boolean isFav = dbHelper.isFavorite(id);

                CodeItem item = new CodeItem(id, title, codeContent, description, outPut, languageName, isFav);
                codeItemList.add(item);

            } while (cursor.moveToNext());
            cursor.close();
        }


    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (dbHelper != null) {
            dbHelper.close();
        }
    }
}
