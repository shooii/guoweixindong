package com.amap.api.mapcore2d;

import android.content.Context;
import cn.jpush.android.service.WakedResultReceiver;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class fg {
    private static WeakReference<fa> a;

    public static synchronized void a(ff ffVar, Context context) {
        Cdo.d().submit(new fg$1(context, ffVar));
    }

    private static void b(Context context, byte[] bArr) throws IOException {
        fa faVarA = fh.a(a);
        fh.a(context, faVarA, dm.h, 1000, 307200, WakedResultReceiver.WAKE_TYPE_KEY);
        if (faVarA.e == null) {
            faVarA.e = new dh();
        }
        try {
            fb.a(Integer.toString(new Random().nextInt(100)) + Long.toString(System.nanoTime()), bArr, faVarA);
        } catch (Throwable th) {
            Cdo.c(th, "stm", "wts");
        }
    }

    public static /* synthetic */ void a(Context context, byte[] bArr) throws IOException {
        b(context, bArr);
    }

    public static /* synthetic */ WeakReference a() {
        return a;
    }

    public static void a(Context context) {
        Cdo.d().submit(new fg$2(context));
    }
}
