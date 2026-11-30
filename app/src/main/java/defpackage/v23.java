package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class v23 implements q34 {
    public static final q34[] c = new q34[0];
    public Map a;
    public q34[] b;

    @Override // defpackage.q34
    public w74 a(hq hqVar, Map map) {
        e(map);
        return c(hqVar);
    }

    @Override // defpackage.q34
    public w74 b(hq hqVar) {
        e(null);
        return c(hqVar);
    }

    public final w74 c(hq hqVar) throws f53 {
        q34[] q34VarArr = this.b;
        if (q34VarArr != null) {
            for (q34 q34Var : q34VarArr) {
                try {
                    return q34Var.a(hqVar, this.a);
                } catch (r34 unused) {
                }
            }
        }
        throw f53.getNotFoundInstance();
    }

    public w74 d(hq hqVar) {
        if (this.b == null) {
            e(null);
        }
        return c(hqVar);
    }

    public void e(Map map) {
        this.a = map;
        boolean z = map != null && map.containsKey(oo0.TRY_HARDER);
        Collection collection = map == null ? null : (Collection) map.get(oo0.POSSIBLE_FORMATS);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            boolean z2 = collection.contains(an.UPC_A) || collection.contains(an.UPC_E) || collection.contains(an.EAN_13) || collection.contains(an.EAN_8) || collection.contains(an.CODABAR) || collection.contains(an.CODE_39) || collection.contains(an.CODE_93) || collection.contains(an.CODE_128) || collection.contains(an.ITF) || collection.contains(an.RSS_14) || collection.contains(an.RSS_EXPANDED);
            if (z2 && !z) {
                arrayList.add(new u23(map));
            }
            if (collection.contains(an.QR_CODE)) {
                arrayList.add(new rz3());
            }
            if (collection.contains(an.DATA_MATRIX)) {
                arrayList.add(new kn0());
            }
            if (collection.contains(an.AZTEC)) {
                arrayList.add(new vl());
            }
            if (collection.contains(an.PDF_417)) {
                arrayList.add(new to3());
            }
            if (collection.contains(an.MAXICODE)) {
                arrayList.add(new et2());
            }
            if (z2 && z) {
                arrayList.add(new u23(map));
            }
        }
        if (arrayList.isEmpty()) {
            if (!z) {
                arrayList.add(new u23(map));
            }
            arrayList.add(new rz3());
            arrayList.add(new kn0());
            arrayList.add(new vl());
            arrayList.add(new to3());
            arrayList.add(new et2());
            if (z) {
                arrayList.add(new u23(map));
            }
        }
        this.b = (q34[]) arrayList.toArray(c);
    }

    @Override // defpackage.q34
    public void reset() {
        q34[] q34VarArr = this.b;
        if (q34VarArr != null) {
            for (q34 q34Var : q34VarArr) {
                q34Var.reset();
            }
        }
    }
}
