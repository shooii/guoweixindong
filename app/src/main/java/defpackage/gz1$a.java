package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class gz1$a {
    public static final byte[] f = {0, 0, 1};
    public boolean a;
    public int b;
    public int c;
    public int d;
    public byte[] e;

    public gz1$a(int i) {
        this.e = new byte[i];
    }

    public void a(byte[] bArr, int i, int i2) {
        if (this.a) {
            int i3 = i2 - i;
            byte[] bArrCopyOf = this.e;
            int length = bArrCopyOf.length;
            int i4 = this.c;
            if (length < i4 + i3) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, (i4 + i3) * 2);
                this.e = bArrCopyOf;
            }
            System.arraycopy(bArr, i, bArrCopyOf, this.c, i3);
            this.c += i3;
        }
    }

    public boolean b(int i, int i2) {
        int i3 = this.b;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        if (i3 != 4) {
                            mq5.a();
                            return false;
                        }
                        if (i == 179 || i == 181) {
                            this.c -= i2;
                            this.a = false;
                            return true;
                        }
                    } else if ((i & 240) != 32) {
                        nn2.h("H263Reader", "Unexpected start code value");
                        c();
                    } else {
                        this.d = this.c;
                        this.b = 4;
                    }
                } else if (i > 31) {
                    nn2.h("H263Reader", "Unexpected start code value");
                    c();
                } else {
                    this.b = 3;
                }
            } else if (i != 181) {
                nn2.h("H263Reader", "Unexpected start code value");
                c();
            } else {
                this.b = 2;
            }
        } else if (i == 176) {
            this.b = 1;
            this.a = true;
        }
        byte[] bArr = f;
        a(bArr, 0, bArr.length);
        return false;
    }

    public void c() {
        this.a = false;
        this.c = 0;
        this.b = 0;
    }
}
