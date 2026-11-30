package com.tencent.liteav.videobase.frame;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class e$c implements a$a {
    final int a;
    final int b;

    public e$c(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (obj.getClass() != e$c.class) {
            return false;
        }
        e$c e_c = (e$c) obj;
        return this.a == e_c.a && this.b == e_c.b;
    }

    public final int hashCode() {
        return (this.a * 37213) + this.b;
    }
}
