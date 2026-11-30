package net.bitdynamic.bitdynamicapp.model;

import defpackage.*;
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class XunfeiKeyModel {
    private String apiKey;
    private String apiSecret;
    private String appId;
    private int id;
    private String identifyCode;
    private String language;
    private String speaker;
    private String translateCode;

    public String getApiKey() {
        return this.apiKey;
    }

    public String getApiSecret() {
        return this.apiSecret;
    }

    public String getAppId() {
        return this.appId;
    }

    public int getId() {
        return this.id;
    }

    public String getIdentifyCode() {
        return this.identifyCode;
    }

    public String getLanguage() {
        return this.language;
    }

    public String getSpeaker() {
        return this.speaker;
    }

    public String getTranslateCode() {
        return this.translateCode;
    }

    public void setApiKey(String str) {
        this.apiKey = str;
    }

    public void setApiSecret(String str) {
        this.apiSecret = str;
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setIdentifyCode(String str) {
        this.identifyCode = str;
    }

    public void setLanguage(String str) {
        this.language = str;
    }

    public void setSpeaker(String str) {
        this.speaker = str;
    }

    public void setTranslateCode(String str) {
        this.translateCode = str;
    }

    public String toString() {
        return "XunfeiKeyModel{id='" + this.id + "', appId='" + this.appId + "', apiKey='" + this.apiKey + "', apiSecret='" + this.apiSecret + "', speaker='" + this.speaker + "', language='" + this.language + "', identifyCode='" + this.identifyCode + "', translateCode='" + this.translateCode + "'}";
    }
}
