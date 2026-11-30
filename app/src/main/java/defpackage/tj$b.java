package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class tj$b extends on2$a {
    public Long a;
    public Integer b;
    public Long c;
    public byte[] d;
    public String e;
    public Long f;
    public e43 g;

    @Override // defpackage.on2$a
    public on2 a() {
        String strConcat = this.a == null ? " eventTimeMs" : "";
        if (this.c == null) {
            strConcat = strConcat.concat(" eventUptimeMs");
        }
        if (this.f == null) {
            strConcat = strConcat.concat(" timezoneOffsetSeconds");
        }
        if (strConcat.isEmpty()) {
            return new tj(this.a.longValue(), this.b, this.c.longValue(), this.d, this.e, this.f.longValue(), this.g, null);
        }
        uk5.a("Missing required properties:".concat(strConcat));
        return null;
    }

    @Override // defpackage.on2$a
    public on2$a b(Integer num) {
        this.b = num;
        return this;
    }

    @Override // defpackage.on2$a
    public on2$a c(long j) {
        this.a = Long.valueOf(j);
        return this;
    }

    @Override // defpackage.on2$a
    public on2$a d(long j) {
        this.c = Long.valueOf(j);
        return this;
    }

    @Override // defpackage.on2$a
    public on2$a e(e43 e43Var) {
        this.g = e43Var;
        return this;
    }

    @Override // defpackage.on2$a
    public on2$a f(byte[] bArr) {
        this.d = bArr;
        return this;
    }

    @Override // defpackage.on2$a
    public on2$a g(String str) {
        this.e = str;
        return this;
    }

    @Override // defpackage.on2$a
    public on2$a h(long j) {
        this.f = Long.valueOf(j);
        return this;
    }
}
