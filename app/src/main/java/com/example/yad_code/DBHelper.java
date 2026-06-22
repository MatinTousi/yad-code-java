package com.example.yad_code;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import com.example.yad_code.data.Language;

import java.util.ArrayList;
import java.util.List;

public class DBHelper extends SQLiteOpenHelper {

    public static final String DB_NAME = "toolbox.db";
    public static final int DB_VERSION = 1;

    public DBHelper(@Nullable Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // languages
        db.execSQL("CREATE TABLE languages (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "name TEXT NOT NULL UNIQUE" +
                ");");

        // categories
        db.execSQL("CREATE TABLE categories (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "language_id INTEGER NOT NULL, " +
                "name TEXT NOT NULL, " +
                "FOREIGN KEY(language_id) REFERENCES languages(id) ON DELETE CASCADE" +
                ");");

        // codes
        db.execSQL("CREATE TABLE codes (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "category_id INTEGER NOT NULL, " +
                "title TEXT NOT NULL, " +
                "code TEXT NOT NULL, " +
                "languageName TEXT,"+
                "outPut TEXT,"+
                "description TEXT NOT NULL, " +
                "FOREIGN KEY(category_id) REFERENCES categories(id) ON DELETE CASCADE" +
                ");");

        // favorites
        db.execSQL("CREATE TABLE favorites (" +
                "code_id INTEGER PRIMARY KEY, " +
                "FOREIGN KEY(code_id) REFERENCES codes(id) ON DELETE CASCADE" +
                ");");

        insertSeedData(db);
    }

