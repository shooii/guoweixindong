package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class uj$b extends qn2$a {
    public Long a;
    public Long b;
    public yb0 c;
    public Integer d;
    public String e;
    public List f;
    public sz3 g;

    @Override // defpackage.qn2$a
    public qn2 a() {
        String strConcat = this.a == null ? " requestTimeMs" : "";
        if (this.b == null) {
            strConcat = strConcat.concat(" requestUptimeMs");
        }
        if (strConcat.isEmpty()) {
            return new uj(this.a.longValue(), this.b.longValue(), this.c, this.d, this.e, this.f, this.g, null);
        }
        uk5.a("Missing required properties:".concat(strConcat));
        return null;
    }

    @Override // defpackage.qn2$a
    public qn2$a b(yb0 yb0Var) {
        this.c = yb0Var;
        return this;
    }

    @Override // defpackage.qn2$a
    public qn2$a c(List list) {
        this.f = list;
        return this;
    }

    @Override // defpackage.qn2$a
    public qn2$a d(Integer num) {
        this.d = num;
        return this;
    }

    @Override // defpackage.qn2$a
    public qn2$a e(String str) {
        this.e = str;
        return this;
    }

    @Override // defpackage.qn2$a
    public qn2$a f(sz3 sz3Var) {
        this.g = sz3Var;
        return this;
    }

    @Override // defpackage.qn2$a
    public qn2$a g(long j) {
        this.a = Long.valueOf(j);
        return this;
    }

    @Override // defpackage.qn2$a
    public qn2$a h(long j) {
        this.b = Long.valueOf(j);
        return this;
    }
}
