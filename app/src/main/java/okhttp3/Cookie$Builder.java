package okhttp3;

import defpackage.ap4;
import defpackage.b;
import defpackage.cp4;
import defpackage.nc2;
import okhttp3.internal.HostnamesKt;
import okhttp3.internal.http.DatesKt;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Cookie$Builder {
    private String domain;
    private boolean hostOnly;
    private boolean httpOnly;
    private String name;
    private boolean persistent;
    private boolean secure;
    private String value;
    private long expiresAt = DatesKt.MAX_DATE;
    private String path = "/";

    private final Cookie$Builder domain(String str, boolean z) {
        String canonicalHost = HostnamesKt.toCanonicalHost(str);
        if (canonicalHost == null) {
            b.a("unexpected domain: ", str);
            return null;
        }
        this.domain = canonicalHost;
        this.hostOnly = z;
        return this;
    }

    public final Cookie build() {
        String str = this.name;
        if (str == null) {
            lj5.a("builder.name == null");
            return null;
        }
        String str2 = this.value;
        if (str2 == null) {
            lj5.a("builder.value == null");
            return null;
        }
        long j = this.expiresAt;
        String str3 = this.domain;
        if (str3 != null) {
            return new Cookie(str, str2, j, str3, this.path, this.secure, this.httpOnly, this.persistent, this.hostOnly, null);
        }
        lj5.a("builder.domain == null");
        return null;
    }

    public final Cookie$Builder expiresAt(long j) {
        if (j <= 0) {
            j = Long.MIN_VALUE;
        }
        if (j > DatesKt.MAX_DATE) {
            j = 253402300799999L;
        }
        this.expiresAt = j;
        this.persistent = true;
        return this;
    }

    public final Cookie$Builder hostOnlyDomain(String str) {
        str.getClass();
        return domain(str, true);
    }

    public final Cookie$Builder httpOnly() {
        this.httpOnly = true;
        return this;
    }

    public final Cookie$Builder name(String str) {
        str.getClass();
        if (nc2.a(cp4.s0(str).toString(), str)) {
            this.name = str;
            return this;
        }
        xm5.a("name is not trimmed");
        return null;
    }

    public final Cookie$Builder path(String str) {
        str.getClass();
        if (ap4.B(str, "/", false, 2, null)) {
            this.path = str;
            return this;
        }
        xm5.a("path must start with '/'");
        return null;
    }

    public final Cookie$Builder secure() {
        this.secure = true;
        return this;
    }

    public final Cookie$Builder value(String str) {
        str.getClass();
        if (nc2.a(cp4.s0(str).toString(), str)) {
            this.value = str;
            return this;
        }
        xm5.a("value is not trimmed");
        return null;
    }

    public final Cookie$Builder domain(String str) {
        str.getClass();
        return domain(str, false);
    }
}
