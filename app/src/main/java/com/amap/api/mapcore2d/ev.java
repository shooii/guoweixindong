package com.amap.api.mapcore2d;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.amap.api.maps2d.AMapException;
import java.net.Proxy;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ev extends er {
    private static ev c;
    private fw d;
    private Handler e;

    private ev(boolean z, int i) {
        if (z) {
            try {
                this.d = fw.a(i);
            } catch (Throwable th) {
                Cdo.c(th, "NetManger", "NetManger1");
                th.printStackTrace();
                return;
            }
        }
        if (Looper.myLooper() == null) {
            this.e = new ev$a(Looper.getMainLooper(), null);
        } else {
            this.e = new ev$a();
        }
    }

    private static synchronized ev a(boolean z, int i) {
        try {
            ev evVar = c;
            if (evVar == null) {
                c = new ev(z, i);
            } else if (z && evVar.d == null) {
                evVar.d = fw.a(i);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return c;
    }

    public ey b(ew ewVar, boolean z) throws cp {
        try {
            c(ewVar);
            Proxy proxy = ewVar.e;
            if (proxy == null) {
                proxy = null;
            }
            return new eu(ewVar.c, ewVar.d, proxy, z).a(ewVar.h(), ewVar.n(), ewVar.m(), ewVar.f(), ewVar.g(), ewVar.o());
        } catch (cp e) {
            throw e;
        } catch (Throwable th) {
            th.printStackTrace();
            throw new cp(AMapException.ERROR_UNKNOWN);
        }
    }

    public byte[] d(ew ewVar) throws cp {
        try {
            ey eyVarB = b(ewVar, false);
            if (eyVarB != null) {
                return eyVarB.a;
            }
            return null;
        } catch (cp e) {
            throw e;
        } catch (Throwable unused) {
            throw new cp(AMapException.ERROR_UNKNOWN);
        }
    }

    public byte[] e(ew ewVar) throws cp {
        try {
            ey eyVarB = b(ewVar, true);
            if (eyVarB != null) {
                return eyVarB.a;
            }
            return null;
        } catch (cp e) {
            throw e;
        } catch (Throwable unused) {
            throw new cp(AMapException.ERROR_UNKNOWN);
        }
    }

    public static /* synthetic */ void a(ev evVar, ey eyVar, ex exVar) {
        evVar.a(eyVar, exVar);
    }

    public static ev a(boolean z) {
        return a(z, 5);
    }

    public static /* synthetic */ void a(ev evVar, cp cpVar, ex exVar) {
        evVar.a(cpVar, exVar);
    }

    private void a(cp cpVar, ex exVar) {
        ez ezVar = new ez();
        ezVar.a = cpVar;
        ezVar.b = exVar;
        Message messageObtain = Message.obtain();
        messageObtain.obj = ezVar;
        messageObtain.what = 1;
        this.e.sendMessage(messageObtain);
    }

    private void a(ey eyVar, ex exVar) {
        exVar.a(eyVar.b, eyVar.a);
        ez ezVar = new ez();
        ezVar.b = exVar;
        Message messageObtain = Message.obtain();
        messageObtain.obj = ezVar;
        messageObtain.what = 0;
        this.e.sendMessage(messageObtain);
    }

    @Override // com.amap.api.mapcore2d.er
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
            th.printStackTrace();
            Cdo.e().b(th, "NetManager", "makeSyncPostRequest");
            throw new cp(AMapException.ERROR_UNKNOWN);
        }
    }
}
