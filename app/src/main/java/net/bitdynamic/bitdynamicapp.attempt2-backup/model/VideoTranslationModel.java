package net.bitdynamic.bitdynamicapp.model;

import defpackage.*;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class VideoTranslationModel implements Serializable {
    private static final long serialVersionUID = 1;
    private int dataType;
    private int duration;
    private int id;
    private String location;
    private String name;
    private String originLanguage;
    private String originText;
    private long recordTime;
    private String title;
    private String translateLanguage;
    private String translateText;

    public int getDataType() {
        return this.dataType;
    }

    public int getDuration() {
        return this.duration;
    }

    public int getId() {
        return this.id;
    }

    public String getLocation() {
        return this.location;
    }

    public String getName() {
        return this.name;
    }

    public String getOriginLanguage() {
        return this.originLanguage;
    }

    public String getOriginText() {
        return this.originText;
    }

    public long getRecordTime() {
        return this.recordTime;
    }

    public String getTitle() {
        return this.title;
    }

    public String getTranslateLanguage() {
        return this.translateLanguage;
    }

    public String getTranslateText() {
        return this.translateText;
    }

    public void setDataType(int i) {
        this.dataType = i;
    }

    public void setDuration(int i) {
        this.duration = i;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setLocation(String str) {
        this.location = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setOriginLanguage(String str) {
        this.originLanguage = str;
    }

    public void setOriginText(String str) {
        this.originText = str;
    }

    public void setRecordTime(long j) {
        this.recordTime = j;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setTranslateLanguage(String str) {
        this.translateLanguage = str;
    }

    public void setTranslateText(String str) {
        this.translateText = str;
    }

    public String toString() {
        return "VideoTranslationModel{id=" + this.id + ", title='" + this.title + "', name='" + this.name + "', originText='" + this.originText + "', translateText='" + this.translateText + "', originLanguage='" + this.originLanguage + "', translateLanguage='" + this.translateLanguage + "', location='" + this.location + "', recordTime=" + this.recordTime + ", duration=" + this.duration + ", dataType=" + this.dataType + '}';
    }
}
