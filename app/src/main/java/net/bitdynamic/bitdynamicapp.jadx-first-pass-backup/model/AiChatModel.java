package net.bitdynamic.bitdynamicapp.model;

import defpackage.*;
import java.io.Serializable;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AiChatModel implements Serializable {
    private static final long serialVersionUID = 1;
    private String aiMessage;
    private int id;
    private long recordTime = new Date().getTime();
    private String userMessage;

    public AiChatModel(String str, String str2) {
        this.userMessage = str;
        this.aiMessage = str2;
    }

    public String getAiMessage() {
        return this.aiMessage;
    }

    public int getId() {
        return this.id;
    }

    public long getRecordTime() {
        return this.recordTime;
    }

    public String getUserMessage() {
        return this.userMessage;
    }

    public void setAiMessage(String str) {
        this.aiMessage = str;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setRecordTime(long j) {
        this.recordTime = j;
    }

    public void setUserMessage(String str) {
        this.userMessage = str;
    }

    public String toString() {
        return "AiDialogueModel{id=" + this.id + ", userMessage='" + this.userMessage + "', aiMessage='" + this.aiMessage + "', recordTime=" + this.recordTime + '}';
    }
}
