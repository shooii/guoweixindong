package com.amap.api.mapcore2d;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.Arrays;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
class bu extends View {
    CopyOnWriteArrayList<Integer> a;
    private y b;
    private CopyOnWriteArrayList<ak> c;
    private bu$a d;

    public bu(Context context, y yVar) {
        super(context);
        this.c = new CopyOnWriteArrayList<>();
        this.d = new bu$a(this, null);
        this.a = new CopyOnWriteArrayList<>();
        this.b = yVar;
    }

    public void a(boolean z) {
        for (ak akVar : this.c) {
            if (akVar != null && akVar.isVisible()) {
                akVar.a(z);
            }
        }
    }

    public void b() {
        for (ak akVar : this.c) {
            if (akVar != null) {
                akVar.remove();
            }
        }
        this.c.clear();
    }

    public void c() {
        Object[] array = this.c.toArray();
        Arrays.sort(array, this.d);
        this.c.clear();
        for (Object obj : array) {
            if (obj != null) {
                this.c.add((ak) obj);
            }
        }
    }

    public void d() {
        for (ak akVar : this.c) {
            if (akVar != null) {
                akVar.a();
            }
        }
    }

    public void e() {
        for (ak akVar : this.c) {
            if (akVar != null) {
                akVar.b();
            }
        }
    }

    public void f() {
        for (ak akVar : this.c) {
            if (akVar != null) {
                akVar.c();
            }
        }
    }

    public boolean b(ak akVar) {
        return this.c.remove(akVar);
    }

    public boolean a() {
        return this.c.size() > 0;
    }

    public void a(ak akVar) {
        if (akVar != null) {
            b(akVar);
            this.c.add(akVar);
            c();
        }
    }

    public void a(Canvas canvas) {
        for (ak akVar : this.c) {
            if (akVar.isVisible()) {
                akVar.a(canvas);
            }
        }
    }
}
