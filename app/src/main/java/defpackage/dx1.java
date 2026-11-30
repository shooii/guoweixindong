package defpackage;

import com.iflytek.sparkchain.utils.Encrypter;
import com.tencent.rtmp.TXLiveConstants;
import com.umeng.analytics.pro.bc;
import io.netty.channel.internal.ChannelUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class dx1 {
    public static final dx1 h = new dx1(4201, ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD, 1);
    public static final dx1 i = new dx1(TXLiveConstants.PUSH_EVT_ROOM_USER_VIDEO_STATE, Encrypter.BUFFER_SIZE, 1);
    public static final dx1 j;
    public static final dx1 k;
    public static final dx1 l;
    public static final dx1 m;
    public static final dx1 n;
    public static final dx1 o;
    public final int[] a;
    public final int[] b;
    public final ex1 c;
    public final ex1 d;
    public final int e;
    public final int f;
    public final int g;

    static {
        dx1 dx1Var = new dx1(67, 64, 1);
        j = dx1Var;
        k = new dx1(19, 16, 1);
        l = new dx1(285, bc.e, 0);
        dx1 dx1Var2 = new dx1(301, bc.e, 1);
        m = dx1Var2;
        n = dx1Var2;
        o = dx1Var;
    }

    public dx1(int i2, int i3, int i4) {
        this.f = i2;
        this.e = i3;
        this.g = i4;
        this.a = new int[i3];
        this.b = new int[i3];
        int i5 = 1;
        for (int i6 = 0; i6 < i3; i6++) {
            this.a[i6] = i5;
            i5 <<= 1;
            if (i5 >= i3) {
                i5 = (i5 ^ i2) & (i3 - 1);
            }
        }
        for (int i7 = 0; i7 < i3 - 1; i7++) {
            this.b[this.a[i7]] = i7;
        }
        this.c = new ex1(this, new int[]{0});
        this.d = new ex1(this, new int[]{1});
    }

    public static int a(int i2, int i3) {
        return i2 ^ i3;
    }

    public ex1 b(int i2, int i3) {
        if (i2 < 0) {
            ce4.a();
            return null;
        }
        if (i3 == 0) {
            return this.c;
        }
        int[] iArr = new int[i2 + 1];
        iArr[0] = i3;
        return new ex1(this, iArr);
    }

    public int c(int i2) {
        return this.a[i2];
    }

    public int d() {
        return this.g;
    }

    public ex1 e() {
        return this.d;
    }

    public int f() {
        return this.e;
    }

    public ex1 g() {
        return this.c;
    }

    public int h(int i2) {
        if (i2 != 0) {
            return this.a[(this.e - this.b[i2]) - 1];
        }
        throw new ArithmeticException();
    }

    public int i(int i2) {
        if (i2 != 0) {
            return this.b[i2];
        }
        ce4.a();
        return 0;
    }

    public int j(int i2, int i3) {
        if (i2 == 0 || i3 == 0) {
            return 0;
        }
        int[] iArr = this.a;
        int[] iArr2 = this.b;
        return iArr[(iArr2[i2] + iArr2[i3]) % (this.e - 1)];
    }

    public String toString() {
        return "GF(0x" + Integer.toHexString(this.f) + ',' + this.e + ')';
    }
}
