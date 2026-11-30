package cn.jiguang.ae;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.av.n;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c {
    private static int a;
    private final Map<String, Integer> b;

    private c() {
        this.b = new HashMap();
    }

    public void a(Context context, int i) {
        String strA = n.a(context);
        boolean zEquals = "wifi".equals(strA);
        String strB = zEquals ? cn.jiguang.av.a.a().b(context, false) : "";
        boolean zIsEmpty = TextUtils.isEmpty(strB);
        if (!zEquals || !zIsEmpty) {
            this.b.put(strA + strB, Integer.valueOf(i));
        }
        if (zIsEmpty) {
            return;
        }
        cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.h(strB).a(Integer.valueOf(i))});
    }

    public int b(int i) {
        int i2 = a;
        if (i2 != 2 && i2 != 1) {
            if (i == 1) {
                return 1;
            }
            if (i == 2) {
                return 2;
            }
        }
        return i2;
    }

    public /* synthetic */ c(c$1 c_1) {
        this();
    }

    public static void a(int i) {
        if (i > 3 || i < 0) {
            return;
        }
        a = i;
    }

    public static c a() {
        return c$a.a();
    }
}
