package com.amap.api.mapcore2d;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b$4 implements cb {
    final /* synthetic */ b a;

    public b$4(b bVar) {
        this.a = bVar;
    }

    @Override // com.amap.api.mapcore2d.cb
    public String a(int i, int i2, int i3) {
        return ax.a().e() + "/appmaptile?z=" + i3 + "&x=" + i + "&y=" + i2 + "&lang=zh_cn&size=1&scale=1&style=6";
    }
}
