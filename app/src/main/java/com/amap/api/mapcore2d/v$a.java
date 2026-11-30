package com.amap.api.mapcore2d;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class v$a implements Comparator<Object> {
    final /* synthetic */ v a;

    private v$a(v vVar) {
        this.a = vVar;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        ad adVar = (ad) obj;
        ad adVar2 = (ad) obj2;
        if (adVar == null || adVar2 == null) {
            return 0;
        }
        try {
            if (adVar.getZIndex() > adVar2.getZIndex()) {
                return 1;
            }
            return adVar.getZIndex() < adVar2.getZIndex() ? -1 : 0;
        } catch (Exception e) {
            cm.a(e, "GLOverlayLayer", "compare");
            return 0;
        }
    }

    public /* synthetic */ v$a(v vVar, v$1 v_1) {
        this(vVar);
    }
}
