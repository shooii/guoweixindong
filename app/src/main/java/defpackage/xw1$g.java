package defpackage;

import android.opengl.GLES20;
import java.nio.Buffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class xw1$g extends xw1$f {
    public int e;
    public int f;
    public int g;

    public xw1$g(l51 l51Var, mg4 mg4Var) {
        super(l51Var.d() ? xw1.d : xw1.c, xw1.a(mg4Var));
        this.e = -1;
        this.f = -1;
        this.g = -1;
        c();
    }

    public static mg4 g(l51 l51Var, xw1$e xw1_e) {
        if (!l51Var.d()) {
            return xw1.d();
        }
        hw3.b(xw1_e != xw1$e.UNKNOWN, "No default sampler shader available for" + xw1_e);
        return xw1_e == xw1$e.YUV ? xw1.b() : xw1.c();
    }

    public final void c() {
        xw1$f.a(this);
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.a, "sTexture");
        this.e = iGlGetUniformLocation;
        xw1.j(iGlGetUniformLocation, "sTexture");
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.a, "aTextureCoord");
        this.g = iGlGetAttribLocation;
        xw1.j(iGlGetAttribLocation, "aTextureCoord");
        int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(this.a, "uTexMatrix");
        this.f = iGlGetUniformLocation2;
        xw1.j(iGlGetUniformLocation2, "uTexMatrix");
    }

    @Override // defpackage.xw1$f
    public void f() {
        super.f();
        GLES20.glUniform1i(this.e, 0);
        GLES20.glEnableVertexAttribArray(this.g);
        xw1.g("glEnableVertexAttribArray");
        GLES20.glVertexAttribPointer(this.g, 2, 5126, false, 0, (Buffer) xw1.k);
        xw1.g("glVertexAttribPointer");
    }

    public void h(float[] fArr) {
        GLES20.glUniformMatrix4fv(this.f, 1, false, fArr, 0);
        xw1.g("glUniformMatrix4fv");
    }

    public xw1$g(l51 l51Var, xw1$e xw1_e) {
        this(l51Var, g(l51Var, xw1_e));
    }
}
