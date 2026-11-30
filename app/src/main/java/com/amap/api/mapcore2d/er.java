package com.amap.api.mapcore2d;

import com.amap.api.maps2d.AMapException;
import java.net.Proxy;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class er {
    public static int a = 0;
    public static String b = "";
    private static er c;

    public ey a(ew ewVar, boolean z) throws cp {
        try {
            c(ewVar);
            Proxy proxy = ewVar.e;
            if (proxy == null) {
                proxy = null;
            }
            return new eu(ewVar.c, ewVar.d, proxy, z).a(ewVar.l(), ewVar.n(), ewVar.m(), ewVar.f(), ewVar.p(), ewVar.o());
        } catch (cp e) {
            throw e;
        } catch (Throwable th) {
            th.printStackTrace();
            throw new cp(AMapException.ERROR_UNKNOWN);
        }
    }

    public byte[] b(ew ewVar) throws cp {
        try {
            ey eyVarA = a(ewVar, false);
            if (eyVarA != null) {
                return eyVarA.a;
            }
            return null;
        } catch (cp e) {
            throw e;
        } catch (Throwable th) {
            dl.a(th, "bm", "msp");
            throw new cp(AMapException.ERROR_UNKNOWN);
        }
    }

    public void c(ew ewVar) throws cp {
        if (ewVar == null) {
            throw new cp("requeust is null");
        }
        if (ewVar.h() == null || "".equals(ewVar.h())) {
            throw new cp("request url is empty");
        }
    }

    public byte[] a(ew ewVar) throws cp {
        try {
            ey eyVarA = a(ewVar, true);
            if (eyVarA != null) {
                return eyVarA.a;
            }
            return null;
        } catch (cp e) {
            throw e;
        } catch (Throwable unused) {
            throw new cp(AMapException.ERROR_UNKNOWN);
        }
    }

    public static er a() {
        er erVar = c;
        if (erVar != null) {
            return erVar;
        }
        er erVar2 = new er();
        c = erVar2;
        return erVar2;
    }
}
