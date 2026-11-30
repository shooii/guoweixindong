package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.Image;
import android.media.Image$Plane;
import defpackage.g82;
import defpackage.pv4;
import defpackage.v62;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class a implements c {
    public final Image a;
    public final a$a[] b;
    public final v62 c;

    public a(Image image) {
        this.a = image;
        Image$Plane[] planes = image.getPlanes();
        if (planes != null) {
            this.b = new a$a[planes.length];
            for (int i = 0; i < planes.length; i++) {
                this.b[i] = new a$a(planes[i]);
            }
        } else {
            this.b = new a$a[0];
        }
        this.c = g82.e(pv4.b(), image.getTimestamp(), 0, new Matrix(), 0);
    }

    @Override // androidx.camera.core.c
    public c$a[] C() {
        return this.b;
    }

    @Override // androidx.camera.core.c
    public v62 L() {
        return this.c;
    }

    @Override // androidx.camera.core.c, java.lang.AutoCloseable
    public void close() {
        this.a.close();
    }

    @Override // androidx.camera.core.c
    public void g(Rect rect) {
        this.a.setCropRect(rect);
    }

    @Override // androidx.camera.core.c
    public int getFormat() {
        return this.a.getFormat();
    }

    @Override // androidx.camera.core.c
    public int getHeight() {
        return this.a.getHeight();
    }

    @Override // androidx.camera.core.c
    public Image getImage() {
        return this.a;
    }

    @Override // androidx.camera.core.c
    public int getWidth() {
        return this.a.getWidth();
    }
}
