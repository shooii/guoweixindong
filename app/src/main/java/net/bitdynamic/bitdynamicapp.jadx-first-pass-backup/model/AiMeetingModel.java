package net.bitdynamic.bitdynamicapp.model;

import defpackage.*;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AiMeetingModel implements Serializable {
    private static final long serialVersionUID = 1;
    private String content;
    private int duration;
    private String fileName;
    private int id;
    private String imgUrlList;
    private String language;
    private String location;
    private String summary;
    private long time;
    private String title;

    public AiMeetingModel(String str, String str2, long j) {
        this.title = str;
        this.content = str2;
        this.time = j;
    }

    public String getContent() {
        return this.content;
    }

    public int getDuration() {
        return this.duration;
    }

    public String getFileName() {
        return this.fileName;
    }

    public int getId() {
        return this.id;
    }

    public String getImgUrlList() {
        return this.imgUrlList;
    }

    public String getLanguage() {
        return this.language;
    }

    public String getLocation() {
        return this.location;
    }

    public String getSummary() {
        return this.summary;
    }

    public long getTime() {
        return this.time;
    }

    public String getTitle() {
        return this.title;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setDuration(int i) {
        this.duration = i;
    }

    public void setFileName(String str) {
        this.fileName = str;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setImgUrlList(String str) {
        this.imgUrlList = str;
    }

    public void setLanguage(String str) {
        this.language = str;
    }

    public void setLocation(String str) {
        this.location = str;
    }

    public void setSummary(String str) {
        this.summary = str;
    }

    public void setTime(long j) {
        this.time = j;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        return "AiMeetingModel{id=" + this.id + ", title='" + this.title + "', content='" + this.content + "', language='" + this.language + "', time=" + this.time + ", fileName='" + this.fileName + "', duration=" + this.duration + ", summary=" + this.summary + ", location='" + this.location + "', imgUrlList='" + this.imgUrlList + "'}";
    }
}
