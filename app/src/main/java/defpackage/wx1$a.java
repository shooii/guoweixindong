package defpackage;

import android.opengl.GLES20;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class wx1$a {
    public final String a;
    public final int b;

    public wx1$a(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public static wx1$a a(int i, int i2) {
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(i, 35722, iArr, 0);
        int i3 = iArr[0];
        byte[] bArr = new byte[i3];
        GLES20.glGetActiveAttrib(i, i2, i3, new int[1], 0, new int[1], 0, new int[1], 0, bArr, 0);
        String str = new String(bArr, 0, wx1.a(bArr));
        return new wx1$a(str, wx1.b(i, str));
    }
}
