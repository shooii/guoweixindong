package cn.jiguang.ab;

import android.os.SystemClock;
import android.text.TextUtils;
import java.net.DatagramSocket;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class k$1 extends cn.jiguang.au.b {
    final /* synthetic */ g a;
    final /* synthetic */ k b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k$1(k kVar, String str, g gVar) {
        super(str);
        this.b = kVar;
        this.a = gVar;
    }

    @Override // cn.jiguang.au.b
    public void a() {
        StringBuilder sb;
        DatagramSocket datagramSocket = null;
        try {
            DatagramSocket datagramSocket2 = new DatagramSocket();
            try {
                String str = (String) cn.jiguang.e.b.a(this.b.a, cn.jiguang.e.a.ax());
                if (TextUtils.isEmpty(str)) {
                    cn.jiguang.w.f.c("SisConnContext", "reportInfo is Empty, quit report");
                    try {
                        datagramSocket2.close();
                        return;
                    } catch (Throwable th) {
                        cn.jiguang.w.f.i("SisConnContext", "sisReport ,close udpsocket error:" + th.getMessage());
                        return;
                    }
                }
                byte[] bArrA = c.a("DG", str);
                cn.jiguang.w.f.c("SisConnContext", "sis report data(" + bArrA.length + ") at " + this.a.c + ":" + this.a.b);
                k kVar = this.b;
                g gVar = this.a;
                if (k.a(kVar, gVar.c, gVar.b, datagramSocket2, bArrA)) {
                    cn.jiguang.w.f.c("SisConnContext", "report succeed : " + str);
                    cn.jiguang.e.b.a(this.b.a, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.aF().a(Long.valueOf(SystemClock.elapsedRealtime()))});
                    cn.jiguang.e.b.a(this.b.a, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.ax().a((String) null)});
                } else {
                    cn.jiguang.w.f.i("SisConnContext", "report failed" + str);
                }
                try {
                    datagramSocket2.close();
                } catch (Throwable th2) {
                    th = th2;
                    sb = new StringBuilder("sisReport ,close udpsocket error:");
                    sb.append(th.getMessage());
                    String string = sb.toString();
                }
            } catch (Throwable th3) {
                th = th3;
                datagramSocket = datagramSocket2;
                try {
                    cn.jiguang.w.f.i("SisConnContext", "sisReport failed, error:" + th);
                    if (datagramSocket != null) {
                        try {
                        } catch (Throwable th4) {
                            th = th4;
                            sb = new StringBuilder("sisReport ,close udpsocket error:");
                            sb.append(th.getMessage());
                            String string2 = sb.toString();
                        }
                    }
                } finally {
                    if (datagramSocket != null) {
                        try {
                            datagramSocket.close();
                        } catch (Throwable th5) {
                            cn.jiguang.w.f.i("SisConnContext", "sisReport ,close udpsocket error:" + th5.getMessage());
                        }
                    }
                }
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }
}
