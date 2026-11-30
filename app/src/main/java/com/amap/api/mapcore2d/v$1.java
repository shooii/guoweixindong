package com.amap.api.mapcore2d;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class v$1 implements Runnable {
    final /* synthetic */ v a;

    public v$1(v vVar) {
        this.a = vVar;
    }

    @Override // java.lang.Runnable
    public synchronized void run() {
        try {
            Object[] array = v.a(this.a).toArray();
            Arrays.sort(array, v.b(this.a));
            v.a(this.a).clear();
            for (Object obj : array) {
                v.a(this.a).add((ad) obj);
            }
        } catch (Throwable th) {
            Cdo.c(th, "MapOverlayImageView", "changeOverlayIndex");
        }
    }
}
