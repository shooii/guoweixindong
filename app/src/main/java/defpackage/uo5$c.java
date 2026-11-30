package defpackage;

import android.location.Location;
import android.net.wifi.WifiInfo;
import android.os.Bundle;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class uo5$c extends km5 {
    public int b;
    public Location c;
    public final /* synthetic */ uo5 d;

    public uo5$c(uo5 uo5Var, int i) {
        this.d = uo5Var;
        this.b = i;
    }

    @Override // defpackage.km5
    public final void a() {
        int i = this.b;
        if (i == 1) {
            b();
        } else if (i == 2) {
            c();
        } else if (i == 3) {
            uo5.q(this.d);
        }
    }

    public final void b() {
        try {
            zp5.a();
            if (this.c != null && uo5.i(this.d)) {
                if (gq5.f0(this.d.a)) {
                    zp5.a();
                    return;
                }
                Bundle extras = this.c.getExtras();
                int i = extras != null ? extras.getInt("satellites") : 0;
                if (gq5.p(this.c, i)) {
                    return;
                }
                kp5 kp5Var = this.d.d;
                if (kp5Var != null && !kp5Var.o) {
                    kp5Var.r();
                }
                ArrayList arrayListD = this.d.d.d();
                List listH = this.d.e.h();
                sm5$a sm5_a = new sm5$a();
                go5 go5Var = new go5();
                go5Var.i = this.c.getAccuracy();
                go5Var.f = this.c.getAltitude();
                go5Var.d = this.c.getLatitude();
                go5Var.h = this.c.getBearing();
                go5Var.e = this.c.getLongitude();
                go5Var.j = this.c.isFromMockProvider();
                go5Var.a = this.c.getProvider();
                go5Var.g = this.c.getSpeed();
                go5Var.l = (byte) i;
                go5Var.b = System.currentTimeMillis();
                go5Var.c = this.c.getTime();
                go5Var.k = this.c.getTime();
                sm5_a.a = go5Var;
                sm5_a.b = arrayListD;
                WifiInfo wifiInfoM = this.d.d.m();
                if (wifiInfoM != null) {
                    sm5_a.c = ho5.a(gp5.a(wifiInfoM));
                }
                sm5_a.d = kp5.E;
                sm5_a.f = this.c.getTime();
                sm5_a.g = (byte) wq5.I(this.d.a);
                sm5_a.h = wq5.S(this.d.a);
                sm5_a.e = this.d.d.x();
                sm5_a.j = gq5.n(this.d.a);
                sm5_a.i = listH;
                um5 um5VarA = un5.a(sm5_a);
                if (um5VarA == null) {
                    return;
                }
                synchronized (uo5.k(this.d)) {
                    try {
                        uo5.k(this.d).add(um5VarA);
                        if (uo5.k(this.d).size() >= 5) {
                            this.d.t();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                this.d.s();
            }
        } catch (Throwable th2) {
            xp5.h(th2, "cl", "coll");
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:? A[RETURN, SYNTHETIC] */
    public final void c() {
        List listD;
        zp5.a();
        if (gq5.f0(this.d.a)) {
            zp5.a();
            return;
        }
        vk5 vk5VarB = null;
        try {
            try {
                uo5.c(System.currentTimeMillis());
                if (this.d.i.f.e()) {
                    vk5VarB = vk5.b(new File(this.d.i.a), this.d.i.b);
                    ArrayList arrayList = new ArrayList();
                    byte[] bArrU = uo5.u();
                    if (bArrU != null && (listD = uo5.d(vk5VarB, this.d.i, arrayList, bArrU)) != null && listD.size() != 0) {
                        this.d.i.f.b(true);
                        if (un5.f(fr5.s(un5.h(lp5.d(bArrU), xq5.h(bArrU, un5.g(), fr5.u()), listD)))) {
                            uo5.g(vk5VarB, arrayList);
                        }
                        if (vk5VarB == null) {
                            return;
                        }
                    }
                } else if (vk5VarB == null) {
                    return;
                }
                vk5VarB.close();
            } catch (Throwable th) {
                try {
                    ak5.l(th, "leg", "uts");
                    if (vk5VarB != null) {
                        vk5VarB.close();
                    }
                } catch (Throwable th2) {
                    if (vk5VarB != null) {
                        try {
                            vk5VarB.close();
                        } catch (Throwable unused) {
                        }
                    }
                    throw th2;
                }
            }
        } catch (Throwable unused2) {
        }
    }

    public uo5$c(uo5 uo5Var, Location location) {
        this(uo5Var, 1);
        this.c = location;
    }
}
