package androidx.media3.exoplayer;

import android.media.MediaFormat;
import defpackage.fl4;
import defpackage.j50;
import defpackage.l95;
import defpackage.zr1;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class h$e implements l95, j50, o$b {
    public l95 a;
    public j50 b;
    public l95 c;
    public j50 d;

    public h$e() {
    }

    @Override // defpackage.j50
    public void a(long j, float[] fArr) {
        j50 j50Var = this.d;
        if (j50Var != null) {
            j50Var.a(j, fArr);
        }
        j50 j50Var2 = this.b;
        if (j50Var2 != null) {
            j50Var2.a(j, fArr);
        }
    }

    @Override // defpackage.j50
    public void b() {
        j50 j50Var = this.d;
        if (j50Var != null) {
            j50Var.b();
        }
        j50 j50Var2 = this.b;
        if (j50Var2 != null) {
            j50Var2.b();
        }
    }

    @Override // defpackage.l95
    public void h(long j, long j2, zr1 zr1Var, MediaFormat mediaFormat) {
        l95 l95Var = this.c;
        if (l95Var != null) {
            l95Var.h(j, j2, zr1Var, mediaFormat);
        }
        l95 l95Var2 = this.a;
        if (l95Var2 != null) {
            l95Var2.h(j, j2, zr1Var, mediaFormat);
        }
    }

    @Override // androidx.media3.exoplayer.o$b
    public void v(int i, Object obj) {
        if (i == 7) {
            this.a = (l95) obj;
            return;
        }
        if (i == 8) {
            this.b = (j50) obj;
            return;
        }
        if (i != 10000) {
            return;
        }
        fl4 fl4Var = (fl4) obj;
        if (fl4Var == null) {
            this.c = null;
            this.d = null;
        } else {
            this.c = fl4Var.getVideoFrameMetadataListener();
            this.d = fl4Var.getCameraMotionListener();
        }
    }

    public /* synthetic */ h$e(h$a h_a) {
        this();
    }
}
