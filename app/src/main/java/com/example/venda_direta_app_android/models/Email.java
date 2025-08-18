package com.example.venda_direta_app_android.models;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;

import com.google.gson.annotations.SerializedName;

public class Email implements Parcelable {

    @SerializedName("email_id")
    private int emailId;
    private String email;

    public Email() {}

    public Email(String email) {

    }

    public Email(int emailId, String email) {

    }

    protected Email(Parcel in) {
        emailId = in.readInt();
        email = in.readString();
    }

    public static final Creator<Email> CREATOR = new Creator<Email>() {
        @Override
        public Email createFromParcel(Parcel in) {
            return new Email(in);
        }

        @Override
        public Email[] newArray(int size) {
            return new Email[size];
        }
    };

    public void setEmailId(int emailId) {
        this.emailId = emailId;
    }

    public int getEmailId() {

        return this.emailId;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmail() {

        return this.email;
    }

    @Override
    public int describeContents() {

        return 0;
    }

    @Override
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeInt(emailId);
        dest.writeString(email);
    }

}