    private void insertSeedData(SQLiteDatabase db) {
        // languages: Java, PHP, Javascript, C++, C#, Python
        long javaId = insertLanguage(db, "Java");
        long phpId = insertLanguage(db, "PHP");
        long pythonId = insertLanguage(db, "Python");
        long jsId = insertLanguage(db, "JavaScript");
        long cppId = insertLanguage(db, "C++");
        long csharpId = insertLanguage(db, "C#");

        // Java categories
        long javaIfId = insertCategory(db, javaId, "شرط‌ها ");
        long javaLoopId = insertCategory(db, javaId, "حلقه‌ها");
        long javaArrayId = insertCategory(db, javaId, "آرایه‌ها");
        long javaListId = insertCategory(db, javaId, "لیست ها");
        long javaClassId = insertCategory(db, javaId, "کلاس و شیء");
        long javaFileId = insertCategory(db, javaId, "فایل (خواندن/نوشتن)");

        // PHP categories
        long phpIfId = insertCategory(db, phpId, "شرط‌ها");
        long phpLoopId = insertCategory(db, phpId, "حلقه‌ها");
        long phpArrayId = insertCategory(db, phpId, "آرایه‌ها");
        long phpFuncId = insertCategory(db, phpId, "تابع‌ها");
        long phpFileId = insertCategory(db, phpId, "فایل (خواندن/نوشتن)");

        // Python categories
        long pythonIfId = insertCategory(db, pythonId, "شرط‌ها");
        long pythonLoopId = insertCategory(db, pythonId, "حلقه‌ها");
        long pythonListId = insertCategory(db, pythonId, "آرایه");
        long pythonFuncId = insertCategory(db, pythonId, "تابع‌ها");
        long pythonFileId = insertCategory(db, pythonId, "فایل (خواندن/نوشتن)");

        // Js categories
        long jsIfId = insertCategory(db, jsId, "شرط‌ها");
        long jsLoopId = insertCategory(db, jsId, "حلقه‌ها");
        long jsArrayId = insertCategory(db, jsId, "آرایه‌ها");
        long jsFuncId = insertCategory(db, jsId, "تابع‌ها");
        long jsDomId = insertCategory(db, jsId, "DOM");

        // C++ categories
        long cppIfId = insertCategory(db, cppId, "شرط‌ها");
        long cppLoopId = insertCategory(db, cppId, "حلقه‌ها");
        long cppArrayId = insertCategory(db, cppId, "آرایه‌ها");
        long cppListId = insertCategory(db, cppId, "لیست ها");
        long cppFuncId = insertCategory(db, cppId, "تابع‌ها");
        long cppClassId = insertCategory(db, cppId, "کلاس و شیء");

        // C# categories
        long csharpIfId = insertCategory(db, csharpId, "شرط‌ها");
        long csharpLoopId = insertCategory(db, csharpId, "حلقه‌ها");
        long csharpArrayId = insertCategory(db, csharpId, "آرایه‌ها");
        long csharpListId = insertCategory(db, csharpId, "لیست‌ها");
        long csharpFuncId = insertCategory(db, csharpId, "تابع‌ها");
        long csharpClassId = insertCategory(db, csharpId, "کلاس و شیء");

        // --- Java codes (2 examples per category = 10*2=20 codes total) ---

        insertCode(db, javaIfId,
                "شرط if",
                "int x = 10;\n" +
                        "\n" +
                        "if (x > 0) {\n" +
                        "    System.out.println(\"Positive\");\n" +
                        "}",
                "برای بررسی شرط‌ها از if استفاده می‌شود.",
                "Java","Positive");

        insertCode(db, javaIfId,
                "بررسی شرط با if/else",
                "int x = 10;\n" +
                        "if (x > 0) {\n" +
                        "    System.out.println(\"Positive\");\n" +
                        "} else {\n" +
                        "    System.out.println(\"Non-positive\");\n" +
                        "}",
                "یک شرط ساده با if/else برای تصمیم‌گیری.","Java","Positive");

        insertCode(db, javaIfId,
                "چند شرط با else-if",
                "int score = 75;\n" +
                        "if (score >= 90) {\n" +
                        "    System.out.println(\"A\");\n" +
                        "} else if (score >= 80) {\n" +
                        "    System.out.println(\"B\");\n" +
                        "} else {\n" +
                        "    System.out.println(\"C\");\n" +
                        "}",
                "برای بررسی چند شرط پشت سر هم استفاده می شود.","Java","C");

        insertCode(db, javaIfId,
                "شرط با switch-case",
                "int day = 2;\n" +
                        "\n" +
                        "switch (day) {\n" +
                        "    case 1:\n" +
                        "        System.out.println(\"Monday\");\n" +
                        "        break;\n" +
                        "    case 2:\n" +
                        "        System.out.println(\"Tuesday\");\n" +
                        "        break;\n" +
                        "    default:\n" +
                        "        System.out.println(\"Other\");\n" +
                        "}",
                "برای بررسی یک مقدار و انتخاب بین چند حالت مشخص استفاده می شود.","Java","Tuesday");

        insertCode(db, javaLoopId,
                "حلقه for",
                "for (int i = 0; i < 5; i++) {\n" +
                        "    System.out.println(i);\n" +
                        "}",
                "برای تکرار با تعداد مشخص از for استفاده می‌شود.","Java","0\n" +
                        "1\n" +
                        "2\n" +
                        "3\n" +
                        "4");

        insertCode(db, javaLoopId,
                "حلقه for-each برای آرایه",
                "int[] arr = {2, 4, 6};\n" +
                        "for (int v : arr) {\n" +
                        "    System.out.println(v);\n" +
                        "}",
                "برای پیمایش عناصر آرایه بدون نیاز به اندیس.","Java","2\n" +
                        "4\n" +
                        "6");

        insertCode(db, javaLoopId,
                "حلقه while",
                "int i = 0;\n" +
                        "while (i < 5) {\n" +
                        "System.out.println(i);\n" +
                        "i++;\n"+
                        "}",
                "حلقه while تا زمانی که شرط درست باشد اجرا می شود.","Java","\n0\n1\n2\n3\n4");

        insertCode(db, javaLoopId,
                "حلقه do-while",
                "int i = 0;\n" +
                        "do {\n" +
                        "    System.out.println(i);\n" +
                        "    i++;\n" +
                        "} while (i < 5);",
                "حلقه do-while حداقل یک بار اجرا می شود و بعد شرط بررسی می شود.","Java","\n0\n1\n2\n3\n4");


        insertCode(db, javaArrayId,
                "ایجاد و مقداردهی آرایه",
                "int[] a = new int[3];\n" +
                        "a[0] = 10;\n" +
                        "a[1] = 20;\n" +
                        "a[2] = 30;",
                "ایجاد آرایه با طول مشخص و مقداردهی تک‌تک عناصر.","Java",null);

        insertCode(db, javaArrayId,
                "گرفتن طول آرایه",
                "int[] a = {1,2,3,4};\n" +
                        "int n = a.length;\n" +
                        "System.out.println(n);",
                "عدد عناصر آرایه با .length به دست می‌آید.","Java",null);

        insertCode(db, javaListId,
                "لیست",
                "import java.util.ArrayList;\n\n" +
                        "ArrayList<Integer> list = new ArrayList<>();\n" +
                        "list.add(1);\n" +
                        "list.add(2);\n" +
                        "list.add(3);\n" +
                        "for (int x : list) {\n" +
                        "    System.out.println(x);\n" +
                        "}",
                "لیست داینامیک در جاوا با ArrayList","Java","1\n2\n3");

        insertCode(db, javaClassId,
                "کلاس و سازنده",
                "class Person {\n" +
                        "    String name;\n" +
                        "    Person(String name) {\n" +
                        "        this.name = name;\n" +
                        "    }\n" +
                        "}",
                "ساختار کلاس و نمونه‌سازی با سازنده (constructor).","Java",null);

        insertCode(db, javaClassId,
                "استفاده از شیء و متد",
                "class Counter {\n" +
                        "    int count;\n" +
                        "    void inc() { count++; }\n" +
                        "}\n" +
                        "Counter c = new Counter();\n" +
                        "c.inc();",
                "تعریف متد و تغییر وضعیت شیء.","Java",null);

        insertCode(db, javaFileId,
                "نوشتن ساده در فایل (نمونه مفهومی)",
                "import java.io.*;\n\n" +
                        "File file = new File(\"output.txt\");\n" +
                        "try (FileWriter fw = new FileWriter(file)) {\n" +
                        "    fw.write(\"Hello\");\n" +
                        "}\n" +
                        "catch (IOException e) {\n" +
                        "    e.printStackTrace();\n" +
                        "}",
                "نمونه نوشتن در فایل (برای نمایش مفهوم؛ در اپ واقعی باید مدیریت خطا دقیق شود).","Java",null);

        insertCode(db, javaFileId,
                "خواندن فایل (نمونه مفهومی)",
                "import java.io.*;\n\n" +
                        "File file = new File(\"input.txt\");\n" +
                        "try (BufferedReader br = new BufferedReader(new FileReader(file))) {\n" +
                        "    String line;\n" +
                        "    while ((line = br.readLine()) != null) {\n" +
                        "        System.out.println(line);\n" +
                        "    }\n" +
                        "}",
                "نمونه خواندن خط‌به‌خط فایل با BufferedReader.","Java","فایل output.txt ایجاد شده و متن Hello در آن ذخیره می‌شود");

        // --- PHP codes ---

        insertCode(db, phpIfId,
                "شرط if/else",
                "$x = 10;\n" +
                        "if ($x > 0) {\n" +
                        "    echo \"Positive\";\n" +
                        "} else {\n" +
                        "    echo \"Non-positive\";\n" +
                        "}",
                "تصمیم‌گیری با if/else در PHP.","PHP","Positive");

        insertCode(db, phpIfId,
                "else-if برای چند حالت",
                "$score = 75;\n" +
                        "if ($score >= 90) {\n" +
                        "    echo \"A\";\n" +
                        "} elseif ($score >= 80) {\n" +
                        "    echo \"B\";\n" +
                        "} else {\n" +
                        "    echo \"C \";\n" +
                        "}",
                "برای بررسی چند شرط پشت سر هم استفاده می شود.","PHP","C");

        insertCode(db, phpIfId,
                "شرط با switch-case",
                "$day = 2;\n" +
                        "\n" +
                        "switch ($day) {\n" +
                        "    case 1:\n" +
                        "        echo \"Monday\";\n" +
                        "        break;\n" +
                        "    case 2:\n" +
                        "        echo \"Tuesday\";\n" +
                        "        break;\n" +
                        "    default:\n" +
                        "        echo \"Other\";\n" +
                        "}",
                "برای بررسی یک مقدار و انتخاب بین چند حالت مشخص استفاده می شود.","PHP","Tuesday");
        insertCode(db, phpLoopId,
                "حلقه for",
                "for ($i = 0; $i < 5; $i++) {\n" +
                        "    echo $i;\n" +
                        "    echo \"\\n\";\n" +
                        "}",
                "تکرار با تعداد مشخص در for.","PHP","\n0\n1\n2\n3\n4");

        insertCode(db, phpLoopId,
                "حلقه foreach",
                "$arr = [2, 4, 6];\n" +
                        "foreach ($arr as $v) {\n" +
                        "    echo $v;\n" +
                        "    echo \"\\n\";\n" +
                        "}",
                "پیمایش آرایه با foreach.","PHP","\n2\n4\n6");

        insertCode(db, phpLoopId,
                "حلقه while",
                "$i = 0;\n" +
                        "while ($i < 5) {\n" +
                        "    echo $i . \"\\n\";\n" +
                        "    $i++;\n" +
                        "}",
                "تا زمانی که شرط درست باشد اجرا می شود.","PHP","\n0\n1\n2\n3\n4");

        insertCode(db, phpLoopId,
                "حلقه do-while",
                "$i = 0;\n" +
                        "do {\n" +
                        "    echo $i . \"\\n\";\n" +
                        "    $i++;\n" +
                        "} while ($i < 5);",
                "حلقه do-while حداقل یک بار اجرا می شود و بعد شرط بررسی می شود.","PHP","\n0\n1\n2\n3\n4");

        insertCode(db, phpArrayId,
                "ایجاد آرایه",
                "$a = [10, 20, 30];",
                "آرایه ساده در PHP.","PHP",null);

        insertCode(db, phpArrayId,
                "گرفتن تعداد عناصر آرایه",
                "$a = [1,2,3,4];\n" +
                        "$n = count($a);\n" +
                        "echo $n;",
                "تعداد آیتم‌ها با count() به دست می‌آید.","PHP","4");

        insertCode(db, phpFuncId,
                "تعریف تابع",
                "function add($a, $b) {\n" +
                        "    return $a + $b;\n" +
                        "}",
                "تعریف تابع و بازگشت مقدار با return.","PHP",null);

        insertCode(db, phpFuncId,
                "استفاده از تابع",
                "function greet($name) {\n" +
                        "    return \"Hello \" . $name;\n" +
                        "}\n" +
                        "echo greet(\"Ali\");",
                "استفاده از تابع برای تولید خروجی.","PHP","Hello Ali");

        insertCode(db, phpFileId,
                "خواندن فایل با file_get_contents",
                "$content = file_get_contents(\"input.txt\");\n" +
                        "echo $content;",
                "خواندن کل محتوای فایل (ساده‌ترین روش).","PHP",null);

        insertCode(db, phpFileId,
                "نوشتن فایل با file_put_contents",
                "file_put_contents(\"output.txt\", \"Hello\");",
                "نوشتن رشته در فایل به صورت ساده.","PHP",null);





        // --- Python codes ---


        insertCode(db, pythonIfId,
                "شرط if",
                "x = 10\n" +
                        "if x > 0:\n" +
                        "    print('Positive')\n" +
                        "else:\n" +
                        "    print('Negative')",
                "برای اجرای کد بر اساس یک شرط از if و else استفاده می‌شود.",
                "Python","Positive");

        insertCode(db, pythonIfId,
                "بررسی شرط با if/else",
                "x = 10\n" +
                        "\n" +
                        "if x > 0:\n" +
                        "    print(\"Positive\")\n" +
                        "else:\n" +
                        "    print(\"Non-positive\")",
                "یک شرط ساده با if/else برای تصمیم‌گیری.","Python","Positive");

        insertCode(db, pythonIfId,
                "چند شرط با else-if",
                "score = 75\n" +
                        "\n" +
                        "if score >= 90:\n" +
                        "    print(\"A\")\n" +
                        "elif score >= 80:\n" +
                        "    print(\"B\")\n" +
                        "else:\n" +
                        "    print(\"C\")",
                "برای بررسی چند شرط پشت سر هم استفاده می شود.","Python","C");

        insertCode(db, pythonIfId,
                "شرط با switch-case",
                "day = 2\n" +
                        "\n" +
                        "match day:\n" +
                        "    case 1:\n" +
                        "        print(\"Monday\")\n" +
                        "    case 2:\n" +
                        "        print(\"Tuesday\")\n" +
                        "    case _:\n" +
                        "        print(\"Other\")",
                "برای بررسی یک مقدار و انتخاب بین چند حالت مشخص استفاده می شود.","Python","Tuesday");

        insertCode(db, pythonLoopId,
                "حلقه for",
                "for i in range(5):\n" +
                        "    print(i)",
                "برای تکرار روی یک بازه یا مجموعه از حلقه for استفاده می‌شود.",
                "Python","\n0\n1\n2\n3\n4");

        insertCode(db, pythonLoopId,
                "حلقه while",
                "i = 0\n" +
                        "while i < 5:\n"+
                        "    print(i)\n"+
                        "    i += 1",
                "تا زمانی که شرط درست باشد اجرا می شود.",
                "Python","\n0\n1\n2\n3\n4");

        insertCode(db, pythonLoopId,
                "حلقه foreach",
                "arr = [1,2,3]\n" +
                        "\n" +
                        "for x in arr:\n" +
                        "    print(x)",
                "برای پیمایش در آرایه ها مورد استفاده قرار میگیرد.",
                "Python","\n1\n2\n3");

        insertCode(db, pythonLoopId,
                "حلقه do-while",
                "i = 0\n" +
                        "while True:\n" +
                        "    print(i)\n" +
                        "    i += 1\n" +
                        "    if i >= 5:\n" +
                        "        break",
                "پایتون do-while واقعی ندارد، ولی با while + break شبیه سازی می شود.","Python","\n0\n1\n2\n3\n4");

        insertCode(db, pythonListId,
                "ایجاد لیست",
                "numbers = [1, 2, 3, 4]\n" +
                        "print(numbers)",
                "لیست یکی از پرکاربردترین ساختارهای داده در پایتون است.",
                "Python","[1, 2, 3, 4]");

        insertCode(db, pythonFuncId,
                "تعریف تابع",
                "def greet(name):\n" +
                        "    print('Hello', name)\n\n" +
                        "greet('Ali')",
                "برای سازماندهی و استفاده مجدد از کدها از تابع استفاده می‌شود.",
                "Python","Hello Ali");

        insertCode(db, pythonFileId,
                "خواندن فایل",
                "with open('test.txt', 'r') as file:\n" +
                        "    content = file.read()\n" +
                        "    print(content)",
                "برای خواندن محتوای فایل از open و read استفاده می‌شود.",
                "Python",null);




        // --- Javascript codes ---

        insertCode(db, jsIfId,
                "شرط if",
                "let age = 18;\n" +
                        "if (age >= 18) {\n" +
                        "    console.log('Adult');\n" +
                        "}",
                "برای تصمیم‌گیری و بررسی شرط‌ها از if استفاده می‌شود.",
                "JavaScript","Adult");

        insertCode(db, jsIfId,
                "بررسی شرط با if/else",
                "let x = 10;\n" +
                        "\n" +
                        "if (x > 0) {\n" +
                        "    console.log(\"Positive\");\n" +
                        "} else {\n" +
                        "    console.log(\"Non-positive\");\n" +
                        "}",
                "یک شرط ساده با if/else برای تصمیم‌گیری.","JavaScript","Positive");

        insertCode(db, jsIfId,
                "چند شرط با else-if",
                "let score = 75;\n" +
                        "\n" +
                        "if (score >= 90) {\n" +
                        "    console.log(\"A\");\n" +
                        "} else if (score >= 80) {\n" +
                        "    console.log(\"B\");\n" +
                        "} else {\n" +
                        "    console.log(\"C\");\n" +
                        "}",
                "برای بررسی چند شرط پشت سر هم استفاده می شود.","JavaScript","C");

        insertCode(db, jsIfId,
                "شرط با switch-case",
                "let day = 2;\n" +
                        "\n" +
                        "switch (day) {\n" +
                        "    case 1:\n" +
                        "        console.log(\"Monday\");\n" +
                        "        break;\n" +
                        "    case 2:\n" +
                        "        console.log(\"Tuesday\");\n" +
                        "        break;\n" +
                        "    default:\n" +
                        "        console.log(\"Other\");\n" +
                        "}",
                "برای بررسی یک مقدار و انتخاب بین چند حالت مشخص استفاده می شود.","JavaScript","Tuesday");

        insertCode(db, jsLoopId,
                "حلقه for",
                "for (let i = 0; i < 5; i++) {\n" +
                        "    console.log(i);\n" +
                        "}",
                "برای اجرای چندباره یک قطعه کد از حلقه for استفاده می‌شود.",
                "JavaScript","\n0\n1\n2\n3\n4");

        insertCode(db, jsLoopId,
                "حلقه while",
                "let i = 0;\n" +
                        "while (i < 5) {\n" +
                        "    console.log(i);\n" +
                        "    i++;\n" +
                        "}",
                "حلقه while تا زمانی که شرط درست باشد اجرا می شود.",
                "JavaScript","\n0\n1\n2\n3\n4");

        insertCode(db, jsLoopId,
                "حلقه do-while",
                "let i = 0;\n" +
                        "do {\n" +
                        "    console.log(i);\n" +
                        "    i++;\n" +
                        "} while (i < 5);",
                "حلقه do-while حداقل یک بار اجرا می شود و بعد شرط بررسی می شود.","JavaScript","\n0\n1\n2\n3\n4");

        insertCode(db, jsLoopId,
                "حلقه foreach",
                "let arr = [1,2,3];\n" +
                        "\n"+
                        "arr.forEach(x => {\n" +
                        "   console.log(x);\n"+
                        "});",
                "برای پیمایش در آرایه ها مورد استفاده قرار میگیرد.",
                "JavaScript","\n1\n2\n3");

        insertCode(db, jsArrayId,
                "آرایه",
                "let fruits = ['Apple', 'Banana', 'Orange'];\n" +
                        "console.log(fruits[0]);",
                "آرایه برای ذخیره چند مقدار در یک متغیر استفاده می‌شود.",
                "JavaScript","Apple");


        insertCode(db, jsFuncId,
                "تابع",
                "function greet(name) {\n" +
                        "    return 'Hello ' + name;\n" +
                        "}",
                "تابع برای دسته‌بندی و استفاده مجدد از کدها کاربرد دارد.",
                "JavaScript",null);

        insertCode(db, jsDomId,
                "تغییر متن عنصر",
                "document.getElementById('title').innerText = 'Hello World';",
                "با DOM می‌توان عناصر صفحه وب را تغییر داد.",
                "JavaScript",null);






        // --- C++ codes ---

        insertCode(db, cppIfId,
                "شرط if",
                "int x = 10;\n" +
                        "if(x > 0){\n" +
                        "    cout << \"Positive\";\n" +
                        "}",
                "برای بررسی شرط‌ها و تصمیم‌گیری از if استفاده می‌شود.",
                "C++","Positive");

        insertCode(db, cppIfId,
                "بررسی شرط با if/else",
                "int x = 10;\n" +
                        "\n" +
                        "if (x > 0) {\n" +
                        "    cout << \"Positive\";\n" +
                        "} else {\n" +
                        "    cout << \"Non-positive\";\n" +
                        "}",
                "یک شرط ساده با if/else برای تصمیم‌گیری.","C++","Positive");

        insertCode(db, cppIfId,
                "چند شرط با else-if",
                "int score = 75;\n" +
                        "\n" +
                        "if (score >= 90) {\n" +
                        "    cout << \"A\";\n" +
                        "} else if (score >= 80) {\n" +
                        "    cout << \"B\";\n" +
                        "} else {\n" +
                        "    cout << \"C\";\n" +
                        "}",
                "برای بررسی چند شرط پشت سر هم استفاده می شود.","C++","C");

        insertCode(db, cppIfId,
                "شرط با switch-case",
                "int day = 2;\n" +
                        "\n" +
                        "switch (day) {\n" +
                        "    case 1:\n" +
                        "        cout << \"Monday\";\n" +
                        "        break;\n" +
                        "    case 2:\n" +
                        "        cout << \"Tuesday\";\n" +
                        "        break;\n" +
                        "    default:\n" +
                        "        cout << \"Other\";\n" +
                        "}",
                "برای بررسی یک مقدار و انتخاب بین چند حالت مشخص استفاده می شود.","C++","Tuesday");
        insertCode(db, cppLoopId,
                "حلقه for",
                "for(int i = 0; i < 5; i++){\n" +
                        "    cout << i << endl;\n" +
                        "}",
                "برای تکرار عملیات با تعداد مشخص از for استفاده می‌شود.",
                "C++","\n0\n1\n2\n3\n4");

        insertCode(db, cppLoopId,
                "حلقه foreach",
                "int arr[] = {1,2,3};\n" +
                        "\n" +
                        "for (int x : arr) {\n" +
                        "    cout << x << endl;\n" +
                        "}",
                "برای پیمایش در آرایه ها مورد استفاده قرار میگیرد",
                "C++","1\n" +
                        "2\n" +
                        "3");

        insertCode(db, cppLoopId,
                "حلقه while",
                "int i = 0;\n" +
                        "while (i < 5) {\n" +
                        "    cout << i << endl;\n" +
                        "    i++;\n" +
                        "}",
                "تا زمانی که شرط درست باشد اجرا می شود.",
                "C++","\n0\n1\n2\n3\n4");

        insertCode(db, cppLoopId,
                "حلقه do-while",
                "int i = 0;\n" +
                        "do {\n" +
                        "    cout << i << endl;\n" +
                        "    i++;\n" +
                        "} while (i < 5);",
                "حلقه do-while حداقل یک بار اجرا می شود و بعد شرط بررسی می شود.",
                "C++","\n0\n1\n2\n3\n4");

        insertCode(db, cppArrayId,
                "آرایه",
                "int numbers[3] = {10,20,30};\n" +
                        "cout << numbers[0];",
                "آرایه مجموعه‌ای از داده‌های هم‌نوع را نگهداری می‌کند.",
                "C++","\n10");

        insertCode(db, cppListId,
                "لیست ",
                "#include <vector>\n" +
                        "#include <iostream>\n\n" +
                        "using namespace std;\n\n" +
                        "vector<int> list = {1, 2, 3};\n" +
                        "for (int x : list) {\n" +
                        "    cout << x << endl;\n" +
                        "}",
                "در C++ از vector به عنوان لیست داینامیک استفاده می‌شود","C++","1\n2\n3");
        insertCode(db, cppFuncId,
                "تابع",
                "int add(int a, int b){\n" +
                        "    return a + b;\n" +
                        "}",
                "تابع برای تقسیم برنامه به بخش‌های کوچکتر استفاده می‌شود.",
                "C++",null);

        insertCode(db, cppClassId,
                "کلاس",
                "class Car {\n" +
                        "public:\n" +
                        "    string brand;\n" +
                        "};",
                "کلاس پایه برنامه‌نویسی شی‌گرا در C++ است.",
                "C++",null);



        // --- C# codes ---


        insertCode(db, csharpIfId,
                "شرط if",
                "int x = 10;\n" +
                        "if (x > 0)\n" +
                        "{\n" +
                        "    Console.WriteLine(\"Positive\");\n" +
                        "}",
                "برای بررسی شرط‌ها از if استفاده می‌شود.",
                "C#","Positive");

        insertCode(db, csharpIfId,
                "بررسی شرط با if/else",
                "int x = 10;\n" +
                        "\n" +
                        "if (x > 0)\n" +
                        "{\n" +
                        "    Console.WriteLine(\"Positive\");\n" +
                        "}\n" +
                        "else\n" +
                        "{\n" +
                        "    Console.WriteLine(\"Non-positive\");\n" +
                        "}",
                "یک شرط ساده با if/else برای تصمیم‌گیری.","C#","Positive");

        insertCode(db, csharpIfId,
                "چند شرط با else-if",
                "int score = 75;\n" +
                        "\n" +
                        "if (score >= 90)\n" +
                        "{\n" +
                        "    Console.WriteLine(\"A\");\n" +
                        "}\n" +
                        "else if (score >= 80)\n" +
                        "{\n" +
                        "    Console.WriteLine(\"B\");\n" +
                        "}\n" +
                        "else\n" +
                        "{\n" +
                        "    Console.WriteLine(\"C\");\n" +
                        "}",
                "برای بررسی چند شرط پشت سر هم استفاده می شود.","C#","C");

        insertCode(db, csharpIfId,
                "شرط با switch-case",
                "int day = 2;\n" +
                        "\n" +
                        "switch (day)\n" +
                        "{\n" +
                        "    case 1:\n" +
                        "        Console.WriteLine(\"Monday\");\n" +
                        "        break;\n" +
                        "    case 2:\n" +
                        "        Console.WriteLine(\"Tuesday\");\n" +
                        "        break;\n" +
                        "    default:\n" +
                        "        Console.WriteLine(\"Other\");\n" +
                        "        break;\n" +
                        "}",
                "برای بررسی یک مقدار و انتخاب بین چند حالت مشخص استفاده می شود.","C#","Tuesday");

        insertCode(db, csharpLoopId,
                "حلقه for",
                "for(int i = 0; i < 5; i++)\n" +
                        "{\n" +
                        "    Console.WriteLine(i);\n" +
                        "}",
                "برای تکرار دستورات از حلقه for استفاده می‌شود.",
                "C#",
                "\n0\n1\n2\n3\n4");

        insertCode(db, csharpLoopId,
                "حلقه foreach",
                "int[] arr = {1, 2, 3};\n" +
                        "\n" +
                        "foreach (int v in arr)\n" +
                        "{\n" +
                        "Console.WriteLine(v);\n" +
                        "}",
                "برای تکرار دستورات از حلقه foreach استفاده می‌شود.",
                "C#",
                "1\n2\n3");

        insertCode(db, csharpLoopId,
                "حلقه while",
                "int i = 0;\n" +
                        "\n" +
                        "while (i < 5)\n" +
                        "{\n" +
                        "Console.WriteLine(i);\n" +
                        "i++;\n"+
                        "}",
                "برای تکرار دستورات از حلقه while استفاده می‌شود.",
                "C#",
                "\n0\n1\n2\n3\n4");

        insertCode(db, csharpLoopId,
                "حلقه do-while",
                "int i = 0;\n" +
                        "do\n" +
                        "{\n" +
                        "    Console.WriteLine(i);\n" +
                        "    i++;\n" +
                        "} while (i < 5);",
                "حلقه do-while حداقل یک بار اجرا می شود و بعد شرط بررسی می شود.",
                "C#",
                "\n0\n1\n2\n3\n4");

        insertCode(db, csharpArrayId,
                "آرایه",
                "int[] numbers = {1,2,3};\n" +
                        "\n"+
                        "Console.WriteLine(numbers[0]);",
                "آرایه برای ذخیره چند مقدار هم‌نوع استفاده می‌شود.",
                "C#","1");

        insertCode(db, csharpListId,
                "لیست ها",
                "List<string> names = new List<string>() { \"Ali\", \"Sara\" };\n" +
                        "\n"+
                        "foreach (var n in names)\n"+
                        "{\n"+
                        " Console.WriteLine(n);\n"+
                        "}\n",
                "لیست ساختار داده پویا است که اندازه آن قابل تغییر است.",
                "C#","Ali\nSara");

        insertCode(db, csharpFuncId,
                "متد",
                "static int Add(int a, int b)\n" +
                        "{\n" +
                        "    return a + b;\n" +
                        "}",
                "متدها برای سازماندهی و استفاده مجدد از کدها استفاده می‌شوند.",
                "C#",null);

        insertCode(db, csharpClassId,
                "کلاس",
                "class Person\n" +
                        "{\n" +
                        "    public string Name;\n" +
                        "}",
                "کلاس برای پیاده‌سازی برنامه‌نویسی شی‌گرا استفاده می‌شود.",
                "C#",null);

    }

