package com.example.yad_code;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;

public class CodeItem implements Parcelable {

    private long id;
    private String title;
    private String codeContent;
    private String description;
    private String languageName;
    private int languageId;
    private String output;
    private boolean isFavorite;

    public CodeItem(long id, String title, String codeContent, String description, String output, String  languageName, boolean isFavorite) {
        this.id = id;
        this.title = title;
        this.codeContent = codeContent;
        this.description = description;
        this.languageName = languageName;
        this.output = output;
        this.isFavorite = isFavorite;
    }

    // Getters...
    public long getId() { return id; }
    public String getTitle() { return title; }
    public String getCodeContent() { return codeContent; }
    public String getDescription() { return description; }
    public String getLanguageName() { return languageName; }
    public int getLanguageId() { return languageId; }
    public String getOutput() {
        return output;
    }


    public boolean isFavorite() {
        return isFavorite;
    }


    public void setFavorite(boolean favorite) {
        this.isFavorite = favorite;

        Log.d("CodeItem", "Code ID " + id + " favorite status set to: " + favorite);
    }

    protected CodeItem(Parcel in) {
        this.id = in.readLong();
        this.title = in.readString();
        this.codeContent = in.readString();
        this.description = in.readString();
        this.languageName = in.readString();
        this.languageId = in.readInt();
        this.isFavorite = in.readByte() != 0;
    }

    public static final Creator<CodeItem> CREATOR = new Creator<CodeItem>() {
        @Override
        public CodeItem[] newArray(int size) {
            return new CodeItem[size];
        }

        @Override
        public CodeItem createFromParcel(Parcel in) {
            return new CodeItem(in);
        }
    };

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(id);
        dest.writeString(title);
        dest.writeString(codeContent);
        dest.writeString(description);
        dest.writeString(languageName);
        dest.writeInt(languageId);
        dest.writeByte((byte) (isFavorite ? 1 : 0));
    }

    @Override
    public int describeContents() {
        return 0;
    }
}
