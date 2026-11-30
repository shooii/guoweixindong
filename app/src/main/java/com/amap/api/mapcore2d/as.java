package com.amap.api.mapcore2d;

import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
class as {
    b a;
    private CopyOnWriteArrayList<m> b = new CopyOnWriteArrayList<>();
    private CopyOnWriteArrayList<MapMessage> c = new CopyOnWriteArrayList<>();

    public as(b bVar) {
        this.a = bVar;
    }

    public void a(m mVar) {
        this.b.add(mVar);
    }
}
