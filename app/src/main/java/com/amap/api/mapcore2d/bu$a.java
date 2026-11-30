package com.amap.api.mapcore2d;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bu$a implements Comparator<Object> {
    final /* synthetic */ bu a;

    private bu$a(bu buVar) {
        this.a = buVar;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        ak akVar = (ak) obj;
        ak akVar2 = (ak) obj2;
        if (akVar == null || akVar2 == null) {
            return 0;
        }
        try {
            if (akVar.getZIndex() > akVar2.getZIndex()) {
                return 1;
            }
            return akVar.getZIndex() < akVar2.getZIndex() ? -1 : 0;
        } catch (Exception e) {
            cm.a(e, "TileOverlayView", "compare");
            return 0;
        }
    }

    public /* synthetic */ bu$a(bu buVar, bu$1 bu_1) {
        this(buVar);
    }
}
