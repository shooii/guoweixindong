package cn.jiguang.av;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class o {
    private static HashMap<String, HashMap<Integer, PackageInfo>> a;
    private static String b;
    private static int c;
    private static final HashMap<Integer, PackageInfo> d;
    private static int e;

    static {
        HashMap<String, HashMap<Integer, PackageInfo>> map = new HashMap<>();
        a = map;
        map.put("com.huawei.hwid", null);
        b = "";
        c = Integer.MIN_VALUE;
        d = new HashMap<>();
        e = 0;
    }

    public static String a(Context context) {
        if (!TextUtils.isEmpty(b)) {
            return b;
        }
        String packageName = context.getPackageName();
        b = packageName;
        return packageName;
    }

    public static PackageInfo a(Context context, String str, int i) {
        return cn.jiguang.f.b.a(str, i);
    }

    public static PackageInfo a(Context context, int i) {
        return a(context, a(context), i);
    }
}
