package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class tk extends q35 {
    public final String a;
    public final byte[] b;
    public final lx3 c;

    public tk(String str, byte[] bArr, lx3 lx3Var) {
        this.a = str;
        this.b = bArr;
        this.c = lx3Var;
    }

    @Override // defpackage.q35
    public String b() {
        return this.a;
    }

    @Override // defpackage.q35
    public byte[] c() {
        return this.b;
    }

    @Override // defpackage.q35
    public lx3 d() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof q35) {
            q35 q35Var = (q35) obj;
            if (this.a.equals(q35Var.b())) {
                if (Arrays.equals(this.b, q35Var instanceof tk ? ((tk) q35Var).b : q35Var.c()) && this.c.equals(q35Var.d())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return this.c.hashCode() ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b)) * 1000003);
    }

    public /* synthetic */ tk(String str, byte[] bArr, lx3 lx3Var, tk$a tk_a) {
        this(str, bArr, lx3Var);
    }
}
