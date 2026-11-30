package cn.jpush.android.m;

import cn.jiguang.internal.JConstants;
import cn.jpush.android.local.JPushConstants;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a {
    public static int a = 600;
    public static String b = "6.0.0";
    public static String c = "re";
    public static String d = "991dd917";
    public static final int e = JConstants.SDK_VERSION_INT;
    public static boolean f = false;

    public static boolean a() {
        try {
            return JPushConstants.THIRD_ENABLE;
        } catch (Throwable unused) {
            return true;
        }
    }
}
