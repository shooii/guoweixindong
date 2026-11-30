package com.iflytek.sparkchain.core;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class QAParam$Parameter {

    @SerializedName("chat")
    private QAParam$Chat chat;

    @SerializedName("prompt")
    private String prompt;

    @SerializedName("repo")
    private QAParam$Repo repo;

    public QAParam$Chat getChat() {
        return this.chat;
    }

    public String getPrompt() {
        return this.prompt;
    }

    public QAParam$Repo getRepo() {
        return this.repo;
    }

    public void setChat(QAParam$Chat qAParam$Chat) {
        this.chat = qAParam$Chat;
    }

    public void setPrompt(String str) {
        this.prompt = str;
    }

    public void setRepo(QAParam$Repo qAParam$Repo) {
        this.repo = qAParam$Repo;
    }
}
