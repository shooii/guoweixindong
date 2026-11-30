package net.bitdynamic.bitdynamicapp.model;

import defpackage.*;
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class LevelUsageModel {
    private String levelName;
    private int remainderAi = 0;
    private int remainderAt = 0;
    private int remainderChat = 0;
    private String startTime = "";
    private String endTime = "";
    private String levelEndTime = "";
    private String levelStartTime = "";

    public String getEndTime() {
        return this.endTime;
    }

    public String getLevelEndTime() {
        return this.levelEndTime;
    }

    public String getLevelName() {
        return this.levelName;
    }

    public String getLevelStartTime() {
        return this.levelStartTime;
    }

    public int getRemainderAi() {
        return this.remainderAi;
    }

    public int getRemainderAt() {
        return this.remainderAt;
    }

    public int getRemainderChat() {
        return this.remainderChat;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public void setEndTime(String str) {
        this.endTime = str;
    }

    public void setLevelEndTime(String str) {
        this.levelEndTime = str;
    }

    public void setLevelName(String str) {
        this.levelName = str;
    }

    public void setLevelStartTime(String str) {
        this.levelStartTime = str;
    }

    public void setRemainderAi(int i) {
        this.remainderAi = i;
    }

    public void setRemainderAt(int i) {
        this.remainderAt = i;
    }

    public void setRemainderChat(int i) {
        this.remainderChat = i;
    }

    public void setStartTime(String str) {
        this.startTime = str;
    }

    public String toString() {
        return "LevelUsageModel{levelName='" + this.levelName + "', remainderAi=" + this.remainderAi + ", remainderAt=" + this.remainderAt + ", remainderChat=" + this.remainderChat + ", startTime='" + this.startTime + "', endTime='" + this.endTime + "', levelEndTime='" + this.levelEndTime + "', levelStartTime='" + this.levelStartTime + "'}";
    }
}
