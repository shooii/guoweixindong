package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ek$b extends bd4$b$a {
    public Long a;
    public Long b;
    public Set c;

    @Override // defpackage.bd4$b$a
    public bd4$b a() {
        String strConcat = this.a == null ? " delta" : "";
        if (this.b == null) {
            strConcat = strConcat.concat(" maxAllowedDelay");
        }
        if (this.c == null) {
            strConcat = strConcat.concat(" flags");
        }
        if (strConcat.isEmpty()) {
            return new ek(this.a.longValue(), this.b.longValue(), this.c, null);
        }
        uk5.a("Missing required properties:".concat(strConcat));
        return null;
    }

    @Override // defpackage.bd4$b$a
    public bd4$b$a b(long j) {
        this.a = Long.valueOf(j);
        return this;
    }

    @Override // defpackage.bd4$b$a
    public bd4$b$a c(Set set) {
        if (set != null) {
            this.c = set;
            return this;
        }
        lj5.a("Null flags");
        return null;
    }

    @Override // defpackage.bd4$b$a
    public bd4$b$a d(long j) {
        this.b = Long.valueOf(j);
        return this;
    }
}
