package cn.jiguang.ad;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.android.BuildConfig;
import cn.jiguang.av.t;
import cn.jiguang.av.v;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c {
    public static boolean a(Context context) {
        String strC = c(context);
        String strE = cn.jiguang.d.a.e(context);
        cn.jiguang.w.f.c("InitHelper", "appkey=" + strE + " last=" + strC);
        if (!v.a(strC) && !"null".equals(strC) && strC.equalsIgnoreCase(strE)) {
            return false;
        }
        cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.as().a(t.a(strE, cn.jiguang.a.a.j))});
        cn.jiguang.w.f.d("InitHelper", "We found the appKey is changed or register appkey is empty. Will re-register.");
        cn.jiguang.z.b.a(context);
        return true;
    }

    public static void b(Context context) {
        String str = (String) cn.jiguang.e.b.a(context, cn.jiguang.e.a.al());
        if (!TextUtils.isEmpty(str)) {
            str.startsWith("1.");
        }
        if (TextUtils.isEmpty(str) || !BuildConfig.VERSION_NAME.equals(str)) {
            cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.al().a(BuildConfig.VERSION_NAME)});
        }
    }

    private static String c(Context context) {
        String str = (String) cn.jiguang.e.b.a(context, cn.jiguang.e.a.as());
        if (!TextUtils.isEmpty(str)) {
            return t.b(str, cn.jiguang.a.a.j);
        }
        String str2 = (String) cn.jiguang.e.b.a(context, cn.jiguang.e.a.at());
        cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.as().a(t.a(str2, cn.jiguang.a.a.j))});
        cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.at().a("")});
        return str2;
    }
}
