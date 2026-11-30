package cn.jiguang.av;

import android.content.Context;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c {
    private static final AtomicReference<Context> a = new AtomicReference<>();

    public static Context a(Context context) {
        AtomicReference<Context> atomicReference = a;
        Context context2 = atomicReference.get();
        if (context2 != null) {
            return context2;
        }
        Context applicationContext = context != null ? context.getApplicationContext() : r.a();
        atomicReference.set(applicationContext);
        return applicationContext;
    }

    public static Context a() {
        return a(null);
    }
}
