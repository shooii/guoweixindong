package net.bitdynamic.bitdynamicapp.model;

import defpackage.*;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class InterpretationModel implements Serializable {
    private static final long serialVersionUID = 1;
    private int duration;
    private int id;
    private String location;
    private String originLanguage;
    private String originSummary;
    private String originText;
    private long recordTime;
    private String topic;
    private String translateLanguage;
    private String translateSummary;
    private String translateText;

    public int getDuration() {
        return this.duration;
    }

    public int getId() {
        return this.id;
    }

    public String getLocation() {
        return this.location;
    }

    public String getOriginLanguage() {
        return this.originLanguage;
    }

    public String getOriginSummary() {
        return this.originSummary;
    }

    public String getOriginText() {
        return this.originText;
    }

    public long getRecordTime() {
        return this.recordTime;
    }

    public String getTopic() {
        return this.topic;
    }

    public String getTranslateLanguage() {
        return this.translateLanguage;
    }

    public String getTranslateSummary() {
        return this.translateSummary;
    }

    public String getTranslateText() {
        return this.translateText;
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

    public void setOriginLanguage(String str) {
        this.originLanguage = str;
    }

    public void setOriginSummary(String str) {
        this.originSummary = str;
    }

    public void setOriginText(String str) {
        this.originText = str;
    }

    public void setRecordTime(long j) {
        this.recordTime = j;
    }

    public void setTopic(String str) {
        this.topic = str;
    }

    public void setTranslateLanguage(String str) {
        this.translateLanguage = str;
    }

    public void setTranslateSummary(String str) {
        this.translateSummary = str;
    }

    public void setTranslateText(String str) {
        this.translateText = str;
    }

    public String toString() {
        return "InterpretationModel{id=" + this.id + ", originText='" + this.originText + "', translateText='" + this.translateText + "', originLanguage='" + this.originLanguage + "', translateLanguage='" + this.translateLanguage + "', location='" + this.location + "', recordTime=" + this.recordTime + ", duration=" + this.duration + '}';
    }
}
