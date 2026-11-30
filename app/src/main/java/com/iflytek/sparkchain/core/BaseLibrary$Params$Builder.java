package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class BaseLibrary$Params$Builder extends BaseLibrary$BaseParams {
    public BaseLibrary$Params$Builder ability(String str) {
        this.ability = str;
        return this;
    }

    public BaseLibrary$Params$Builder apiKey(String str) {
        this.apiKey = str;
        return this;
    }

    public BaseLibrary$Params$Builder apiSecret(String str) {
        this.apiSecret = str;
        return this;
    }

    public BaseLibrary$Params$Builder apiType(int i) {
        this.apiType = i;
        return this;
    }

    public BaseLibrary$Params$Builder appId(String str) {
        this.appId = str;
        return this;
    }

    public BaseLibrary$Params$Builder authInterval(int i) {
        this.authInterval = i;
        return this;
    }

    public BaseLibrary$Params$Builder authType(BaseLibrary$AuthType baseLibrary$AuthType) {
        this.authType = baseLibrary$AuthType.getValue();
        return this;
    }

    public BaseLibrary$Params$Builder batchID(String str) {
        this.batchID = str;
        return this;
    }

    public BaseLibrary$Params build() {
        return new BaseLibrary$Params(this, null);
    }

    public BaseLibrary$Params$Builder cfgFile(String str) {
        this.cfgFile = str;
        return this;
    }

    public BaseLibrary$Params$Builder customDeviceId(String str) {
        this.customDeviceId = str;
        return this;
    }

    public BaseLibrary$Params$Builder iLogMaxCount(int i) {
        this.iLogMaxCount = i;
        return this;
    }

    public BaseLibrary$Params$Builder iLogMaxSize(int i) {
        this.iLogMaxSize = i;
        return this;
    }

    public BaseLibrary$Params$Builder iLogOpen(boolean z) {
        this.iLogOpen = z;
        return this;
    }

    public BaseLibrary$Params$Builder licenseFile(String str) {
        this.licenseFile = str;
        return this;
    }

    @Deprecated
    public BaseLibrary$Params$Builder logOpen(boolean z) {
        this.logOpen = z;
        return this;
    }

    public BaseLibrary$Params$Builder recordOpen(boolean z) {
        this.recordOpen = z;
        return this;
    }

    public BaseLibrary$Params$Builder resDir(String str) {
        this.resDir = str;
        return this;
    }

    public BaseLibrary$Params$Builder workDir(String str) {
        this.workDir = str;
        return this;
    }
}
