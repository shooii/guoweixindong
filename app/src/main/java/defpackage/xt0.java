package defpackage;

import android.content.Context;
import android.os.Build$VERSION;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class xt0 implements jt2$b {
    public final Context b;
    public final mr4 c;
    public final mr4 d;
    public int e;
    public boolean f;

    public xt0() {
        this.e = 0;
        this.f = true;
        this.b = null;
        this.c = null;
        this.d = null;
    }

    @Override // defpackage.jt2$b
    public jt2 b(jt2$a jt2_a) {
        mr4 mr4Var;
        int i = this.e;
        if (i != 1 && (i != 0 || !c())) {
            return new bv4$b().b(jt2_a);
        }
        int i2 = vz2.i(jt2_a.c.o);
        nn2.f("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type " + f85.r0(i2));
        mr4 mr4Var2 = this.c;
        we$b we_b = (mr4Var2 == null || (mr4Var = this.d) == null) ? new we$b(i2) : new we$b(mr4Var2, mr4Var);
        we_b.f(this.f);
        return we_b.e(jt2_a);
    }

    public final boolean c() {
        if (Build$VERSION.SDK_INT >= 31) {
            return true;
        }
        Context context = this.b;
        return context != null && context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen");
    }

    public xt0(Context context) {
        this(context, null, null);
    }

    public xt0(Context context, mr4 mr4Var, mr4 mr4Var2) {
        this.b = context;
        this.e = 0;
        this.f = true;
        this.c = mr4Var;
        this.d = mr4Var2;
    }
}
