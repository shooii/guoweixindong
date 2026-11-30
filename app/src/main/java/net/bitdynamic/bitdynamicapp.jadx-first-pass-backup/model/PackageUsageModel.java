package net.bitdynamic.bitdynamicapp.model;

import defpackage.*;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class PackageUsageModel implements Serializable {
    private String serviceType;
    private String sourceLanguage;
    private String targetLanguage;
    private int useTranscriptionSpeechText;
    private int usedChatsNum;
    private int usedTranslateDuration;

    public String getServiceType() {
        return this.serviceType;
    }

    public String getSourceLanguage() {
        return this.sourceLanguage;
    }

    public String getTargetLanguage() {
        return this.targetLanguage;
    }

    public int getUseTranscriptionSpeechText() {
        return this.useTranscriptionSpeechText;
    }

    public int getUsedChatsNum() {
        return this.usedChatsNum;
    }

    public int getUsedTranslateDuration() {
        return this.usedTranslateDuration;
    }

    public void setServiceType(String str) {
        this.serviceType = str;
    }

    public void setSourceLanguage(String str) {
        this.sourceLanguage = str;
    }

    public void setTargetLanguage(String str) {
        this.targetLanguage = str;
    }

    public void setUseTranscriptionSpeechText(int i) {
        this.useTranscriptionSpeechText = i;
    }

    public void setUsedChatsNum(int i) {
        this.usedChatsNum = i;
    }

    public void setUsedTranslateDuration(int i) {
        this.usedTranslateDuration = i;
    }

    public String toString() {
        return "PackageUsageModel{usedTranslateDuration=" + this.usedTranslateDuration + ", usedChatsNum=" + this.usedChatsNum + ", useTranscriptionSpeechText=" + this.useTranscriptionSpeechText + ", serviceType='" + this.serviceType + "', sourceLanguage='" + this.sourceLanguage + "', targetLanguage='" + this.targetLanguage + "'}";
    }
}
