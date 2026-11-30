package cn.jiguang.commons.L;

import android.content.Context;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class h {
    private static final AtomicReference a = new AtomicReference();

    public static Context a(Context context) {
        AtomicReference atomicReference = a;
        Context context2 = (Context) atomicReference.get();
        if (context2 != null) {
            return context2;
        }
        Context applicationContext = context != null ? context.getApplicationContext() : x.e();
        atomicReference.set(applicationContext);
        return applicationContext;
    }

    public static Context a() {
        return a(null);
    }
}
