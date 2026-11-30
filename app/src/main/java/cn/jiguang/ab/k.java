package cn.jiguang.ab;

import android.content.Context;
import android.os.Bundle;
import cn.jiguang.av.w;
import cn.jiguang.av.x;
import cn.jiguang.internal.JConstants;
import com.umeng.commonsdk.deeplink.DeepLinkPresetEvent;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONArray;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class k {
    Context a;
    public final LinkedList<m> b;
    private int c = 0;
    private byte[] d;
    private int e;

    public k(Context context) {
        this.a = context;
        this.b = m.a((String) cn.jiguang.e.b.a(context, cn.jiguang.e.a.ax()));
    }

    private synchronized void a(m mVar) {
        try {
            this.b.add(mVar);
            cn.jiguang.w.f.c("SisConnContext", "addSisReportInfo:" + mVar.a().toString());
            while (this.b.size() > 30) {
                this.b.removeFirst();
            }
            JSONArray jSONArray = new JSONArray();
            Iterator<m> it = this.b.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().a());
            }
            cn.jiguang.e.b.a(this.a, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.ax().a(jSONArray.toString())});
        } catch (Throwable th) {
            throw th;
        }
    }

    public int b() {
        this.c = 3;
        int iB = cn.jiguang.av.b.e(this.a) ? 3 : cn.jiguang.ae.c.a().b(this.c);
        cn.jiguang.w.f.c("SisConnContext", "ipvsupport=" + this.c + ", prefer=" + iB);
        return iB;
    }

    private n a(int i) {
        double d;
        long j;
        double d2;
        String strE = cn.jiguang.d.a.e(this.a);
        long jF = cn.jiguang.d.a.f(this.a);
        String strA = w.a(this.a, false);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Object objA = cn.jiguang.i.a.a(this.a, "get_loc_info", null);
        double d3 = 200.0d;
        if (objA instanceof Bundle) {
            try {
                Bundle bundle = (Bundle) objA;
                double d4 = bundle.getDouble("lat");
                try {
                    d3 = bundle.getDouble("lot");
                    j = bundle.getLong(DeepLinkPresetEvent.UMEventParamTime);
                    d2 = d4;
                } catch (Throwable unused) {
                    d = d3;
                    d3 = d4;
                    double d5 = d;
                    j = jCurrentTimeMillis;
                    d2 = d3;
                    d3 = d5;
                }
            } catch (Throwable unused2) {
                d = 200.0d;
            }
        } else {
            j = jCurrentTimeMillis;
            d2 = 200.0d;
        }
        return new n(i, strE, cn.jiguang.a.a.c, jF, strA, d2, d3, j).a(c.f(this.a) ? cn.jiguang.v.j.b() : 0);
    }

    public void a(int i, String str, int i2, long j, long j2, int i3) {
        if (g.a(str, i2)) {
            m mVar = new m();
            mVar.a = cn.jiguang.d.a.e(this.a);
            mVar.b = i;
            mVar.c = new g(str, i2);
            mVar.e = j;
            mVar.f = j2;
            mVar.k = i3;
            mVar.g = cn.jiguang.av.n.b(this.a);
            mVar.d = cn.jiguang.d.a.f(this.a);
            mVar.h = 200.0d;
            mVar.i = 200.0d;
            mVar.j = System.currentTimeMillis();
            Object objA = cn.jiguang.i.a.a(this.a, "get_loc_info", null);
            if (objA instanceof Bundle) {
                try {
                    Bundle bundle = (Bundle) objA;
                    mVar.h = bundle.getDouble("lat");
                    mVar.i = bundle.getDouble("lot");
                    mVar.j = bundle.getLong(DeepLinkPresetEvent.UMEventParamTime);
                } catch (Throwable unused) {
                }
            }
            a(mVar);
        }
    }

    public void a(g gVar) {
        if (((Boolean) cn.jiguang.e.b.a(this.a, cn.jiguang.e.a.aD())).booleanValue()) {
            if (x.b(((Long) cn.jiguang.e.b.a(this.a, cn.jiguang.e.a.aF())).longValue(), JConstants.HOUR)) {
                cn.jiguang.z.b.b(new k$1(this, "SisConnContext#asyncSisReportIfNeed", gVar));
            } else {
                cn.jiguang.w.f.c("SisConnContext", "sis report: not yet");
            }
        }
    }

    public l a(long j) {
        FutureTask futureTask = new FutureTask(new i(this));
        this.c = 0;
        cn.jiguang.z.b.d(futureTask);
        if (j < 10) {
            j = 10;
        }
        try {
            return (l) futureTask.get(j, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException unused) {
            return null;
        }
    }

    public void a(boolean z) {
        this.c = (z ? 1 : 2) | this.c;
        cn.jiguang.ae.c.a().a(this.a, this.c);
    }

    public boolean a() {
        return false;
    }

    public static /* synthetic */ boolean a(k kVar, InetAddress inetAddress, int i, DatagramSocket datagramSocket, byte[] bArr) {
        return kVar.a(inetAddress, i, datagramSocket, bArr);
    }

    private boolean a(InetAddress inetAddress, int i, DatagramSocket datagramSocket, byte[] bArr) {
        try {
            return x.c(c.a(c.a(datagramSocket, new DatagramPacket(bArr, bArr.length, inetAddress, i)))) == 0;
        } catch (Throwable th) {
            cn.jiguang.w.f.l("SisConnContext", "report failed : " + th);
            return false;
        }
    }

    public byte[] a(Set<String> set) throws Throwable {
        int iB = cn.jiguang.av.n.b(this.a);
        byte[] bArr = this.d;
        if (bArr != null && iB == this.e) {
            return bArr;
        }
        this.e = iB;
        try {
            byte[] bArrA = c.a("UG", a(iB).a(set).toString());
            this.d = bArrA;
            return bArrA;
        } catch (Exception e) {
            throw new cn.jiguang.ad.e(2, "Failed to package data - " + e);
        }
    }
}
