package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class BaseLibrary$Params extends BaseLibrary$BaseParams {
    private BaseLibrary$Params(BaseLibrary$Params$Builder baseLibrary$Params$Builder) {
        this.appId = baseLibrary$Params$Builder.appId;
        this.apiKey = baseLibrary$Params$Builder.apiKey;
        this.apiSecret = baseLibrary$Params$Builder.apiSecret;
        this.authType = baseLibrary$Params$Builder.authType;
        this.licenseFile = baseLibrary$Params$Builder.licenseFile;
        this.workDir = baseLibrary$Params$Builder.workDir;
        this.logOpen = baseLibrary$Params$Builder.logOpen;
        this.iLogOpen = baseLibrary$Params$Builder.iLogOpen;
        this.iLogMaxCount = baseLibrary$Params$Builder.iLogMaxCount;
        this.iLogMaxSize = baseLibrary$Params$Builder.iLogMaxSize;
        this.customDeviceId = baseLibrary$Params$Builder.customDeviceId;
        this.batchID = baseLibrary$Params$Builder.batchID;
        this.resDir = baseLibrary$Params$Builder.resDir;
        this.cfgFile = baseLibrary$Params$Builder.cfgFile;
        this.authInterval = baseLibrary$Params$Builder.authInterval;
        this.recordOpen = baseLibrary$Params$Builder.recordOpen;
        this.ability = baseLibrary$Params$Builder.ability;
        this.apiType = baseLibrary$Params$Builder.apiType;
    }

    public static BaseLibrary$Params$Builder builder() {
        return new BaseLibrary$Params$Builder();
    }

    public String getAbility() {
        return this.ability;
    }

    public String getApiKey() {
        return this.apiKey;
    }

    public String getApiSecret() {
        return this.apiSecret;
    }

    public int getApiType() {
        return this.apiType;
    }

    public String getAppId() {
        return this.appId;
    }

    public int getAuthInterval() {
        return this.authInterval;
    }

    public int getAuthType() {
        return this.authType;
    }

    public String getBatchID() {
        return this.batchID;
    }

    public String getCfgFile() {
        return this.cfgFile;
    }

    public String getCustomDeviceId() {
        return this.customDeviceId;
    }

    public String getLicenseFile() {
        return this.licenseFile;
    }

    public String getResDir() {
        return this.resDir;
    }

    public String getWorkDir() {
        return this.workDir;
    }

    public int getiLogMaxCount() {
        return this.iLogMaxCount;
    }

    public long getiLogMaxSize() {
        return this.iLogMaxSize;
    }

    public boolean isLogOpen() {
        return this.logOpen;
    }

    public boolean isRecordOpen() {
        return this.recordOpen;
    }

    public boolean isiLogOpen() {
        return this.iLogOpen;
    }

    public /* synthetic */ BaseLibrary$Params(BaseLibrary$Params$Builder baseLibrary$Params$Builder, BaseLibrary$1 baseLibrary$1) {
        this(baseLibrary$Params$Builder);
    }
}
