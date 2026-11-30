package cn.jpush.android.data;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class JPushConfigEx extends JPushConfig {
    private String a;
    private String b;
    private String c;
    private String d;

    public JPushConfigEx(JPushConfig jPushConfig) {
        setjAppKey(jPushConfig.getjAppKey());
        setMzAppId(jPushConfig.getMzAppId());
        setMzAppKey(jPushConfig.getMzAppKey());
        setOppoAppId(jPushConfig.getOppoAppId());
        setOppoAppKey(jPushConfig.getOppoAppKey());
        setOppoAppSecret(jPushConfig.getOppoAppSecret());
        setXmAppId(jPushConfig.getXmAppId());
        setXmAppKey(jPushConfig.getXmAppKey());
    }

    public String getHonorAppId() {
        return this.b;
    }

    public String getHwAppId() {
        return this.a;
    }

    public String getVivoAppId() {
        return this.d;
    }

    public String getVivoAppKey() {
        return this.c;
    }

    public void setHonorAppId(String str) {
        this.b = str;
    }

    public void setHwAppId(String str) {
        this.a = str;
    }

    public void setVivoAppId(String str) {
        this.d = str;
    }

    public void setVivoAppKey(String str) {
        this.c = str;
    }

    public JPushConfigEx() {
    }
}
