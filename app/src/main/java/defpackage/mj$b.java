package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class mj$b extends w91$a {
    public Long a;
    public Integer b;
    public Integer c;
    public Long d;
    public Integer e;

    @Override // defpackage.w91$a
    public w91 a() {
        String strConcat = this.a == null ? " maxStorageSizeInBytes" : "";
        if (this.b == null) {
            strConcat = strConcat.concat(" loadBatchSize");
        }
        if (this.c == null) {
            strConcat = strConcat.concat(" criticalSectionEnterTimeoutMs");
        }
        if (this.d == null) {
            strConcat = strConcat.concat(" eventCleanUpAge");
        }
        if (this.e == null) {
            strConcat = strConcat.concat(" maxBlobByteSizePerRow");
        }
        if (strConcat.isEmpty()) {
            return new mj(this.a.longValue(), this.b.intValue(), this.c.intValue(), this.d.longValue(), this.e.intValue(), null);
        }
        uk5.a("Missing required properties:".concat(strConcat));
        return null;
    }

    @Override // defpackage.w91$a
    public w91$a b(int i) {
        this.c = Integer.valueOf(i);
        return this;
    }

    @Override // defpackage.w91$a
    public w91$a c(long j) {
        this.d = Long.valueOf(j);
        return this;
    }

    @Override // defpackage.w91$a
    public w91$a d(int i) {
        this.b = Integer.valueOf(i);
        return this;
    }

    @Override // defpackage.w91$a
    public w91$a e(int i) {
        this.e = Integer.valueOf(i);
        return this;
    }

    @Override // defpackage.w91$a
    public w91$a f(long j) {
        this.a = Long.valueOf(j);
        return this;
    }
}
