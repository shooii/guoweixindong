package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class u23 extends qm3 {
    public static final qm3[] b = new qm3[0];
    public final qm3[] a;

    public u23(Map map) {
        Collection collection = map == null ? null : (Collection) map.get(oo0.POSSIBLE_FORMATS);
        boolean z = (map == null || map.get(oo0.ASSUME_CODE_39_CHECK_DIGIT) == null) ? false : true;
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(an.EAN_13) || collection.contains(an.UPC_A) || collection.contains(an.EAN_8) || collection.contains(an.UPC_E)) {
                arrayList.add(new w23(map));
            }
            if (collection.contains(an.CODE_39)) {
                arrayList.add(new rc0(z));
            }
            if (collection.contains(an.CODE_93)) {
                arrayList.add(new sc0());
            }
            if (collection.contains(an.CODE_128)) {
                arrayList.add(new qc0());
            }
            if (collection.contains(an.ITF)) {
                arrayList.add(new j52());
            }
            if (collection.contains(an.CODABAR)) {
                arrayList.add(new pc0());
            }
            if (collection.contains(an.RSS_14)) {
                arrayList.add(new b34());
            }
            if (collection.contains(an.RSS_EXPANDED)) {
                arrayList.add(new c34());
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new w23(map));
            arrayList.add(new rc0());
            arrayList.add(new pc0());
            arrayList.add(new sc0());
            arrayList.add(new qc0());
            arrayList.add(new j52());
            arrayList.add(new b34());
            arrayList.add(new c34());
        }
        this.a = (qm3[]) arrayList.toArray(b);
    }

    @Override // defpackage.qm3
    public w74 c(int i, kq kqVar, Map map) throws f53 {
        qm3[] qm3VarArr = this.a;
        for (int i2 = 0; i2 < qm3VarArr.length; i2++) {
            try {
                return qm3VarArr[i2].c(i, kqVar, map);
            } catch (r34 unused) {
            }
        }
        throw f53.getNotFoundInstance();
    }

    @Override // defpackage.qm3, defpackage.q34
    public void reset() {
        for (qm3 qm3Var : this.a) {
            qm3Var.reset();
        }
    }
}
