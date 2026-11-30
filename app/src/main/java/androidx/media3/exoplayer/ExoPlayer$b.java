package androidx.media3.exoplayer;

import android.content.Context;
import android.os.Looper;
import defpackage.ab1;
import defpackage.bb1;
import defpackage.cv2$a;
import defpackage.du0;
import defpackage.f85;
import defpackage.gf;
import defpackage.jc0;
import defpackage.jw0;
import defpackage.lg;
import defpackage.lm2;
import defpackage.m25;
import defpackage.m54;
import defpackage.mt0;
import defpackage.ud4;
import defpackage.wa1;
import defpackage.xa1;
import defpackage.xm;
import defpackage.ya1;
import defpackage.yd4;
import defpackage.yt0;
import defpackage.yt3;
import defpackage.za1;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ExoPlayer$b {
    public static boolean R = true;
    public long A;
    public lm2 B;
    public long C;
    public long D;
    public int E;
    public int F;
    public int G;
    public int H;
    public boolean I;
    public boolean J;
    public yt3 K;
    public boolean L;
    public boolean M;
    public String N;
    public boolean O;
    public s P;
    public boolean Q;
    public final Context a;
    public jc0 b;
    public long c;
    public mr4 d;
    public mr4 e;
    public mr4 f;
    public mr4 g;
    public mr4 h;
    public uv1 i;
    public lg j;
    public Looper k;
    public int l;
    public gf m;
    public boolean n;
    public int o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public int t;
    public int u;
    public boolean v;
    public yd4 w;
    public ud4 x;
    public long y;
    public long z;

    public ExoPlayer$b(Context context, mr4 mr4Var, mr4 mr4Var2, mr4 mr4Var3, mr4 mr4Var4, mr4 mr4Var5, uv1 uv1Var) {
        this.a = (Context) fw3.n(context);
        this.d = mr4Var;
        this.e = mr4Var2;
        this.f = mr4Var3;
        this.g = mr4Var4;
        this.h = mr4Var5;
        this.i = uv1Var;
        this.k = f85.T();
        this.m = gf.i;
        this.o = 0;
        this.t = 1;
        this.u = 0;
        this.v = true;
        this.w = yd4.g;
        this.y = 5000L;
        this.z = 15000L;
        this.A = 3000L;
        this.x = ud4.j;
        this.B = new c$b().a();
        this.b = jc0.a;
        this.C = 500L;
        this.D = 2000L;
        this.E = 600000;
        this.F = R ? ExoPlayer.a : Integer.MAX_VALUE;
        this.G = R ? 60000 : Integer.MAX_VALUE;
        this.H = 600000;
        this.J = true;
        this.N = "";
        this.l = -1000;
        this.P = new f();
        this.Q = true;
    }

    public static /* synthetic */ m54 a(Context context) {
        return new du0(context);
    }

    public static /* synthetic */ cv2$a b(Context context) {
        return new yt0(context, new mt0());
    }

    public static /* synthetic */ xm c(Context context) {
        return ps0.l(context);
    }

    public static /* synthetic */ m25 d(Context context) {
        return new jw0(context);
    }

    public ExoPlayer e() {
        fw3.s(!this.L);
        this.L = true;
        return new h(this, null);
    }

    public ExoPlayer$b(Context context, mr4 mr4Var, mr4 mr4Var2) {
        this(context, mr4Var, mr4Var2, new ya1(context), new za1(), new ab1(context), new bb1());
    }

    public ExoPlayer$b(Context context) {
        this(context, new wa1(context), new xa1(context));
    }
}
