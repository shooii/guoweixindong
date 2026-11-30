package defpackage;

import android.net.Uri;
import com.bluetrum.utils.BluetoothUtils;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class m52 implements pn0 {
    public final pn0 a;
    public final int b;
    public final m52$a c;
    public final byte[] d;
    public int e;

    public m52(pn0 pn0Var, int i, m52$a m52_a) {
        fw3.d(i > 0);
        this.a = pn0Var;
        this.b = i;
        this.c = m52_a;
        this.d = new byte[1];
        this.e = i;
    }

    @Override // defpackage.pn0
    public long a(un0 un0Var) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.pn0
    public void close() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.pn0
    public Map f() {
        return this.a.f();
    }

    @Override // defpackage.pn0
    public Uri getUri() {
        return this.a.getUri();
    }

    @Override // defpackage.pn0
    public void i(s25 s25Var) {
        fw3.n(s25Var);
        this.a.i(s25Var);
    }

    public final boolean p() {
        if (this.a.read(this.d, 0, 1) == -1) {
            return false;
        }
        int i = (this.d[0] & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA) << 4;
        if (i == 0) {
            return true;
        }
        byte[] bArr = new byte[i];
        int i2 = i;
        int i3 = 0;
        while (i2 > 0) {
            int i4 = this.a.read(bArr, i3, i2);
            if (i4 == -1) {
                return false;
            }
            i3 += i4;
            i2 -= i4;
        }
        while (i > 0 && bArr[i - 1] == 0) {
            i--;
        }
        if (i > 0) {
            this.c.b(new op3(bArr, i));
        }
        return true;
    }

    @Override // defpackage.ln0
    public int read(byte[] bArr, int i, int i2) {
        int i3 = this.e;
        if (i3 == 0) {
            if (!p()) {
                return -1;
            }
            i3 = this.b;
            this.e = i3;
        }
        int i4 = this.a.read(bArr, i, Math.min(i3, i2));
        if (i4 != -1) {
            this.e -= i4;
        }
        return i4;
    }
}
