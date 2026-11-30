package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class c81 {
    public final i81 a;
    public final byte[] b;

    public c81(i81 i81Var, byte[] bArr) {
        if (i81Var == null) {
            lj5.a("encoding is null");
            throw null;
        }
        if (bArr == null) {
            lj5.a("bytes is null");
            throw null;
        }
        this.a = i81Var;
        this.b = bArr;
    }

    public byte[] a() {
        return this.b;
    }

    public i81 b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c81)) {
            return false;
        }
        c81 c81Var = (c81) obj;
        if (this.a.equals(c81Var.a)) {
            return Arrays.equals(this.b, c81Var.b);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.b) ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "EncodedPayload{encoding=" + this.a + ", bytes=[...]}";
    }
}
