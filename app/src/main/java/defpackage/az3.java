package defpackage;

import android.opengl.GLES20;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.nio.Buffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class az3 {
    public static final float[] j = {1.0f, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, -1.0f, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 1.0f, 1.0f};
    public static final float[] k = {1.0f, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, -0.5f, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 0.5f, 1.0f};
    public static final float[] l = {1.0f, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, -0.5f, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 1.0f, 1.0f};
    public static final float[] m = {0.5f, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, -1.0f, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 1.0f, 1.0f};
    public static final float[] n = {0.5f, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, -1.0f, BitmapDescriptorFactory.HUE_RED, 0.5f, 1.0f, 1.0f};
    public int a;
    public az3$a b;
    public az3$a c;
    public wx1 d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;

    public static boolean c(yy3 yy3Var) {
        yy3$a yy3_a = yy3Var.a;
        yy3$a yy3_a2 = yy3Var.b;
        return yy3_a.b() == 1 && yy3_a.a(0).a == 0 && yy3_a2.b() == 1 && yy3_a2.a(0).a == 0;
    }

    public void a(int i, float[] fArr, boolean z) {
        float[] fArr2;
        az3$a az3_a = z ? this.c : this.b;
        if (az3_a == null) {
            return;
        }
        int i2 = this.a;
        if (i2 == 1) {
            fArr2 = z ? l : k;
        } else if (i2 == 2) {
            fArr2 = z ? n : m;
        } else {
            fArr2 = j;
        }
        GLES20.glUniformMatrix3fv(this.f, 1, false, fArr2, 0);
        GLES20.glUniformMatrix4fv(this.e, 1, false, fArr, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i);
        GLES20.glUniform1i(this.i, 0);
        try {
            xx1.b();
        } catch (xx1$a e) {
            nn2.d("ProjectionRenderer", "Failed to bind uniforms", e);
        }
        GLES20.glVertexAttribPointer(this.g, 3, 5126, false, 12, (Buffer) az3$a.a(az3_a));
        try {
            xx1.b();
        } catch (xx1$a e2) {
            nn2.d("ProjectionRenderer", "Failed to load position data", e2);
        }
        GLES20.glVertexAttribPointer(this.h, 2, 5126, false, 8, (Buffer) az3$a.b(az3_a));
        try {
            xx1.b();
        } catch (xx1$a e3) {
            nn2.d("ProjectionRenderer", "Failed to load texture data", e3);
        }
        GLES20.glDrawArrays(az3$a.c(az3_a), 0, az3$a.d(az3_a));
        try {
            xx1.b();
        } catch (xx1$a e4) {
            nn2.d("ProjectionRenderer", "Failed to render", e4);
        }
    }

    public void b() {
        try {
            wx1 wx1Var = new wx1("uniform mat4 uMvpMatrix;\nuniform mat3 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec2 aTexCoords;\nvarying vec2 vTexCoords;\n// Standard transformation.\nvoid main() {\n  gl_Position = uMvpMatrix * aPosition;\n  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;\n}\n", "// This is required since the texture data is GL_TEXTURE_EXTERNAL_OES.\n#extension GL_OES_EGL_image_external : require\nprecision mediump float;\n// Standard texture rendering shader.\nuniform samplerExternalOES uTexture;\nvarying vec2 vTexCoords;\nvoid main() {\n  gl_FragColor = texture2D(uTexture, vTexCoords);\n}\n");
            this.d = wx1Var;
            this.e = wx1Var.j("uMvpMatrix");
            this.f = this.d.j("uTexMatrix");
            this.g = this.d.e("aPosition");
            this.h = this.d.e("aTexCoords");
            this.i = this.d.j("uTexture");
        } catch (xx1$a e) {
            nn2.d("ProjectionRenderer", "Failed to initialize the program", e);
        }
    }

    public void d(yy3 yy3Var) {
        if (c(yy3Var)) {
            this.a = yy3Var.c;
            az3$a az3_a = new az3$a(yy3Var.a.a(0));
            this.b = az3_a;
            if (!yy3Var.d) {
                az3_a = new az3$a(yy3Var.b.a(0));
            }
            this.c = az3_a;
        }
    }
}
