package com.bluetrum.devicemanager;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.bluetrum.devicemanager.db.BlockRecord;
import com.bluetrum.devicemanager.db.BlockRecordDao;
import defpackage.r84;
import defpackage.v84;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
abstract class ABBlockDb extends v84 {
    public static volatile ABBlockDb a;
    public static final ExecutorService b = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors());

    public ABBlockDb() {
        new Handler(Looper.getMainLooper());
    }

    public static ABBlockDb a(Context context) {
        if (a == null) {
            synchronized (ABBlockDb.class) {
                try {
                    if (a == null) {
                        a = (ABBlockDb) r84.a(context.getApplicationContext(), ABBlockDb.class, "ab_block_database.db").b().c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    public abstract BlockRecordDao a();

    public final /* synthetic */ void b(String str, long j) {
        a().insertBlockRecord(new BlockRecord(str, j));
    }

    public final /* synthetic */ void c(String str, long j) {
        a().updateBlockTime(str, j);
    }

    public final void d(String str, long j) {
        b.execute(new g(this, str, j));
    }

    public final /* synthetic */ void b(String str) {
        a().deleteBlockRecord(str);
    }

    public final void a(String str, long j) {
        b.execute(new i(this, str, j));
    }

    public final void a(String str) {
        b.execute(new h(this, str));
    }
}
