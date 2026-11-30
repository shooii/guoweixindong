package com.umeng.analytics.process;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.umeng.commonsdk.service.UMGlobalContext;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class c$a {
    private AtomicInteger a = new AtomicInteger();
    private SQLiteOpenHelper b;
    private SQLiteDatabase c;

    private c$a() {
    }

    public synchronized SQLiteDatabase a() {
        try {
            if (this.a.incrementAndGet() == 1) {
                this.c = this.b.getWritableDatabase();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.c;
    }

    public synchronized void b() {
        try {
            if (this.a.decrementAndGet() == 0) {
                this.c.close();
            }
        } catch (Throwable unused) {
        }
    }

    public static c$a a(Context context, String str) {
        Context appContext = UMGlobalContext.getAppContext(context);
        c$a c_a = new c$a();
        c_a.b = b.a(appContext, str);
        return c_a;
    }
}
