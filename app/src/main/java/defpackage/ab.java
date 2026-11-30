package defpackage;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ab extends s52 {
    public final String b;
    public final String c;
    public final int d;
    public final byte[] e;

    public ab(String str, String str2, int i, byte[] bArr) {
        super("APIC");
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = bArr;
    }

    @Override // defpackage.wx2$a
    public void b(hu2$b hu2_b) {
        hu2_b.L(this.e, this.d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ab.class == obj.getClass()) {
            ab abVar = (ab) obj;
            if (this.d == abVar.d && Objects.equals(this.b, abVar.b) && Objects.equals(this.c, abVar.c) && Arrays.equals(this.e, abVar.e)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i = (527 + this.d) * 31;
        String str = this.b;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.c;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Arrays.hashCode(this.e);
    }

    @Override // defpackage.s52
    public String toString() {
        return this.a + ": mimeType=" + this.b + ", description=" + this.c;
    }
}
