package cn.jiguang.ab;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.av.x;
import com.amap.api.services.core.AMapException;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class h extends cn.jiguang.au.b {
    private static final AtomicInteger f = new AtomicInteger(0);
    public volatile boolean a;
    private Context b;
    private cn.jiguang.ag.a c;
    private boolean d = false;
    private final AtomicBoolean e = new AtomicBoolean(false);
    private final int g = f.incrementAndGet();

    public h(Context context) {
        this.b = context;
        this.c = c.f(context) ? new cn.jiguang.ag.b(8128, 20) : new cn.jiguang.ag.c(8128, 20);
        this.h = "NetworkingClient";
    }

    private boolean b(int i) {
        int i2;
        if (this.a) {
            return false;
        }
        if (i <= 0) {
            cn.jiguang.w.f.d("NetworkingClient", "login error,retry login too many times");
            h();
            i2 = 4;
        } else {
            cn.jiguang.w.f.c("NetworkingClient", "loginTimes:" + i);
            if (!g()) {
                return false;
            }
            cn.jiguang.al.d dVarA = cn.jiguang.al.d.a();
            cn.jiguang.ag.a aVar = this.c;
            String strC = dVarA.c(aVar.h, aVar.i, aVar.g);
            int iA = c.a(this.b, this.c);
            cn.jiguang.al.d.a().f(strC, iA);
            if (iA >= 0) {
                if (iA <= 0) {
                    cn.jiguang.ad.g.a().a(this.b, "tcp_a10", (Bundle) null);
                    return true;
                }
                h();
                if (iA == 108) {
                    cn.jiguang.z.b.a(this.b);
                    return b(i - 1);
                }
                c(iA);
                return false;
            }
            i2 = 2;
        }
        a(i2);
        return false;
    }

    private void c(int i) {
        cn.jiguang.w.f.a("NetworkingClient", "Action - onLoginFailed - respCode:" + i);
        Bundle bundle = new Bundle();
        bundle.putInt("resCode", i);
        cn.jiguang.ad.g.a().a(this.b, "tcp_a12", bundle);
    }

    private boolean g() {
        cn.jiguang.v.k.c(this.b);
        if (cn.jiguang.d.b.a(this.b) && !TextUtils.isEmpty(cn.jiguang.d.a.j(this.b))) {
            return true;
        }
        cn.jiguang.al.d dVarA = cn.jiguang.al.d.a();
        cn.jiguang.ag.a aVar = this.c;
        String strB = dVarA.b(aVar.h, aVar.i, aVar.g);
        int iB = c.b(this.b, this.c);
        cn.jiguang.al.d.a().e(strB, iB);
        if (iB == 0) {
            cn.jiguang.v.k.b(this.b);
            cn.jiguang.ad.g.a().a(this.b, "tcp_a11", (Bundle) null);
            return true;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("resCode", iB);
        cn.jiguang.ad.g.a().a(this.b, "tcp_a13", bundle);
        h();
        a(3);
        return false;
    }

    private void h() {
        c.b(this.b);
    }

    @Override // cn.jiguang.au.b
    public void a() {
        cn.jiguang.w.f.g("NetworkingClient", "Begin to run in ConnectingThread - id:" + Thread.currentThread().getId());
        try {
            boolean zA = a(this.b);
            this.e.set(false);
            if (!zA) {
                cn.jiguang.w.f.d("NetworkingClient", "prepare Push Channel failed , returned");
                this.e.set(false);
                return;
            }
            while (!this.a) {
                cn.jiguang.w.f.e("NetworkingClient", "Network listening...");
                try {
                    ByteBuffer byteBufferA = this.c.a();
                    a(this.c, byteBufferA);
                    cn.jiguang.w.f.d("NetworkingClient", "Received bytes - len:" + byteBufferA.array().length + ", pkg:" + cn.jiguang.av.o.a(this.b));
                } catch (cn.jiguang.ad.e e) {
                    cn.jiguang.w.f.k("NetworkingClient", " recv failed with error:" + e + " ,No Break!!");
                    c$a.a(this.b, AMapException.CODE_AMAP_SERVICE_INVALID_PARAMS, " recv failed with error:" + e + " ,No Break!!");
                }
            }
            this.e.set(false);
            if (this.a) {
                cn.jiguang.w.f.d("NetworkingClient", "Break receiving by wantStop");
            }
            a(1);
        } catch (Throwable th) {
            try {
                this.e.set(false);
                cn.jiguang.w.f.f("NetworkingClient", "run exception", th);
            } catch (Throwable th2) {
                this.e.set(false);
                throw th2;
            }
        }
    }

    public boolean d() {
        return this.e.get();
    }

    public cn.jiguang.ag.a e() {
        return this.c;
    }

    public int f() {
        return this.g;
    }

    public synchronized void c() {
        cn.jiguang.w.f.d("NetworkingClient", "Action - stop");
        this.a = true;
        this.e.set(false);
        x.a(this.c);
        cn.jiguang.au.d.a("TCP_CONN_TASK");
    }

    public synchronized void b() {
        try {
            this.e.set(true);
            cn.jiguang.au.d.a("TCP_CONN_TASK", this);
        } catch (Throwable th) {
            cn.jiguang.w.f.j("NetworkingClient", "execute networkingClient exception :" + th);
        }
    }

    public void a(int i) {
        cn.jiguang.w.f.d("NetworkingClient", "Action - closeConnection");
        x.a(this.c);
        Bundle bundle = new Bundle();
        bundle.putBoolean("connect_state", this.d);
        bundle.putInt("connect_instance_id", this.g);
        bundle.putInt("connect_code", i);
        cn.jiguang.ad.g.a().a(this.b, "tcp_a19", bundle);
        cn.jiguang.al.d dVarA = cn.jiguang.al.d.a();
        cn.jiguang.ag.a aVar = this.c;
        dVarA.a(aVar.h, aVar.i, aVar.g, i);
    }

    private void a(cn.jiguang.ag.a aVar, ByteBuffer byteBuffer) {
        cn.jiguang.z.b.b(new q(aVar, this.b, byteBuffer.array()));
    }

    private boolean a(Context context) {
        String str;
        cn.jiguang.w.f.c("NetworkingClient", "google:false");
        cn.jiguang.ai.a.a(context);
        try {
            this.c = new j(new k(context)).a(this);
            if (b(2)) {
                return true;
            }
            str = "login failed";
            cn.jiguang.w.f.i("NetworkingClient", str);
            return false;
        } catch (Exception e) {
            if (e instanceof cn.jiguang.ad.e) {
                String str2 = "connect failed, errCode: " + ((cn.jiguang.ad.e) e).a();
                cn.jiguang.w.f.j("NetworkingClient", str2);
                c$a.a(this.b, 1400, "内部异常：".concat(str2));
            } else {
                c$a.a(this.b, 1401, "未知异常：" + e);
            }
            this.d = true;
            a(1);
            str = "sis and connect failed:" + e;
        }
    }
}
