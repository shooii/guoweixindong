package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class lj$b extends q91$a {
    public String a;
    public Integer b;
    public c81 c;
    public Long d;
    public Long e;
    public Map f;

    @Override // defpackage.q91$a
    public q91 d() {
        String strConcat = this.a == null ? " transportName" : "";
        if (this.c == null) {
            strConcat = strConcat.concat(" encodedPayload");
        }
        if (this.d == null) {
            strConcat = strConcat.concat(" eventMillis");
        }
        if (this.e == null) {
            strConcat = strConcat.concat(" uptimeMillis");
        }
        if (this.f == null) {
            strConcat = strConcat.concat(" autoMetadata");
        }
        if (strConcat.isEmpty()) {
            return new lj(this.a, this.b, this.c, this.d.longValue(), this.e.longValue(), this.f, null);
        }
        uk5.a("Missing required properties:".concat(strConcat));
        return null;
    }

    @Override // defpackage.q91$a
    public Map e() {
        Map map = this.f;
        if (map != null) {
            return map;
        }
        uk5.a("Property \"autoMetadata\" has not been set");
        return null;
    }

    @Override // defpackage.q91$a
    public q91$a f(Map map) {
        if (map != null) {
            this.f = map;
            return this;
        }
        lj5.a("Null autoMetadata");
        return null;
    }

    @Override // defpackage.q91$a
    public q91$a g(Integer num) {
        this.b = num;
        return this;
    }

    @Override // defpackage.q91$a
    public q91$a h(c81 c81Var) {
        if (c81Var != null) {
            this.c = c81Var;
            return this;
        }
        lj5.a("Null encodedPayload");
        return null;
    }

    @Override // defpackage.q91$a
    public q91$a i(long j) {
        this.d = Long.valueOf(j);
        return this;
    }

    @Override // defpackage.q91$a
    public q91$a j(String str) {
        if (str != null) {
            this.a = str;
            return this;
        }
        lj5.a("Null transportName");
        return null;
    }

    @Override // defpackage.q91$a
    public q91$a k(long j) {
        this.e = Long.valueOf(j);
        return this;
    }
}
