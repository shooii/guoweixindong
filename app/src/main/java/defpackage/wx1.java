package defpackage;

import android.opengl.GLES20;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class wx1 {
    public final int a;
    public final wx1$a[] b;
    public final wx1$b[] c;
    public final Map d;
    public final Map e;

    public wx1(String str, String str2) throws xx1$a {
        int iGlCreateProgram = GLES20.glCreateProgram();
        this.a = iGlCreateProgram;
        xx1.b();
        d(iGlCreateProgram, 35633, str);
        d(iGlCreateProgram, 35632, str2);
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        xx1.c(iArr[0] == 1, "Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(iGlCreateProgram));
        GLES20.glUseProgram(iGlCreateProgram);
        this.d = new HashMap();
        int[] iArr2 = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35721, iArr2, 0);
        this.b = new wx1$a[iArr2[0]];
        for (int i = 0; i < iArr2[0]; i++) {
            wx1$a wx1_aA = wx1$a.a(this.a, i);
            this.b[i] = wx1_aA;
            this.d.put(wx1_aA.a, wx1_aA);
        }
        this.e = new HashMap();
        int[] iArr3 = new int[1];
        GLES20.glGetProgramiv(this.a, 35718, iArr3, 0);
        this.c = new wx1$b[iArr3[0]];
        for (int i2 = 0; i2 < iArr3[0]; i2++) {
            wx1$b wx1_bA = wx1$b.a(this.a, i2);
            this.c[i2] = wx1_bA;
            this.e.put(wx1_bA.a, wx1_bA);
        }
        xx1.b();
    }

    public static /* synthetic */ int a(byte[] bArr) {
        return h(bArr);
    }

    public static /* synthetic */ int b(int i, String str) {
        return f(i, str);
    }

    public static /* synthetic */ int c(int i, String str) {
        return i(i, str);
    }

    public static void d(int i, int i2, String str) throws xx1$a {
        int iGlCreateShader = GLES20.glCreateShader(i2);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        xx1.c(iArr[0] == 1, GLES20.glGetShaderInfoLog(iGlCreateShader) + ", source: \n" + str);
        GLES20.glAttachShader(i, iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader);
        xx1.b();
    }

    public static int f(int i, String str) {
        return GLES20.glGetAttribLocation(i, str);
    }

    public static int h(byte[] bArr) {
        for (int i = 0; i < bArr.length; i++) {
            if (bArr[i] == 0) {
                return i;
            }
        }
        return bArr.length;
    }

    public static int i(int i, String str) {
        return GLES20.glGetUniformLocation(i, str);
    }

    public int e(String str) throws xx1$a {
        int iG = g(str);
        GLES20.glEnableVertexAttribArray(iG);
        xx1.b();
        return iG;
    }

    public final int g(String str) {
        return f(this.a, str);
    }

    public int j(String str) {
        return i(this.a, str);
    }
}
