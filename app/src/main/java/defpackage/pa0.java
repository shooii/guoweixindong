package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class pa0 {
    public final Map a = new LinkedHashMap();

    public void a(oa0 oa0Var) {
        long[] jArr = oa0Var.e;
        if (jArr.length <= 0 || this.a.containsKey(Long.valueOf(jArr[0]))) {
            return;
        }
        this.a.put(Long.valueOf(oa0Var.e[0]), oa0Var);
    }

    public oa0 b() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (oa0 oa0Var : this.a.values()) {
            arrayList.add(oa0Var.b);
            arrayList2.add(oa0Var.c);
            arrayList3.add(oa0Var.d);
            arrayList4.add(oa0Var.e);
        }
        return new oa0(qc2.f((int[][]) arrayList.toArray(new int[arrayList.size()][])), jp2.b((long[][]) arrayList2.toArray(new long[arrayList2.size()][])), jp2.b((long[][]) arrayList3.toArray(new long[arrayList3.size()][])), jp2.b((long[][]) arrayList4.toArray(new long[arrayList4.size()][])));
    }

    public int c() {
        return this.a.size();
    }
}
