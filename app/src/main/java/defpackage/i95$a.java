package defpackage;

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.GLSurfaceView$Renderer;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.concurrent.atomic.AtomicReference;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class i95$a implements GLSurfaceView$Renderer {
    public static final float[] j = {1.164f, 1.164f, 1.164f, BitmapDescriptorFactory.HUE_RED, -0.392f, 2.017f, 1.596f, -0.813f, BitmapDescriptorFactory.HUE_RED};
    public static final float[] k = {1.164f, 1.164f, 1.164f, BitmapDescriptorFactory.HUE_RED, -0.213f, 2.112f, 1.793f, -0.533f, BitmapDescriptorFactory.HUE_RED};
    public static final float[] l = {1.168f, 1.168f, 1.168f, BitmapDescriptorFactory.HUE_RED, -0.188f, 2.148f, 1.683f, -0.652f, BitmapDescriptorFactory.HUE_RED};
    public static final String[] m = {"y_tex", "u_tex", "v_tex"};
    public static final FloatBuffer n = xx1.e(new float[]{-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f});
    public final GLSurfaceView a;
    public final int[] b = new int[3];
    public final int[] c = new int[3];
    public final int[] d = new int[3];
    public final int[] e = new int[3];
    public final AtomicReference f = new AtomicReference();
    public final FloatBuffer[] g = new FloatBuffer[3];
    public wx1 h;
    public int i;

    public i95$a(GLSurfaceView gLSurfaceView) {
        this.a = gLSurfaceView;
        for (int i = 0; i < 3; i++) {
            int[] iArr = this.d;
            this.e[i] = -1;
            iArr[i] = -1;
        }
    }

    public void a(j95 j95Var) {
        ch5.a(this.f.getAndSet(j95Var));
        this.a.requestRender();
    }

    public final void b() {
        try {
            GLES20.glGenTextures(3, this.b, 0);
            for (int i = 0; i < 3; i++) {
                GLES20.glUniform1i(this.h.j(m[i]), i);
                GLES20.glActiveTexture(33984 + i);
                xx1.a(3553, this.b[i], 9729);
            }
            xx1.b();
        } catch (xx1$a e) {
            nn2.d("VideoDecoderGLSV", "Failed to set up the textures", e);
        }
    }

    @Override // android.opengl.GLSurfaceView$Renderer
    public void onDrawFrame(GL10 gl10) {
        ch5.a(this.f.getAndSet(null));
    }

    @Override // android.opengl.GLSurfaceView$Renderer
    public void onSurfaceChanged(GL10 gl10, int i, int i2) {
        GLES20.glViewport(0, 0, i, i2);
    }

    @Override // android.opengl.GLSurfaceView$Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        try {
            wx1 wx1Var = new wx1("varying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nattribute vec4 in_pos;\nattribute vec2 in_tc_y;\nattribute vec2 in_tc_u;\nattribute vec2 in_tc_v;\nvoid main() {\n  gl_Position = in_pos;\n  interp_tc_y = in_tc_y;\n  interp_tc_u = in_tc_u;\n  interp_tc_v = in_tc_v;\n}\n", "precision mediump float;\nvarying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nuniform sampler2D y_tex;\nuniform sampler2D u_tex;\nuniform sampler2D v_tex;\nuniform mat3 mColorConversion;\nvoid main() {\n  vec3 yuv;\n  yuv.x = texture2D(y_tex, interp_tc_y).r - 0.0625;\n  yuv.y = texture2D(u_tex, interp_tc_u).r - 0.5;\n  yuv.z = texture2D(v_tex, interp_tc_v).r - 0.5;\n  gl_FragColor = vec4(mColorConversion * yuv, 1.0);\n}\n");
            this.h = wx1Var;
            GLES20.glVertexAttribPointer(wx1Var.e("in_pos"), 2, 5126, false, 0, (Buffer) n);
            this.c[0] = this.h.e("in_tc_y");
            this.c[1] = this.h.e("in_tc_u");
            this.c[2] = this.h.e("in_tc_v");
            this.i = this.h.j("mColorConversion");
            xx1.b();
            b();
            xx1.b();
        } catch (xx1$a e) {
            nn2.d("VideoDecoderGLSV", "Failed to set up the textures and program", e);
        }
    }
}
