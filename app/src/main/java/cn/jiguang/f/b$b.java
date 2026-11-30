package cn.jiguang.f;

import android.content.Context;
import android.os.Bundle;
import cn.jiguang.commons.p008j.c;
import cn.jiguang.commons.p008j.m;
import cn.jiguang.w.f;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b$b {
    public static Object a(int i, String str, Bundle bundle, Object... objArr) {
        f.c("JCommonHelper", "onEvent: " + i + ", action:" + str);
        return m.e(i, str, bundle, objArr);
    }

    public static Object a(Context context, int i, String str, Bundle bundle, Object... objArr) {
        f.c("JCommonHelper", "onEvent c: " + i + ", action:" + str);
        return m.e(context, i, str, bundle, objArr);
    }

    public static void a(c cVar) {
        m.a(cVar);
    }
}
