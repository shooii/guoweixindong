package androidx.media3.exoplayer;

import android.content.Context;
import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$ControllerCallback;
import android.media.MediaRouter2$RouteCallback;
import android.media.RouteDiscoveryPreference;
import android.os.Looper;
import defpackage.av0;
import defpackage.bv0;
import defpackage.cv0;
import defpackage.dv0;
import defpackage.jc0;
import defpackage.sm;
import defpackage.wu0;
import defpackage.xu0;
import defpackage.yu0;
import defpackage.zu0;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class f$c implements s {
    public static final RouteDiscoveryPreference e;
    public MediaRouter2 a;
    public MediaRouter2$RouteCallback b;
    public MediaRouter2$ControllerCallback c;
    public sm d;

    static {
        xu0.a();
        e = wu0.a(com.google.common.collect.p.of(), false).build();
    }

    public f$c() {
    }

    public static /* synthetic */ void c(f$c f_c) {
        ((MediaRouter2) fw3.n(f_c.a)).unregisterControllerCallback((MediaRouter2$ControllerCallback) fw3.n(f_c.c));
        f_c.c = null;
        f_c.a.unregisterRouteCallback((MediaRouter2$RouteCallback) fw3.n(f_c.b));
    }

    public static /* synthetic */ void d(s$a s_a, Boolean bool, Boolean bool2) {
        s_a.a(bool2.booleanValue());
    }

    public static /* synthetic */ void f(f$c f_c, Context context) {
        fw3.n(f_c.d);
        f_c.a = MediaRouter2.getInstance(context);
        f_c.b = new f$c$a(f_c);
        sm smVar = f_c.d;
        Objects.requireNonNull(smVar);
        dv0 dv0Var = new dv0(smVar);
        f_c.a.registerRouteCallback(dv0Var, f_c.b, e);
        f$c$b f_c_b = new f$c$b(f_c);
        f_c.c = f_c_b;
        f_c.a.registerControllerCallback(dv0Var, f_c_b);
        f_c.d.g(Boolean.valueOf(k(f_c.a)));
    }

    public static /* synthetic */ MediaRouter2 g(f$c f_c) {
        return f_c.a;
    }

    public static /* synthetic */ boolean h(MediaRouter2 mediaRouter2) {
        return k(mediaRouter2);
    }

    public static /* synthetic */ sm i(f$c f_c) {
        return f_c.d;
    }

    public static boolean j(MediaRoute2Info mediaRoute2Info, int i, boolean z) {
        int suitabilityStatus = mediaRoute2Info.getSuitabilityStatus();
        if (suitabilityStatus == 1) {
            return (i == 1 || i == 2) && z;
        }
        return suitabilityStatus == 0;
    }

    public static boolean k(MediaRouter2 mediaRouter2) {
        int transferReason = yu0.a(fw3.n(mediaRouter2)).getSystemController().getRoutingSessionInfo().getTransferReason();
        boolean zWasTransferInitiatedBySelf = mediaRouter2.getSystemController().wasTransferInitiatedBySelf();
        Iterator<MediaRoute2Info> it = mediaRouter2.getSystemController().getSelectedRoutes().iterator();
        while (it.hasNext()) {
            if (j(zu0.a(it.next()), transferReason, zWasTransferInitiatedBySelf)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.s
    public boolean a() {
        sm smVar = this.d;
        if (smVar == null) {
            return true;
        }
        return ((Boolean) smVar.d()).booleanValue();
    }

    @Override // androidx.media3.exoplayer.s
    public void b(s$a s_a, Context context, Looper looper, Looper looper2, jc0 jc0Var) {
        sm smVar = new sm(Boolean.TRUE, looper2, looper, jc0Var, new bv0(s_a));
        this.d = smVar;
        smVar.e(new cv0(this, context));
    }

    @Override // androidx.media3.exoplayer.s
    public void e() {
        ((sm) fw3.n(this.d)).e(new av0(this));
    }

    public /* synthetic */ f$c(f$a f_a) {
        this();
    }
}
