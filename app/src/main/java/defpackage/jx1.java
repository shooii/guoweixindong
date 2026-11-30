package defpackage;

import android.graphics.Bitmap;
import android.graphics.Bitmap$Config;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class jx1 implements kx1$a {
    public final dr a;
    public final od b;

    public jx1(dr drVar, od odVar) {
        this.a = drVar;
        this.b = odVar;
    }

    @Override // defpackage.kx1$a
    public void a(Bitmap bitmap) {
        this.a.c(bitmap);
    }

    @Override // defpackage.kx1$a
    public byte[] b(int i) {
        od odVar = this.b;
        return odVar == null ? new byte[i] : (byte[]) odVar.c(i, byte[].class);
    }

    @Override // defpackage.kx1$a
    public Bitmap c(int i, int i2, Bitmap$Config bitmap$Config) {
        return this.a.e(i, i2, bitmap$Config);
    }

    @Override // defpackage.kx1$a
    public int[] d(int i) {
        od odVar = this.b;
        return odVar == null ? new int[i] : (int[]) odVar.c(i, int[].class);
    }

    @Override // defpackage.kx1$a
    public void e(byte[] bArr) {
        od odVar = this.b;
        if (odVar == null) {
            return;
        }
        odVar.put(bArr);
    }

    @Override // defpackage.kx1$a
    public void f(int[] iArr) {
        od odVar = this.b;
        if (odVar == null) {
            return;
        }
        odVar.put(iArr);
    }
}
