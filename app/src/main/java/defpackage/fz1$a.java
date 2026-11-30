package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class fz1$a {
    public static final byte[] e = {0, 0, 1};
    public boolean a;
    public int b;
    public int c;
    public byte[] d;

    public fz1$a(int i) {
        this.d = new byte[i];
    }

    public void a(byte[] bArr, int i, int i2) {
        if (this.a) {
            int i3 = i2 - i;
            byte[] bArrCopyOf = this.d;
            int length = bArrCopyOf.length;
            int i4 = this.b;
            if (length < i4 + i3) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, (i4 + i3) * 2);
                this.d = bArrCopyOf;
            }
            System.arraycopy(bArr, i, bArrCopyOf, this.b, i3);
            this.b += i3;
        }
    }

    public boolean b(int i, int i2) {
        if (this.a) {
            int i3 = this.b - i2;
            this.b = i3;
            if (this.c != 0 || i != 181) {
                this.a = false;
                return true;
            }
            this.c = i3;
        } else if (i == 179) {
            this.a = true;
        }
        byte[] bArr = e;
        a(bArr, 0, bArr.length);
        return false;
    }

    public void c() {
        this.a = false;
        this.b = 0;
        this.c = 0;
    }
}
