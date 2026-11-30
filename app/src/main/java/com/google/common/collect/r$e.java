package com.google.common.collect;

import defpackage.e65;
import java.io.Serializable;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class r$e implements Serializable {
    private static final boolean USE_LEGACY_SERIALIZATION = true;
    private static final long serialVersionUID = 0;
    private final Object keys;
    private final Object values;

    public r$e(r rVar) {
        Object[] objArr = new Object[rVar.size()];
        Object[] objArr2 = new Object[rVar.size()];
        e65 it = rVar.entrySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            Map$Entry map$Entry = (Map$Entry) it.next();
            objArr[i] = map$Entry.getKey();
            objArr2[i] = map$Entry.getValue();
            i++;
        }
        this.keys = objArr;
        this.values = objArr2;
    }

    public final Object legacyReadResolve() {
        Object[] objArr = (Object[]) this.keys;
        Object[] objArr2 = (Object[]) this.values;
        r$b r_bMakeBuilder = makeBuilder(objArr.length);
        for (int i = 0; i < objArr.length; i++) {
            r_bMakeBuilder.h(objArr[i], objArr2[i]);
        }
        return r_bMakeBuilder.d();
    }

    public r$b makeBuilder(int i) {
        return new r$b(i);
    }

    public final Object readResolve() {
        Object obj = this.keys;
        if (!(obj instanceof v)) {
            return legacyReadResolve();
        }
        v vVar = (v) obj;
        o oVar = (o) this.values;
        r$b r_bMakeBuilder = makeBuilder(vVar.size());
        e65 it = vVar.iterator();
        e65 it2 = oVar.iterator();
        while (it.hasNext()) {
            r_bMakeBuilder.h(it.next(), it2.next());
        }
        return r_bMakeBuilder.d();
    }
}
