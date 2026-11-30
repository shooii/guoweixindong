package cn.jiguang.internal;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class JNAction {
    public static native boolean a(String str, String str2);

    public static native boolean d(String str);

    public static native void i(String str, long j, int i);

    public static boolean load() {
        try {
            System.loadLibrary("jutils");
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean loadPath(String str) {
        try {
            System.load(str);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static native byte[] r(String str);

    public static native void s(String str, long j, int i, String str2);

    public static native String v();

    public static native boolean w(String str, String str2);
}
