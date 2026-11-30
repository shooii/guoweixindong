package androidx.camera.core;

import android.graphics.Rect;
import android.media.Image;
import defpackage.v62;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class b implements c {
    public final c b;
    public final Object a = new Object();
    public final Set c = new HashSet();

    public b(c cVar) {
        this.b = cVar;
    }

    @Override // androidx.camera.core.c
    public c$a[] C() {
        return this.b.C();
    }

    @Override // androidx.camera.core.c
    public v62 L() {
        return this.b.L();
    }

    public void a(b$a b_a) {
        synchronized (this.a) {
            this.c.add(b_a);
        }
    }

    public void b() {
        HashSet hashSet;
        synchronized (this.a) {
            hashSet = new HashSet(this.c);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((b$a) it.next()).a(this);
        }
    }

    @Override // androidx.camera.core.c, java.lang.AutoCloseable
    public void close() {
        this.b.close();
        b();
    }

    @Override // androidx.camera.core.c
    public void g(Rect rect) {
        this.b.g(rect);
    }

    @Override // androidx.camera.core.c
    public int getFormat() {
        return this.b.getFormat();
    }

    @Override // androidx.camera.core.c
    public int getHeight() {
        return this.b.getHeight();
    }

    @Override // androidx.camera.core.c
    public Image getImage() {
        return this.b.getImage();
    }

    @Override // androidx.camera.core.c
    public int getWidth() {
        return this.b.getWidth();
    }
}
