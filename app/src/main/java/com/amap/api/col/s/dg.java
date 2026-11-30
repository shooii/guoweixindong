package com.amap.api.col.s;

import android.os.SystemClock;
import android.text.TextUtils;
import com.amap.api.maps2d.AMapException;
import java.net.URL;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class dg {
    public static int a = 0;
    public static String b = "";
    public static HashMap<String, String> c;
    public static HashMap<String, String> d;
    public static HashMap<String, String> e;
    private static dg f;

    public dg() {
        bs.d();
    }

    public static int a(dm dmVar, long j) {
        try {
            d(dmVar);
            long jElapsedRealtime = 0;
            if (j != 0) {
                jElapsedRealtime = SystemClock.elapsedRealtime() - j;
            }
            int iM = dmVar.m();
            if (dmVar.o() != dm$a.FIX && dmVar.o() != dm$a.SINGLE) {
                long j2 = iM;
                if (jElapsedRealtime < j2) {
                    long j3 = j2 - jElapsedRealtime;
                    if (j3 >= 1000) {
                        return (int) j3;
                    }
                }
                return Math.min(1000, dmVar.m());
            }
            return iM;
        } catch (Throwable unused) {
            return 5000;
        }
    }

    public static boolean b(dm dmVar) throws bq {
        d(dmVar);
        try {
            String strA = dmVar.a();
            if (TextUtils.isEmpty(strA)) {
                return false;
            }
            String host = new URL(strA).getHost();
            if (!TextUtils.isEmpty(dmVar.i())) {
                host = dmVar.i();
            }
            return bs.d(host);
        } catch (Throwable unused) {
            return true;
        }
    }

    public static boolean c(dm dmVar) throws bq {
        d(dmVar);
        try {
            if (!b(dmVar)) {
                return true;
            }
            if (dmVar.h().equals(dmVar.a()) || dmVar.o() == dm$a.SINGLE || !bs.h) {
                return false;
            }
        } catch (Throwable unused) {
        }
        return true;
    }

    @Deprecated
    private static dn d(dm dmVar, boolean z) throws bq {
        byte[] bArr;
        d(dmVar);
        dmVar.a(z ? dm$c.HTTPS : dm$c.HTTP);
        dn dnVarA = null;
        long jElapsedRealtime = 0;
        boolean z2 = false;
        if (b(dmVar)) {
            boolean zC = c(dmVar);
            try {
                jElapsedRealtime = SystemClock.elapsedRealtime();
                dnVarA = a(dmVar, a(dmVar, zC), c(dmVar, zC));
            } catch (bq e2) {
                if ((e2.f() == 21 && dmVar.o() == dm$a.INTERRUPT_IO) || !zC) {
                    throw e2;
                }
                z2 = true;
            }
        }
        return (dnVarA == null || (bArr = dnVarA.a) == null || bArr.length <= 0) ? a(dmVar, b(dmVar, z2), a(dmVar, jElapsedRealtime)) : dnVarA;
    }

    public static int c(dm dmVar, boolean z) {
        try {
            d(dmVar);
            int iM = dmVar.m();
            int i = bs.e;
            return (dmVar.o() == dm$a.FIX || dmVar.o() == dm$a.SINGLE || iM < i || !z) ? iM : i;
        } catch (Throwable unused) {
            return 5000;
        }
    }

    public static dm$b b(dm dmVar, boolean z) {
        if (dmVar.o() == dm$a.FIX) {
            return z ? dm$b.FIX_DEGRADE_BYERROR : dm$b.FIX_DEGRADE_ONLY;
        }
        return z ? dm$b.DEGRADE_BYERROR : dm$b.DEGRADE_ONLY;
    }

    public static dn a(dm dmVar) throws bq {
        return d(dmVar, dmVar.r());
    }

    private static dn a(dm dmVar, dm$b dm_b, int i) throws bq {
        try {
            d(dmVar);
            dmVar.a(dm_b);
            dmVar.c(i);
            return new dj().b(dmVar);
        } catch (bq e2) {
            throw e2;
        } catch (Throwable th) {
            th.printStackTrace();
            throw new bq(AMapException.ERROR_UNKNOWN);
        }
    }

    public static dm$b a(dm dmVar, boolean z) {
        if (dmVar.o() == dm$a.FIX) {
            return dm$b.FIX_NONDEGRADE;
        }
        if (dmVar.o() == dm$a.SINGLE) {
            return dm$b.NEVER_GRADE;
        }
        return z ? dm$b.FIRST_NONDEGRADE : dm$b.NEVER_GRADE;
    }

    public static dg a() {
        dg dgVar = f;
        if (dgVar != null) {
            return dgVar;
        }
        dg dgVar2 = new dg();
        f = dgVar2;
        return dgVar2;
    }

    public static void d(dm dmVar) throws bq {
        if (dmVar != null) {
            if (dmVar.h() == null || "".equals(dmVar.h())) {
                throw new bq("request url is empty");
            }
            return;
        }
        throw new bq("requeust is null");
    }
}
