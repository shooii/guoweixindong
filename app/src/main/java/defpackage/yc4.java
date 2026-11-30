package defpackage;

import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.opengl.Matrix;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class yc4 implements l95, j50 {
    public int i;
    public SurfaceTexture j;
    public byte[] m;
    public final AtomicBoolean a = new AtomicBoolean();
    public final AtomicBoolean b = new AtomicBoolean(true);
    public final az3 c = new az3();
    public final pu1 d = new pu1();
    public final hz4 e = new hz4();
    public final hz4 f = new hz4();
    public final float[] g = new float[16];
    public final float[] h = new float[16];
    public volatile int k = 0;
    public int l = -1;

    public static /* synthetic */ void c(yc4 yc4Var, SurfaceTexture surfaceTexture) {
        yc4Var.a.set(true);
    }

    @Override // defpackage.j50
    public void a(long j, float[] fArr) {
        this.d.e(j, fArr);
    }

    @Override // defpackage.j50
    public void b() {
        this.e.c();
        this.d.d();
        this.b.set(true);
    }

    public void d(float[] fArr, boolean z) {
        GLES20.glClear(16384);
        try {
            xx1.b();
        } catch (xx1$a e) {
            nn2.d("SceneRenderer", "Failed to draw a frame", e);
        }
        if (this.a.compareAndSet(true, false)) {
            ((SurfaceTexture) fw3.n(this.j)).updateTexImage();
            try {
                xx1.b();
            } catch (xx1$a e2) {
                nn2.d("SceneRenderer", "Failed to draw a frame", e2);
            }
            if (this.b.compareAndSet(true, false)) {
                xx1.o(this.g);
            }
            long timestamp = this.j.getTimestamp();
            Long l = (Long) this.e.g(timestamp);
            if (l != null) {
                this.d.c(this.g, l.longValue());
            }
            yy3 yy3Var = (yy3) this.f.j(timestamp);
            if (yy3Var != null) {
                this.c.d(yy3Var);
            }
        }
        Matrix.multiplyMM(this.h, 0, fArr, 0, this.g, 0);
        this.c.a(this.i, this.h, z);
    }

    public SurfaceTexture e() {
        try {
            GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
            xx1.b();
            this.c.b();
            xx1.b();
            this.i = xx1.f();
        } catch (xx1$a e) {
            nn2.d("SceneRenderer", "Failed to initialize the renderer", e);
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.i);
        this.j = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new xc4(this));
        return this.j;
    }

    public void f(int i) {
        this.k = i;
    }

    public final void g(byte[] bArr, int i, long j) {
        byte[] bArr2 = this.m;
        int i2 = this.l;
        this.m = bArr;
        if (i == -1) {
            i = this.k;
        }
        this.l = i;
        if (i2 == i && Arrays.equals(bArr2, this.m)) {
            return;
        }
        byte[] bArr3 = this.m;
        yy3 yy3VarA = bArr3 != null ? zy3.a(bArr3, this.l) : null;
        if (yy3VarA == null || !az3.c(yy3VarA)) {
            yy3VarA = yy3.b(this.l);
        }
        this.f.a(j, yy3VarA);
    }

    @Override // defpackage.l95
    public void h(long j, long j2, zr1 zr1Var, MediaFormat mediaFormat) {
        this.e.a(j2, Long.valueOf(j));
        g(zr1Var.C, zr1Var.D, j2);
    }
}
