package cn.jiguang.ab;

import android.content.Context;
import android.os.Bundle;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
class q extends cn.jiguang.au.b {
    private byte[] a;
    private cn.jiguang.ag.a b;
    private Context c;

    public q(cn.jiguang.ag.a aVar, Context context, byte[] bArr) {
        this.c = cn.jiguang.av.c.a(context);
        this.a = bArr;
        this.h = "TcpRecvAction";
        this.b = aVar;
    }

    @Override // cn.jiguang.au.b
    public void a() {
        try {
            cn.jiguang.ad.g.a().a(this.c, "tcp_a22", (Bundle) null);
            cn.jiguang.af.a.a(this.b, this.c, this.a);
        } catch (Throwable th) {
            cn.jiguang.w.f.i("TcpRecvAction", "TcpRecvAction failed:" + th.getMessage());
        }
    }
}
