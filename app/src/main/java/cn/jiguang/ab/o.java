package cn.jiguang.ab;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.util.Set;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class o implements Callable<l> {
    private final k a;
    private final p b;
    private final f c;
    private Set<String> d;
    private g e;

    public o(k kVar, g gVar, Set<String> set) {
        this.a = kVar;
        this.b = null;
        this.c = null;
        this.e = gVar;
        this.d = set;
    }

    private static void a(Context context, String str, String str2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str3 = (String) cn.jiguang.e.b.a(context, cn.jiguang.e.a.aC());
        String str4 = (String) cn.jiguang.e.b.a(context, cn.jiguang.e.a.aB());
        if (TextUtils.isEmpty(str4)) {
            cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.aB().a(str + "-sis-" + jCurrentTimeMillis)});
        } else {
            String[] strArrSplit = str4.split("-sis-");
            if (strArrSplit == null || strArrSplit.length <= 0) {
                cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.aB().a(str + "-sis-" + jCurrentTimeMillis)});
            } else if (!TextUtils.equals(strArrSplit[0], str)) {
                cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.aB().a(str + "-sis-" + jCurrentTimeMillis)});
            } else if (strArrSplit.length > 1 && g.b(strArrSplit[1])) {
                cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.aB().a(str + "-sis-" + jCurrentTimeMillis)});
            }
        }
        if (TextUtils.isEmpty(str3)) {
            cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.aC().a(str2 + "-sis-" + jCurrentTimeMillis)});
            return;
        }
        String[] strArrSplit2 = str3.split("-sis-");
        if (strArrSplit2 == null || strArrSplit2.length <= 0) {
            cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.aC().a(str2 + "-sis-" + jCurrentTimeMillis)});
            return;
        }
        if (!TextUtils.equals(strArrSplit2[0], str2)) {
            cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.aC().a(str2 + "-sis-" + jCurrentTimeMillis)});
            return;
        }
        if (strArrSplit2.length <= 1 || !g.b(strArrSplit2[1])) {
            return;
        }
        cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.aC().a(str2 + "-sis-" + jCurrentTimeMillis)});
    }

    @Override // java.util.concurrent.Callable
    public /* synthetic */ l call() {
        return a();
    }

    public o(k kVar, p pVar, f fVar) {
        this.a = kVar;
        this.b = pVar;
        this.c = fVar;
    }

    public l a(g gVar) {
        DatagramSocket datagramSocket;
        if (gVar == null || gVar.c == null) {
            return null;
        }
        try {
            datagramSocket = new DatagramSocket();
            try {
                if (!TextUtils.isEmpty(cn.jiguang.aa.a.l)) {
                    gVar.c = InetAddress.getByName(cn.jiguang.aa.a.l);
                }
                int i = cn.jiguang.aa.a.m;
                if (i > 0) {
                    gVar.b = i;
                }
                cn.jiguang.w.f.c("SisTask", "send sis:" + gVar.c + " port:" + gVar.b);
                Object[] objArrA = a(datagramSocket, gVar.c, gVar.b);
                Object obj = objArrA[0];
                if (obj instanceof l) {
                    boolean z = gVar.c instanceof Inet4Address;
                    this.a.a(z);
                    cn.jiguang.e.b.a(this.a.a, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.b(z).a(gVar.toString())});
                    p pVar = this.b;
                    if (pVar != null) {
                        pVar.a(objArrA[0]);
                    }
                    l lVar = (l) objArrA[0];
                    try {
                        datagramSocket.close();
                    } catch (Throwable unused) {
                    }
                    return lVar;
                }
                int iIntValue = ((Integer) obj).intValue();
                long jLongValue = ((Long) objArrA[1]).longValue();
                cn.jiguang.w.f.i("SisTask", "sis failed(" + iIntValue + "):" + gVar.c + " port:" + gVar.b);
                this.a.a(1, gVar.c.getHostAddress(), gVar.b, cn.jiguang.d.b.b(this.a.a), jLongValue, iIntValue);
                return null;
            } catch (Throwable th) {
                th = th;
                try {
                    cn.jiguang.w.f.i("SisTask", "sis e:" + th);
                    return null;
                } finally {
                    if (datagramSocket != null) {
                        try {
                            datagramSocket.close();
                        } catch (Throwable unused2) {
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            datagramSocket = null;
        }
    }

    private static void a(Context context, l lVar) {
        if (lVar == null || lVar.a()) {
            return;
        }
        String strA = g.a(lVar.a);
        String strA2 = g.a(lVar.b);
        String strA3 = cn.jiguang.av.n.a(context);
        cn.jiguang.w.f.c("SisTask", "updateSisInfo ips=" + strA + " sslIps=" + strA2 + " net=" + strA3);
        a(context, strA, strA2);
        cn.jiguang.e.a<String> aVarA = cn.jiguang.e.a.d(false).a(g.a(lVar.c));
        cn.jiguang.e.a<String> aVarA2 = cn.jiguang.e.a.d(true).a(g.a(lVar.d));
        cn.jiguang.e.a<String> aVarA3 = cn.jiguang.e.a.aG().a(g.a(lVar.e));
        cn.jiguang.e.a<String> aVarAJ = cn.jiguang.e.a.aJ();
        JSONObject jSONObject = lVar.f;
        cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{aVarA, aVarA2, aVarA3, aVarAJ.a(jSONObject != null ? jSONObject.toString() : null), cn.jiguang.e.a.aD().a(Boolean.valueOf(lVar.h)), cn.jiguang.e.a.aE().a(Long.valueOf(SystemClock.elapsedRealtime()))});
        cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.aw().a(strA3)});
        cn.jiguang.v.j.a(context, lVar.i);
    }

    public l a() {
        g gVarA;
        try {
            if (this.c != null) {
                gVarA = this.c.a(this.a.b());
            } else {
                gVarA = this.e;
            }
            return a(gVarA);
        } catch (Throwable th) {
            cn.jiguang.w.f.i("SisTask", "run e:" + th);
            return null;
        }
    }

    private Object[] a(DatagramSocket datagramSocket, InetAddress inetAddress, int i) throws Throwable {
        Object[] objArr = new Object[2];
        objArr[1] = 0;
        try {
            byte[] bArrA = this.a.a(this.d);
            String strB = cn.jiguang.al.d.a().b(inetAddress.getHostAddress(), i);
            cn.jiguang.al.c.a().b(inetAddress.getHostAddress() + ":" + i, "sis", bArrA.length);
            long jA = cn.jiguang.al.e.a(JConstants.getAppContext(), 4);
            DatagramPacket datagramPacket = new DatagramPacket(bArrA, bArrA.length, inetAddress, i);
            long jUptimeMillis = SystemClock.uptimeMillis();
            try {
                byte[] bArrA2 = c.a(datagramSocket, datagramPacket);
                cn.jiguang.al.e.a(JConstants.getAppContext(), 4, jA);
                cn.jiguang.al.c.a().c(inetAddress.getHostAddress() + ":" + i, "sis", bArrA2.length);
                objArr[1] = Long.valueOf(SystemClock.uptimeMillis() - jUptimeMillis);
                try {
                    l lVar = new l(new String(c.a(bArrA2)));
                    if (lVar.a()) {
                        objArr[0] = 6;
                        cn.jiguang.al.d.a().c(strB, 6);
                        return objArr;
                    }
                    cn.jiguang.al.d.a().c(strB, 0);
                    a(this.a.a, lVar);
                    lVar.g = new g(inetAddress, i);
                    objArr[0] = lVar;
                    return objArr;
                } catch (cn.jiguang.ad.e e) {
                    objArr[0] = Integer.valueOf(e.a());
                    cn.jiguang.al.d.a().c(strB, e.a());
                    return objArr;
                }
            } catch (Exception unused) {
                cn.jiguang.al.e.a(JConstants.getAppContext(), 4, jA, 3, "");
                cn.jiguang.al.d.a().c(strB, 3);
                objArr[0] = 3;
                objArr[1] = Long.valueOf(SystemClock.uptimeMillis() - jUptimeMillis);
                return objArr;
            }
        } catch (cn.jiguang.ad.e e2) {
            objArr[0] = Integer.valueOf(e2.a());
            return objArr;
        }
    }
}
