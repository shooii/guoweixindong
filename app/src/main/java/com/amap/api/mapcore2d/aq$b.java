package com.amap.api.mapcore2d;

import android.graphics.Point;
import android.view.animation.Animation;
import android.view.animation.Animation$AnimationListener;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class aq$b implements Animation$AnimationListener {
    final /* synthetic */ aq a;
    private LinkedList<Animation> b;
    private cf c;

    private aq$b(aq aqVar) {
        this.a = aqVar;
        this.b = new LinkedList<>();
        this.c = null;
    }

    private void a(float f, int i, int i2, boolean z, int i3) {
        try {
            if (this.c != null || aq.a(this.a) == null || aq.a(this.a).c == null) {
                cf cfVar = this.c;
                if (i3 <= 160) {
                    i3 = 160;
                }
                cfVar.a(i3);
            } else {
                this.c = new cf(aq.a(this.a).c.g(), this, i3);
            }
            cf cfVar2 = this.c;
            if (cfVar2 != null) {
                cfVar2.d = z;
                cfVar2.c = f;
                cfVar2.a(f, false, i, i2);
            }
        } catch (Throwable th) {
            cm.a(th, "MapController", "doZoomOut");
        }
    }

    private void b(float f, int i, int i2, boolean z, int i3) {
        try {
            cf cfVar = this.c;
            if (cfVar == null) {
                this.c = new cf(aq.a(this.a).c.g(), this, i3);
            } else {
                if (i3 <= 160) {
                    i3 = 160;
                }
                cfVar.a(i3);
            }
            cf cfVar2 = this.c;
            cfVar2.c = f;
            cfVar2.d = z;
            if (z) {
                Point point = new Point(i, i2);
                aq.a(this.a).h.l = aq.a(this.a).h.a(aq.a(this.a).c.g().d().a(i, i2));
                aq.a(this.a).h.a(point);
            }
            this.c.a(f, true, i, i2);
        } catch (Throwable th) {
            cm.a(th, "MapController", "doZoomIn");
        }
    }

    @Override // android.view.animation.Animation$AnimationListener
    public void onAnimationEnd(Animation animation) {
        if (aq.a(this.a) == null) {
            return;
        }
        int size = this.b.size();
        aq aqVar = this.a;
        if (size == 0) {
            aq.a(aqVar).e.b();
        } else {
            aq.a(aqVar).c.g().startAnimation(this.b.remove());
        }
    }

    public /* synthetic */ aq$b(aq aqVar, aq$1 aq_1) {
        this(aqVar);
    }

    @Override // android.view.animation.Animation$AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation$AnimationListener
    public void onAnimationStart(Animation animation) {
    }

    public void a(int i, int i2, float f, boolean z, boolean z2, int i3) {
        if (!z) {
            a(f, i, i2, z2, i3);
        } else {
            b(f, i, i2, z2, i3);
        }
    }

    public void a() {
        this.b.clear();
    }

    public void a(int i, int i2, float f, float f2, int i3) {
        try {
            cf cfVar = this.c;
            if (cfVar == null) {
                this.c = new cf(aq.a(this.a).c.g(), this, i3);
            } else {
                if (i3 <= 160) {
                    i3 = 160;
                }
                cfVar.a(i3);
            }
            cf cfVar2 = this.c;
            cfVar2.c = f;
            cfVar2.a(f, f > f2, i, i2);
        } catch (Throwable th) {
            cm.a(th, "MapController", "zoomTo");
        }
    }
}
