package com.example.yad_code.ui.codedetail;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.method.ScrollingMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.yad_code.CodeItem;
import com.example.yad_code.DBHelper;
import com.example.yad_code.R;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CodeDetailFragment extends Fragment {

    private static final String ARG_CODE_ITEM = "code_item";

    private TextView tvCodeTitle;
    private TextView tvCodeContent;
    private ImageView favoriteIcon;
    private DBHelper dbHelper;
    private CodeItem currentCodeItem;
    private Button btnCopyCode;
    private TextView tvDescription;
    private ImageView shareIcon;
    private TextView tvOutput;

    public static CodeDetailFragment newInstance(CodeItem codeItem) {
        CodeDetailFragment fragment = new CodeDetailFragment();
        Bundle args = new Bundle();
        args.putParcelable(ARG_CODE_ITEM, codeItem);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        dbHelper = new DBHelper(getContext());

        if (getArguments() != null) {

            currentCodeItem = getArguments().getParcelable(ARG_CODE_ITEM);
        }

        if (currentCodeItem == null) {
            Toast.makeText(getContext(), "کد مورد نظر یافت نشد", Toast.LENGTH_SHORT).show();
            if (getFragmentManager() != null) {
                getFragmentManager().popBackStack();
            }
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_code_detail, container, false);

        tvCodeTitle = root.findViewById(R.id.tvCodeTitle);
        tvCodeContent = root.findViewById(R.id.tvCodeContent);
        favoriteIcon = root.findViewById(R.id.favoriteDetailIcon);
        btnCopyCode = root.findViewById(R.id.btnCopyCode);
        tvDescription = root.findViewById(R.id.tvDescription);
        shareIcon = root.findViewById(R.id.shareIcon);
         tvOutput = root.findViewById(R.id.tvOutput);
        tvCodeContent.setMovementMethod(new ScrollingMovementMethod());
        tvOutput.setMovementMethod(new ScrollingMovementMethod());
        displayCodeDetails();

        favoriteIcon.setOnClickListener(v -> {
            handleFavoriteClick();
        });

        if (currentCodeItem.getOutput() != null &&
                !currentCodeItem.getOutput().trim().isEmpty()) {

            tvOutput.setVisibility(View.VISIBLE);
            tvOutput.setText(currentCodeItem.getOutput());

        } else {

            tvOutput.setVisibility(View.GONE);
        }
        btnCopyCode.setOnClickListener(v -> {

            ClipboardManager clipboard =
                    (ClipboardManager) requireContext()
                            .getSystemService(android.content.Context.CLIPBOARD_SERVICE);

            ClipData clip =
                    ClipData.newPlainText(
                            "code",
                            currentCodeItem.getCodeContent()
                    );

            clipboard.setPrimaryClip(clip);

            Toast.makeText(
                    getContext(),
                    "کد کپی شد",
                    Toast.LENGTH_SHORT
            ).show();
        });

        shareIcon.setOnClickListener(v -> {

            Intent intent = new Intent(Intent.ACTION_SEND);

            intent.setType("text/plain");

            String text =
                    currentCodeItem.getTitle()
                            + "\n\n"
                            + currentCodeItem.getCodeContent();

            intent.putExtra(Intent.EXTRA_TEXT, text);

            startActivity(
                    Intent.createChooser(intent,
                            "اشتراک گذاری کد"));
        });

        root.setAlpha(0f);
        root.setTranslationY(80f);

        root.animate()
                .alpha(1f)
                .translationY(0f)
                .setDuration(500)
                .start();
        return root;
    }

    private void displayCodeDetails() {
        String language = currentCodeItem.getLanguageName();
        tvDescription.setText(currentCodeItem.getDescription());
        if (currentCodeItem != null) {
            tvCodeTitle.setText(currentCodeItem.getTitle());
            highlightCode(currentCodeItem.getCodeContent());

            if (currentCodeItem.isFavorite()) {
                favoriteIcon.setImageResource(R.drawable.heart_filled);
            } else {
                favoriteIcon.setImageResource(R.drawable.heart_empty);
            }



        }

        boolean isDarkMode =
                (getResources().getConfiguration().uiMode & android.content.res.Configuration.UI_MODE_NIGHT_MASK)
                        == android.content.res.Configuration.UI_MODE_NIGHT_YES;

        switch (language) {

            case "PHP":


                if (isDarkMode) {
                    tvCodeTitle.setTextColor(
                            getResources().getColor(R.color.php_color_dark));
                    favoriteIcon.setColorFilter(
                            getResources().getColor(R.color.php_color_dark));
                    shareIcon.setColorFilter(
                            getResources().getColor(R.color.php_color_dark));
                    btnCopyCode.setBackgroundColor(
                            getResources().getColor(R.color.php_color_dark));
//                    btnCopyCode.setTextColor(
//                            getResources().getColor(R.color.php_color));
                } else {
                    tvCodeTitle.setTextColor(
                            getResources().getColor(R.color.php_color));
                    favoriteIcon.setColorFilter(
                            getResources().getColor(R.color.php_color));
                    shareIcon.setColorFilter(
                            getResources().getColor(R.color.php_color));
                    btnCopyCode.setBackgroundColor(
                            getResources().getColor(R.color.php_color));
//                    btnCopyCode.setTextColor(
//                            getResources().getColor(R.color.php_color_dark));
                }
                break;

            case "Java":


                if (isDarkMode) {
                    tvCodeTitle.setTextColor(
                            getResources().getColor(R.color.java_color_dark));
                    favoriteIcon.setColorFilter(
                            getResources().getColor(R.color.java_color_dark));
                    shareIcon.setColorFilter(
                            getResources().getColor(R.color.java_color_dark));
                    btnCopyCode.setBackgroundColor(
                            getResources().getColor(R.color.java_color_dark));
                    btnCopyCode.setTextColor(Color.BLACK);
                } else {
                    tvCodeTitle.setTextColor(
                            getResources().getColor(R.color.java_color));
                    favoriteIcon.setColorFilter(
                            getResources().getColor(R.color.java_color));
                    shareIcon.setColorFilter(
                            getResources().getColor(R.color.java_color));
                    btnCopyCode.setBackgroundColor(
                            getResources().getColor(R.color.java_color));
                    btnCopyCode.setTextColor(Color.WHITE);

                }
                break;

            case "C#":


                if (isDarkMode) {
                    tvCodeTitle.setTextColor(
                            getResources().getColor(R.color.csharp_color_dark));
                    favoriteIcon.setColorFilter(
                            getResources().getColor(R.color.csharp_color_dark));
                    shareIcon.setColorFilter(
                            getResources().getColor(R.color.csharp_color_dark));
                    btnCopyCode.setBackgroundColor(
                            getResources().getColor(R.color.csharp_color_dark));
                    btnCopyCode.setTextColor(
                            getResources().getColor(R.color.csharp_color));
                } else {
                    tvCodeTitle.setTextColor(
                            getResources().getColor(R.color.csharp_color));
                    favoriteIcon.setColorFilter(
                            getResources().getColor(R.color.csharp_color));
                    shareIcon.setColorFilter(
                            getResources().getColor(R.color.csharp_color));
                    btnCopyCode.setBackgroundColor(
                            getResources().getColor(R.color.csharp_color));
                    btnCopyCode.setTextColor(
                            getResources().getColor(R.color.csharp_color_dark));
                }
                break;


            case "C++":


                if (isDarkMode) {
                    tvCodeTitle.setTextColor(
                            getResources().getColor(R.color.cplusplus_color_dark));
                    favoriteIcon.setColorFilter(
                            getResources().getColor(R.color.cplusplus_color_dark));
                    shareIcon.setColorFilter(
                            getResources().getColor(R.color.cplusplus_color_dark));
                    btnCopyCode.setBackgroundColor(
                            getResources().getColor(R.color.cplusplus_color_dark));
                    btnCopyCode.setTextColor(
                            getResources().getColor(R.color.cplusplus_color));
                } else {
                    tvCodeTitle.setTextColor(
                            getResources().getColor(R.color.cplusplus_color));
                    favoriteIcon.setColorFilter(
                            getResources().getColor(R.color.cplusplus_color));
                    shareIcon.setColorFilter(
                            getResources().getColor(R.color.cplusplus_color));
                    btnCopyCode.setBackgroundColor(
                            getResources().getColor(R.color.cplusplus_color));
                    btnCopyCode.setTextColor(
                            getResources().getColor(R.color.cplusplus_color_dark));
                }
                break;


            case "JavaScript":


                if (isDarkMode) {
                    tvCodeTitle.setTextColor(
                            getResources().getColor(R.color.javascript_color_dark));
                    favoriteIcon.setColorFilter(
                            getResources().getColor(R.color.javascript_color_dark));
                    shareIcon.setColorFilter(
                            getResources().getColor(R.color.javascript_color_dark));
                    btnCopyCode.setBackgroundColor(
                            getResources().getColor(R.color.javascript_color_dark));
                    btnCopyCode.setTextColor(
                            getResources().getColor(R.color.javascript_color));
                } else {
                    tvCodeTitle.setTextColor(
                            getResources().getColor(R.color.javascript_color));
                    favoriteIcon.setColorFilter(
                            getResources().getColor(R.color.javascript_color));
                    shareIcon.setColorFilter(
                            getResources().getColor(R.color.javascript_color));
                    btnCopyCode.setBackgroundColor(
                            getResources().getColor(R.color.javascript_color));
                    btnCopyCode.setTextColor(
                            getResources().getColor(R.color.javascript_color_dark));
                }
                break;


            case "Python":


                if (isDarkMode) {
                    tvCodeTitle.setTextColor(
                            getResources().getColor(R.color.python_color_dark));
                    favoriteIcon.setColorFilter(
                            getResources().getColor(R.color.python_color_dark));
                    shareIcon.setColorFilter(
                            getResources().getColor(R.color.python_color_dark));
                    btnCopyCode.setBackgroundColor(
                            getResources().getColor(R.color.python_color_dark));
                    btnCopyCode.setTextColor(
                            getResources().getColor(R.color.python_color));
                } else {
                    tvCodeTitle.setTextColor(
                            getResources().getColor(R.color.python_color));
                    favoriteIcon.setColorFilter(
                            getResources().getColor(R.color.python_color));
                    shareIcon.setColorFilter(
                            getResources().getColor(R.color.python_color));
                    btnCopyCode.setBackgroundColor(
                            getResources().getColor(R.color.python_color));
                    btnCopyCode.setTextColor(
                            getResources().getColor(R.color.python_color_dark));
                }
                break;

            default:


                if (isDarkMode) {
                    tvCodeTitle.setTextColor(Color.WHITE);
                    favoriteIcon.setColorFilter(Color.WHITE);
                    shareIcon.setColorFilter(Color.WHITE);
                    btnCopyCode.setBackgroundColor(Color.WHITE);
                    btnCopyCode.setTextColor(Color.BLACK);
                } else {
                    tvCodeTitle.setTextColor(Color.BLACK);
                    favoriteIcon.setColorFilter(Color.BLACK);
                    shareIcon.setColorFilter(Color.BLACK);
                    btnCopyCode.setBackgroundColor(Color.BLACK);
                    btnCopyCode.setTextColor(Color.WHITE);
                }
                break;


        }

    }



    private void handleFavoriteClick() {
        if (currentCodeItem == null) return;

        boolean newState = !currentCodeItem.isFavorite();
        currentCodeItem.setFavorite(newState);

        if (newState) {
            dbHelper.addFavorite(currentCodeItem.getId());
            favoriteIcon.setImageResource(R.drawable.heart_filled);
            Toast.makeText(getContext(), "به علاقه مندی اضافه شد", Toast.LENGTH_SHORT).show();
        } else {
            dbHelper.removeFavorite(currentCodeItem.getId());
            favoriteIcon.setImageResource(R.drawable.heart_empty);
            Toast.makeText(getContext(), "از علاقه مندی حذف شد", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (dbHelper != null) {
            dbHelper.close();
        }
    }


    private void highlightCode(String code) {

        SpannableString span = new SpannableString(code);

        // Keywords
        Pattern keywordPattern = Pattern.compile(
                "\\b(if|else|for|while|class|public|private|protected|static|void|return|" +
                        "function|echo|foreach|switch|case|break|continue|new|try|catch|" +
                        "def|import|from|as|print|in|range|with|open|" +
                        "let|const|var|document|console|" +
                        "using|namespace|Console|null|true|false)\\b"
        );

        Matcher keywordMatcher = keywordPattern.matcher(code);

        while (keywordMatcher.find()) {
            span.setSpan(
                    new ForegroundColorSpan(Color.parseColor("#569CD6")),
                    keywordMatcher.start(),
                    keywordMatcher.end(),
                    Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
            );
        }

        // Function names
        Pattern typePattern = Pattern.compile(
                "\\b(int|long|float|double|boolean|bool|char|byte|short|" +
                        "String|string|ArrayList|List|Map|HashMap|" +
                        "System|Scanner|File|DateTime|object|dynamic)\\b"
        );

        Matcher typeMatcher = typePattern.matcher(code);

        while (typeMatcher.find()) {
            span.setSpan(
                    new ForegroundColorSpan(Color.parseColor("#4EC9B0")),
                    typeMatcher.start(),
                    typeMatcher.end(),
                    Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
            );
        }

        Pattern numberPattern = Pattern.compile("\\b\\d+\\b");

        Matcher numberMatcher = numberPattern.matcher(code);

        while (numberMatcher.find()) {
            span.setSpan(
                    new ForegroundColorSpan(Color.parseColor("#B5CEA8")),
                    numberMatcher.start(),
                    numberMatcher.end(),
                    Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
            );
        }

        Pattern functionPattern = Pattern.compile(
                "\\b[a-zA-Z_][a-zA-Z0-9_]*(?=\\()"
        );

        Matcher functionMatcher = functionPattern.matcher(code);

        while (functionMatcher.find()) {
            span.setSpan(
                    new ForegroundColorSpan(Color.parseColor("#DCDCAA")),
                    functionMatcher.start(),
                    functionMatcher.end(),
                    Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
            );
        }

        Pattern commentPattern = Pattern.compile(
                "(//.*?$|#.*?$)",
                Pattern.MULTILINE
        );

        Matcher commentMatcher = commentPattern.matcher(code);

        while (commentMatcher.find()) {
            span.setSpan(
                    new ForegroundColorSpan(Color.parseColor("#6A9955")),
                    commentMatcher.start(),
                    commentMatcher.end(),
                    Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
            );
        }

        Pattern stringPattern = Pattern.compile("\"([^\"]*)\"");

        Matcher stringMatcher = stringPattern.matcher(code);

        while (stringMatcher.find()) {
            span.setSpan(
                    new ForegroundColorSpan(Color.parseColor("#CE9178")),
                    stringMatcher.start(),
                    stringMatcher.end(),
                    Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
            );
        }


        Pattern variablePattern = Pattern.compile("\\$\\w+");
        Matcher variableMatcher = variablePattern.matcher(code);

        while (variableMatcher.find()) {
            span.setSpan(
                    new ForegroundColorSpan(Color.parseColor("#E57373")),
                    variableMatcher.start(),
                    variableMatcher.end(),
                    Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
            );
        }

        tvCodeContent.setText(span);
    }
}
