package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class BaseLibrary$BaseParams {
    protected String ability;
    protected String apiKey;
    protected String apiSecret;
    protected String appId;
    protected String cfgFile;
    protected String licenseFile;
    protected String workDir;
    protected int authType = BaseLibrary$AuthType.DEVICE.getValue();
    protected boolean logOpen = false;
    protected boolean iLogOpen = true;
    protected int iLogMaxCount = 20;
    protected int iLogMaxSize = 1048576;
    protected boolean recordOpen = false;
    protected String customDeviceId = "";
    protected String batchID = "";
    protected String resDir = "";
    protected int authInterval = 1800;
    protected int apiType = 0;
}
