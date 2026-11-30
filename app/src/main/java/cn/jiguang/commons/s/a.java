package cn.jiguang.commons.s;

import android.content.Context;
import cn.jiguang.commons.L.ad;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class a {
    private static String a;
    private static String c;
    private static String d;

    private static Class a(Context context, String str) throws ClassNotFoundException {
        if (str == null || str.trim().length() == 0) {
            throw new ClassNotFoundException("class is empty");
        }
        boolean z = context != null;
        if (z) {
            try {
                return context.getClassLoader().loadClass(str);
            } catch (ClassNotFoundException e) {
                cn.jiguang.commons.w.a.f("IdProvider", "loadClass error, " + e.getMessage());
            }
        }
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e2) {
            cn.jiguang.commons.w.a.f("IdProvider", String.format("loadClass fail hasContext= %s, errMsg = %s", Boolean.valueOf(z), e2.getLocalizedMessage()));
            throw new ClassNotFoundException("loadClass fail ", e2);
        }
    }

    public static String a(Context context) {
        try {
            if (c == null) {
                d = "";
                a = "";
                c = "";
                Class clsA = a(context, ad.d("KIHhQylffktk79IAY9r8iabG5YlYSM/WswW6fWtc2r2WbTdKR65l5atPPp2u96wd"));
                Object objInvoke = clsA.getMethod(ad.d("Oi3ZFT8+schQHSyFZbsdUg=="), Context.class).invoke(clsA.newInstance(), context);
                if (objInvoke instanceof String) {
                    c = (String) objInvoke;
                }
            }
            return c;
        } catch (Throwable th) {
            cn.jiguang.commons.w.a.f("IdProvider", "getIds failed:" + th.getMessage());
            return "";
        }
    }
}
