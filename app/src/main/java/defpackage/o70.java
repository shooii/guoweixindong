package defpackage;

import android.util.Range;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class o70 {
    public static final bi0$a i = bi0$a.a("camerax.core.captureConfig.rotation", Integer.TYPE);
    public static final bi0$a j = bi0$a.a("camerax.core.captureConfig.jpegQuality", Integer.class);
    public static final bi0$a k = bi0$a.a("camerax.core.captureConfig.resolvedFrameRate", Range.class);
    public final List a;
    public final bi0 b;
    public final int c;
    public final boolean d;
    public final List e;
    public final boolean f;
    public final pv4 g;
    public final f30 h;

    public o70(List list, bi0 bi0Var, int i2, boolean z, List list2, boolean z2, pv4 pv4Var, f30 f30Var) {
        this.a = list;
        this.b = bi0Var;
        this.c = i2;
        this.e = Collections.unmodifiableList(list2);
        this.f = z2;
        this.g = pv4Var;
        this.h = f30Var;
        this.d = z;
    }

    public static /* synthetic */ bi0$a a() {
        return k;
    }

    public static o70 b() {
        return new o70$a().h();
    }

    public List c() {
        return this.e;
    }

    public f30 d() {
        return this.h;
    }

    public Range e() {
        Range range = (Range) this.b.b(k, nn4.a);
        Objects.requireNonNull(range);
        return range;
    }

    public int f() {
        Object objD = this.g.d("CAPTURE_CONFIG_ID_KEY");
        if (objD == null) {
            return -1;
        }
        return ((Integer) objD).intValue();
    }

    public bi0 g() {
        return this.b;
    }

    public int h() {
        Integer num = (Integer) this.b.b(j75.K, 0);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    public List i() {
        return Collections.unmodifiableList(this.a);
    }

    public pv4 j() {
        return this.g;
    }

    public int k() {
        return this.c;
    }

    public int l() {
        Integer num = (Integer) this.b.b(j75.L, 0);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    public boolean m() {
        return this.f;
    }
}
