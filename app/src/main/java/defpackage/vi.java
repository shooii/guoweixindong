package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class vi extends hm {
    public final Iterable a;
    public final byte[] b;

    public vi(Iterable iterable, byte[] bArr) {
        this.a = iterable;
        this.b = bArr;
    }

    @Override // defpackage.hm
    public Iterable b() {
        return this.a;
    }

    @Override // defpackage.hm
    public byte[] c() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hm) {
            hm hmVar = (hm) obj;
            if (this.a.equals(hmVar.b())) {
                if (Arrays.equals(this.b, hmVar instanceof vi ? ((vi) hmVar).b : hmVar.c())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.b) ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "BackendRequest{events=" + this.a + ", extras=" + Arrays.toString(this.b) + "}";
    }

    public /* synthetic */ vi(Iterable iterable, byte[] bArr, vi$a vi_a) {
        this(iterable, bArr);
    }
}
