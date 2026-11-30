package defpackage;

import android.util.Range;
import android.util.Size;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ik$b extends nn4$a {
    public Size a;
    public Size b;
    public l51 c;
    public Integer d;
    public Range e;
    public bi0 f;
    public Boolean g;

    public ik$b(nn4 nn4Var) {
        this.a = nn4Var.f();
        this.b = nn4Var.e();
        this.c = nn4Var.b();
        this.d = Integer.valueOf(nn4Var.g());
        this.e = nn4Var.c();
        this.f = nn4Var.d();
        this.g = Boolean.valueOf(nn4Var.h());
    }

    @Override // defpackage.nn4$a
    public nn4 a() {
        String strConcat = this.a == null ? " resolution" : "";
        if (this.b == null) {
            strConcat = strConcat.concat(" originalConfiguredResolution");
        }
        if (this.c == null) {
            strConcat = strConcat.concat(" dynamicRange");
        }
        if (this.d == null) {
            strConcat = strConcat.concat(" sessionType");
        }
        if (this.e == null) {
            strConcat = strConcat.concat(" expectedFrameRateRange");
        }
        if (this.g == null) {
            strConcat = strConcat.concat(" zslDisabled");
        }
        if (strConcat.isEmpty()) {
            return new ik(this.a, this.b, this.c, this.d.intValue(), this.e, this.f, this.g.booleanValue(), null);
        }
        uk5.a("Missing required properties:".concat(strConcat));
        return null;
    }

    @Override // defpackage.nn4$a
    public nn4$a b(l51 l51Var) {
        if (l51Var != null) {
            this.c = l51Var;
            return this;
        }
        lj5.a("Null dynamicRange");
        return null;
    }

    @Override // defpackage.nn4$a
    public nn4$a c(Range range) {
        if (range != null) {
            this.e = range;
            return this;
        }
        lj5.a("Null expectedFrameRateRange");
        return null;
    }

    @Override // defpackage.nn4$a
    public nn4$a d(bi0 bi0Var) {
        this.f = bi0Var;
        return this;
    }

    @Override // defpackage.nn4$a
    public nn4$a e(Size size) {
        if (size != null) {
            this.b = size;
            return this;
        }
        lj5.a("Null originalConfiguredResolution");
        return null;
    }

    @Override // defpackage.nn4$a
    public nn4$a f(Size size) {
        if (size != null) {
            this.a = size;
            return this;
        }
        lj5.a("Null resolution");
        return null;
    }

    @Override // defpackage.nn4$a
    public nn4$a g(int i) {
        this.d = Integer.valueOf(i);
        return this;
    }

    @Override // defpackage.nn4$a
    public nn4$a h(boolean z) {
        this.g = Boolean.valueOf(z);
        return this;
    }

    public ik$b() {
    }

    public /* synthetic */ ik$b(nn4 nn4Var, ik$a ik_a) {
        this(nn4Var);
    }
}