    private long insertLanguage(SQLiteDatabase db, String name) {
        ContentValues cv = new ContentValues();
        cv.put("name", name);
        return db.insert("languages", null, cv);
    }

    private long insertCategory(SQLiteDatabase db, long languageId, String name) {
        ContentValues cv = new ContentValues();
        cv.put("language_id", languageId);
        cv.put("name", name);
        return db.insert("categories", null, cv);
    }

    private long insertCode(SQLiteDatabase db, long categoryId, String title, String code, String description,String languageName,String outPut) {
        ContentValues cv = new ContentValues();
        cv.put("category_id", categoryId);
        cv.put("title", title);
        cv.put("code", code);
        cv.put("languageName", languageName);
        cv.put("description", description);
        cv.put("outPut", outPut);
        return db.insert("codes", null, cv);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // فعلاً آپگرید انجام نمی‌دهیم (نسخه 1)
    }

    // ---------- Query helpers ----------
    public Cursor getLanguages() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT id, name FROM languages ORDER BY name ASC", null);
    }
    public static final String TABLE_CODES = "codes";
    public Cursor getAllCodes() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = null;
        try {
            // انتخاب تمام ستون‌ها از جدول کدها
            cursor = db.query(TABLE_CODES, null, null, null, null, null, null);
            if (cursor != null) {
                cursor.moveToFirst(); // حرکت به اولین رکورد
            }
        } catch (Exception e) {

            // در صورت بروز خطا، cursor ممکن است null باشد
        }
        // مهم: مسئولیت بستن cursor به عهده فراخوانی کننده این متد است (مثلا CodeFragment)
        return cursor;
    }
    public Cursor getCategoriesByLanguage(long languageId) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT id, name, language_id FROM categories WHERE language_id=? ORDER BY name ASC",
                new String[]{String.valueOf(languageId)});
    }

    public Cursor getCodesByCategory(long categoryId) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT id, title, code, description, languageName, outPut FROM codes WHERE category_id=? ORDER BY id DESC",
                new String[]{String.valueOf(categoryId)});
    }

    public Cursor searchCodes(String keyword) {
        SQLiteDatabase db = this.getReadableDatabase();
        String like = "%" + keyword + "%";
        return db.rawQuery(
                "SELECT id, title, code, description, languageName, outPut FROM codes " +
                        "WHERE title LIKE ? OR description LIKE ? OR languageName LIKE ? OR code LIKE ? " +
                        "ORDER BY id DESC",
                new String[]{like, like, like}
        );
    }

    public boolean isFavorite(long codeId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT code_id FROM favorites WHERE code_id=?",
                new String[]{String.valueOf(codeId)});
        boolean exists = c.moveToFirst();
        c.close();
        return exists;
    }

    public void addFavorite(long codeId) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("code_id", codeId);
        db.insertWithOnConflict("favorites", null, cv, SQLiteDatabase.CONFLICT_REPLACE);
    }

    public void removeFavorite(long codeId) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete("favorites", "code_id=?", new String[]{String.valueOf(codeId)});
    }

    public Cursor getFavorites() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery(
                "SELECT c.id, c.title, c.code, c.description,c.languageName, c.outPut " +
                        "FROM favorites f " +
                        "JOIN codes c ON c.id = f.code_id " +
                        "ORDER BY c.id DESC",
                null
        );
    }
    public List<Language> getAllLanguages() {
        List<Language> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM languages ORDER BY name ASC", null);
        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
                String name = cursor.getString(cursor.getColumnIndexOrThrow("name"));
                list.add(new Language(id, name));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }
}
