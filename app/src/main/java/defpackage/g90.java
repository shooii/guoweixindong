package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class g90 implements wp4 {
    public final List a;

    public g90(List list) {
        this.a = list;
    }

    @Override // defpackage.wp4
    public int a(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // defpackage.wp4
    public List b(long j) {
        return j >= 0 ? this.a : Collections.EMPTY_LIST;
    }

    @Override // defpackage.wp4
    public long c(int i) {
        fw3.d(i == 0);
        return 0L;
    }

    @Override // defpackage.wp4
    public int d() {
        return 1;
    }
}
