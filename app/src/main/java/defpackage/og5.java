package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class og5 implements wp4 {
    public final List a;
    public final long[] b;
    public final long[] c;

    public og5(List list) {
        this.a = Collections.unmodifiableList(new ArrayList(list));
        this.b = new long[list.size() * 2];
        for (int i = 0; i < list.size(); i++) {
            ig5 ig5Var = (ig5) list.get(i);
            int i2 = i * 2;
            long[] jArr = this.b;
            jArr[i2] = ig5Var.b;
            jArr[i2 + 1] = ig5Var.c;
        }
        long[] jArr2 = this.b;
        long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.c = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
    }

    public static /* synthetic */ int e(ig5 ig5Var, ig5 ig5Var2) {
        return Long.compare(ig5Var.b, ig5Var2.b);
    }

    @Override // defpackage.wp4
    public int a(long j) {
        int iD = f85.d(this.c, j, false, false);
        if (iD < this.c.length) {
            return iD;
        }
        return -1;
    }

    @Override // defpackage.wp4
    public List b(long j) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < this.a.size(); i++) {
            long[] jArr = this.b;
            int i2 = i * 2;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                ig5 ig5Var = (ig5) this.a.get(i);
                vl0 vl0Var = ig5Var.a;
                if (vl0Var.e == -3.4028235E38f) {
                    arrayList2.add(ig5Var);
                } else {
                    arrayList.add(vl0Var);
                }
            }
        }
        Collections.sort(arrayList2, new ng5());
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            arrayList.add(((ig5) arrayList2.get(i3)).a.a().h((-1) - i3, 1).a());
        }
        return arrayList;
    }

    @Override // defpackage.wp4
    public long c(int i) {
        fw3.d(i >= 0);
        fw3.d(i < this.c.length);
        return this.c[i];
    }

    @Override // defpackage.wp4
    public int d() {
        return this.c.length;
    }
}
