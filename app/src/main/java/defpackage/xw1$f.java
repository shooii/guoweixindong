package defpackage;

import android.opengl.GLES20;
import java.nio.Buffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class xw1$f {
    public int a;
    public int b = -1;
    public int c = -1;
    public int d = -1;

    /* JADX WARN: Code duplicated, block: B:24:0x006d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0072  */
    /* JADX WARN: Code duplicated, block: B:28:0x0077  */
    public xw1$f(String str, String str2) throws Throwable {
        int iY;
        int iY2;
        int iGlCreateProgram;
        try {
            iY = xw1.y(35633, str);
            try {
                iY2 = xw1.y(35632, str2);
                try {
                    iGlCreateProgram = GLES20.glCreateProgram();
                    try {
                        xw1.g("glCreateProgram");
                        GLES20.glAttachShader(iGlCreateProgram, iY);
                        xw1.g("glAttachShader");
                        GLES20.glAttachShader(iGlCreateProgram, iY2);
                        xw1.g("glAttachShader");
                        GLES20.glLinkProgram(iGlCreateProgram);
                        int[] iArr = new int[1];
                        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
                        if (iArr[0] == 1) {
                            this.a = iGlCreateProgram;
                            c();
                        } else {
                            throw new IllegalStateException("Could not link program: " + GLES20.glGetProgramInfoLog(iGlCreateProgram));
                        }
                    } catch (IllegalArgumentException | IllegalStateException e) {
                        e = e;
                        if (iY != -1) {
                            GLES20.glDeleteShader(iY);
                        }
                        if (iY2 != -1) {
                            GLES20.glDeleteShader(iY2);
                        }
                        if (iGlCreateProgram != -1) {
                            GLES20.glDeleteProgram(iGlCreateProgram);
                        }
                        throw e;
                    }
                } catch (IllegalArgumentException | IllegalStateException e2) {
                    e = e2;
                    iGlCreateProgram = -1;
                }
            } catch (IllegalArgumentException | IllegalStateException e3) {
                e = e3;
                iY2 = -1;
                iGlCreateProgram = iY2;
                if (iY != -1) {
                    GLES20.glDeleteShader(iY);
                }
                if (iY2 != -1) {
                    GLES20.glDeleteShader(iY2);
                }
                if (iGlCreateProgram != -1) {
                    GLES20.glDeleteProgram(iGlCreateProgram);
                }
                throw e;
            }
        } catch (IllegalArgumentException | IllegalStateException e4) {
            e = e4;
            iY = -1;
            iY2 = -1;
        }
    }

    public static /* synthetic */ void a(xw1$f xw1_f) {
        xw1_f.c();
    }

    private void c() {
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.a, "aPosition");
        this.d = iGlGetAttribLocation;
        xw1.j(iGlGetAttribLocation, "aPosition");
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.a, "uTransMatrix");
        this.b = iGlGetUniformLocation;
        xw1.j(iGlGetUniformLocation, "uTransMatrix");
        int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(this.a, "uAlphaScale");
        this.c = iGlGetUniformLocation2;
        xw1.j(iGlGetUniformLocation2, "uAlphaScale");
    }

    public void b() {
        GLES20.glDeleteProgram(this.a);
    }

    public void d(float f) {
        GLES20.glUniform1f(this.c, f);
        xw1.g("glUniform1f");
    }

    public void e(float[] fArr) {
        GLES20.glUniformMatrix4fv(this.b, 1, false, fArr, 0);
        xw1.g("glUniformMatrix4fv");
    }

    public void f() {
        GLES20.glUseProgram(this.a);
        xw1.g("glUseProgram");
        GLES20.glEnableVertexAttribArray(this.d);
        xw1.g("glEnableVertexAttribArray");
        GLES20.glVertexAttribPointer(this.d, 2, 5126, false, 0, (Buffer) xw1.i);
        xw1.g("glVertexAttribPointer");
        e(xw1.l());
        d(1.0f);
    }
}
