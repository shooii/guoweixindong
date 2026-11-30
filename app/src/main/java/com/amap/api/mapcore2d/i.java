package com.amap.api.mapcore2d;

import android.graphics.Bitmap;
import android.graphics.Bitmap$Config;
import android.graphics.Canvas;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
class i {
    private Bitmap a = null;
    private Canvas b = null;
    private Bitmap$Config c;

    public i(Bitmap$Config bitmap$Config) {
        this.c = bitmap$Config;
    }

    public void a(j jVar) {
        this.b.save(1);
        jVar.a(this.b);
        this.b.restore();
    }

    public void a(Bitmap bitmap) {
        this.a = bitmap;
        this.b = new Canvas(this.a);
    }
}
