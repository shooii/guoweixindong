package com.amap.api.mapcore2d;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class at$a implements Serializable, Comparator<ac> {
    public int a(ac acVar, ac acVar2) {
        if (acVar == null || acVar2 == null) {
            return 0;
        }
        try {
            if (acVar.getZIndex() > acVar2.getZIndex()) {
                return 1;
            }
            return acVar.getZIndex() < acVar2.getZIndex() ? -1 : 0;
        } catch (Throwable th) {
            cm.a(th, "MapOverlayImageView", "compare");
            return 0;
        }
    }

    @Override // java.util.Comparator
    public /* synthetic */ int compare(ac acVar, ac acVar2) {
        return a(acVar, acVar2);
    }
}
