package defpackage;

import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.b;
import androidx.camera.core.c;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class xf4 extends b {
    public final Object d;
    public final v62 e;
    public Rect f;
    public final int g;
    public final int h;

    public xf4(c cVar, Size size, v62 v62Var) {
        super(cVar);
        this.d = new Object();
        if (size == null) {
            this.g = super.getWidth();
            this.h = super.getHeight();
        } else {
            this.g = size.getWidth();
            this.h = size.getHeight();
        }
        this.e = v62Var;
    }

    @Override // androidx.camera.core.b, androidx.camera.core.c
    public v62 L() {
        return this.e;
    }

    @Override // androidx.camera.core.b, androidx.camera.core.c
    public void g(Rect rect) {
        if (rect != null) {
            Rect rect2 = new Rect(rect);
            if (!rect2.intersect(0, 0, getWidth(), getHeight())) {
                rect2.setEmpty();
            }
            rect = rect2;
        }
        synchronized (this.d) {
            this.f = rect;
        }
    }

    @Override // androidx.camera.core.b, androidx.camera.core.c
    public int getHeight() {
        return this.h;
    }

    @Override // androidx.camera.core.b, androidx.camera.core.c
    public int getWidth() {
        return this.g;
    }

    public xf4(c cVar, v62 v62Var) {
        this(cVar, null, v62Var);
    }
}
