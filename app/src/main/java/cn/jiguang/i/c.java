package cn.jiguang.i;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c {
    private static c d = new c();
    private String a;
    private String b;
    private String c;

    private c() {
    }

    public String a(Context context) {
        if (!TextUtils.isEmpty(this.a)) {
            return this.a;
        }
        String str = (String) cn.jiguang.e.b.a(context, cn.jiguang.e.a.aS());
        this.a = str;
        if (!TextUtils.isEmpty(str)) {
            return this.a;
        }
        this.a = cn.jiguang.f.b.c();
        cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.aS().a(this.a)});
        return this.a;
    }

    public String b(Context context) {
        if (!TextUtils.isEmpty(this.b)) {
            return this.b;
        }
        String str = (String) cn.jiguang.e.b.a(context, cn.jiguang.e.a.aT());
        this.b = str;
        if (!TextUtils.isEmpty(str)) {
            return this.b;
        }
        this.b = cn.jiguang.f.b.r();
        cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.aT().a(this.b)});
        return this.b;
    }

    public String c(Context context) {
        if (!TextUtils.isEmpty(this.c)) {
            return this.c;
        }
        String str = (String) cn.jiguang.e.b.a(context, cn.jiguang.e.a.aU());
        this.c = str;
        if (!TextUtils.isEmpty(str)) {
            return this.c;
        }
        this.c = cn.jiguang.f.b.u();
        cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.aU().a(this.c)});
        return this.c;
    }

    public /* synthetic */ c(c$1 c_1) {
        this();
    }

    public static c a() {
        return c$a.a();
    }
}
