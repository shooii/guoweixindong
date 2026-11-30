package cn.jiguang.ai;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import cn.jiguang.av.i;
import cn.jiguang.av.p;
import cn.jiguang.av.v;
import cn.jiguang.w.f;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e {
    private static List<String> a;

    static {
        ArrayList arrayList = new ArrayList();
        a = arrayList;
        arrayList.add("358673013795895");
        a.add("004999010640000");
        a.add("00000000000000");
        a.add("000000000000000");
    }

    public static String a(Context context) {
        String str = (String) cn.jiguang.e.b.a(context, cn.jiguang.e.a.au());
        if (!TextUtils.isEmpty(str)) {
            str = new String(Base64.decode(str, 2));
        }
        if (a(str)) {
            return str;
        }
        String strB = b(context);
        if (!TextUtils.isEmpty(strB)) {
            cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.au().a(Base64.encodeToString(strB.getBytes(), 2))});
        }
        return strB;
    }

    private static String b(Context context) {
        try {
            String str = a.a(context).p;
            if (a(str)) {
                return str;
            }
            String str2 = a.a(context).i;
            if (a(str2) && !"9774d56d682e549c".equals(str2.toLowerCase(Locale.getDefault()))) {
                return str2;
            }
            String strC = c(context);
            return a(strC) ? strC : "";
        } catch (Exception e) {
            f.d("UDIDUtils", "", e);
            String strD = d(context);
            return a(strD) ? strD : "";
        }
    }

    private static String c(Context context) {
        String strD = d(context);
        return strD == null ? " " : strD;
    }

    private static String d(Context context) {
        f.c("UDIDUtils", "Action:getSavedUuid");
        String str = (String) cn.jiguang.e.b.b(context, cn.jiguang.e.a.aK());
        if (!v.a(str)) {
            return str;
        }
        if (!cn.jiguang.av.a.d()) {
            return g(context);
        }
        String str2 = (String) cn.jiguang.e.b.a(context, cn.jiguang.e.a.av());
        if (TextUtils.isEmpty(str2)) {
            return (p.a(context, "android.permission.WRITE_EXTERNAL_STORAGE") && p.a(context, "android.permission.READ_EXTERNAL_STORAGE")) ? e(context) : g(context);
        }
        return str2;
    }

    private static String e(Context context) {
        String strF = f(context);
        File file = !v.a(strF) ? new File(strF) : null;
        String strC = i.c(file);
        if (!TextUtils.isEmpty(strC)) {
            cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.av().a(strC)});
            f.f("UDIDUtils", "Got sdcard file saved udid - " + strC);
            return strC;
        }
        String strK = v.k(UUID.nameUUIDFromBytes((System.currentTimeMillis() + "").getBytes()).toString());
        cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.av().a(strK)});
        i.b(file, strK);
        return strK;
    }

    private static String f(Context context) {
        String strG = cn.jiguang.av.a.g(context);
        if (TextUtils.isEmpty(strG)) {
            return null;
        }
        return strG + ".push_udid";
    }

    private static String g(Context context) {
        cn.jiguang.e.a<String> aVarAK = cn.jiguang.e.a.aK();
        String str = (String) cn.jiguang.e.b.b(context, aVarAK);
        if (str != null) {
            return str;
        }
        String string = UUID.randomUUID().toString();
        cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{aVarAK.a(string)});
        return string;
    }

    private static boolean a(String str) {
        if (!v.i(str) || str.length() < 10) {
            return false;
        }
        Iterator<String> it = a.iterator();
        while (it.hasNext()) {
            if (str.startsWith(it.next())) {
                return false;
            }
        }
        return true;
    }
}
