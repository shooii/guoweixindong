package com.amap.api.col.s;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.amap.api.maps2d.AMapException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class dl extends dg {
    private static dl f;
    private Handler g;

    private dl() {
        try {
            if (Looper.myLooper() == null) {
                this.g = new dl$a(Looper.getMainLooper(), (byte) 0);
            } else {
                this.g = new dl$a();
            }
        } catch (Throwable th) {
            cs.c(th, "NetManger", "NetManger1");
            th.printStackTrace();
        }
    }

    private static dn a(dm dmVar, dm$b dm_b, int i) throws bq {
        try {
            dg.d(dmVar);
            dmVar.a(dm_b);
            dmVar.c(i);
            return new dj().a(dmVar);
        } catch (bq e) {
            throw e;
        } catch (Throwable th) {
            th.printStackTrace();
            throw new bq(AMapException.ERROR_UNKNOWN);
        }
    }

    public static dl b() {
        return c();
    }

    private static synchronized dl c() {
        try {
            if (f == null) {
                f = new dl();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return f;
    }

    @Deprecated
    private static dn d(dm dmVar, boolean z) throws bq {
        byte[] bArr;
        dg.d(dmVar);
        dmVar.a(z ? dm$c.HTTPS : dm$c.HTTP);
        dn dnVarA = null;
        long jElapsedRealtime = 0;
        boolean z2 = false;
        if (dg.b(dmVar)) {
            boolean zC = dg.c(dmVar);
            try {
                jElapsedRealtime = SystemClock.elapsedRealtime();
                dnVarA = a(dmVar, dg.a(dmVar, zC), dg.c(dmVar, zC));
            } catch (bq e) {
                if ((e.f() == 21 && dmVar.o() == dm$a.INTERRUPT_IO) || !zC) {
                    throw e;
                }
                z2 = true;
            }
        }
        return (dnVarA == null || (bArr = dnVarA.a) == null || bArr.length <= 0) ? a(dmVar, dg.b(dmVar, z2), dg.a(dmVar, jElapsedRealtime)) : dnVarA;
    }

    public static dn e(dm dmVar) throws bq {
        return d(dmVar, dmVar.r());
    }
}
