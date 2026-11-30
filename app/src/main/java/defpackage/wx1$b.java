package defpackage;

import android.opengl.GLES20;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class wx1$b {
    public final String a;
    public final int b;
    public final int c;
    public final float[] d = new float[16];
    public final int[] e = new int[4];
    public int f = 9729;

    public wx1$b(String str, int i, int i2) {
        this.a = str;
        this.b = i;
        this.c = i2;
    }

    public static wx1$b a(int i, int i2) {
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(i, 35719, iArr, 0);
        int[] iArr2 = new int[1];
        int i3 = iArr[0];
        byte[] bArr = new byte[i3];
        GLES20.glGetActiveUniform(i, i2, i3, new int[1], 0, new int[1], 0, iArr2, 0, bArr, 0);
        String str = new String(bArr, 0, wx1.a(bArr));
        return new wx1$b(str, wx1.c(i, str), iArr2[0]);
    }
}
