package cn.jiguang.aj;

import android.content.Context;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b {
    private static a a;
    private static final Object b = new Object();

    public static void a(Context context) {
        synchronized (b) {
            a aVar = new a(10000L, false, new b$1(), context);
            a = aVar;
            aVar.start();
        }
    }

    private static void b(cn.jiguang.ak.a aVar) {
        cn.jiguang.ak.c cVar = new cn.jiguang.ak.c();
        cVar.a("ANR");
        h.a().a(new c(cVar, aVar, aVar.a(), true));
    }

    public static /* synthetic */ void a(cn.jiguang.ak.a aVar) {
        b(aVar);
    }
}
