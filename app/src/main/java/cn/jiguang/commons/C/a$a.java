package cn.jiguang.commons.C;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public /* synthetic */ class a$a {
    static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[a$g.values().length];
        a = iArr;
        try {
            iArr[a$g.LIGHT_TASK.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[a$g.APP_COLLECTION.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[a$g.NETWORK.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[a$g.DEVICE_INFO.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
