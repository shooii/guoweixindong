package defpackage;

import android.graphics.SurfaceTexture;
import android.util.Size;
import android.view.Surface;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class qy2 {
    public zw0 a;
    public mf4 b;
    public final Size d;
    public final qy2$c f;
    public final js4 e = new js4();
    public mf4$c g = null;
    public final qy2$b c = new qy2$b();

    public qy2(r30 r30Var, o21 o21Var, qy2$c qy2_c) {
        this.f = qy2_c;
        Size sizeG = g(r30Var, o21Var);
        this.d = sizeG;
        wn2.a("MeteringRepeating", "MeteringSession SurfaceTexture size: " + sizeG);
        this.b = d();
    }

    public static /* synthetic */ void a(qy2 qy2Var, mf4 mf4Var, mf4$g mf4_g) {
        qy2Var.b = qy2Var.d();
        qy2$c qy2_c = qy2Var.f;
        if (qy2_c != null) {
            qy2_c.a();
        }
    }

    public static /* synthetic */ int b(Size size, Size size2) {
        return Long.signum((((long) size.getWidth()) * ((long) size.getHeight())) - (((long) size2.getWidth()) * ((long) size2.getHeight())));
    }

    public void c() {
        wn2.a("MeteringRepeating", "MeteringRepeating clear!");
        zw0 zw0Var = this.a;
        if (zw0Var != null) {
            zw0Var.d();
        }
        this.a = null;
    }

    public mf4 d() {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(this.d.getWidth(), this.d.getHeight());
        Surface surface = new Surface(surfaceTexture);
        mf4$b mf4_bQ = mf4$b.q(this.c, this.d);
        mf4_bQ.z(1);
        d82 d82Var = new d82(surface);
        this.a = d82Var;
        vw1.j(d82Var.k(), new qy2$a(this, surface, surfaceTexture), b70.a());
        mf4_bQ.l(this.a);
        mf4$c mf4_c = this.g;
        if (mf4_c != null) {
            mf4_c.b();
        }
        mf4$c mf4_c2 = new mf4$c(new oy2(this));
        this.g = mf4_c2;
        mf4_bQ.s(mf4_c2);
        return mf4_bQ.p();
    }

    public Size e() {
        return this.d;
    }

    public String f() {
        return "MeteringRepeating";
    }

    public final Size g(r30 r30Var, o21 o21Var) {
        Size[] sizeArrF = r30Var.e().f(34);
        if (sizeArrF == null) {
            wn2.c("MeteringRepeating", "Can not get output size list.");
            return new Size(0, 0);
        }
        Size[] sizeArrA = this.e.a(sizeArrF);
        List listAsList = Arrays.asList(sizeArrA);
        Collections.sort(listAsList, new py2());
        Size sizeF = o21Var.f();
        long jMin = Math.min(((long) sizeF.getWidth()) * ((long) sizeF.getHeight()), 307200L);
        int length = sizeArrA.length;
        Size size = null;
        int i = 0;
        while (i < length) {
            Size size2 = sizeArrA[i];
            long width = ((long) size2.getWidth()) * ((long) size2.getHeight());
            if (width == jMin) {
                return size2;
            }
            if (width > jMin) {
                if (size == null) {
                    break;
                }
                return size;
            }
            i++;
            size = size2;
        }
        return (Size) listAsList.get(0);
    }

    public mf4 h() {
        return this.b;
    }

    public j75 i() {
        return this.c;
    }
}
