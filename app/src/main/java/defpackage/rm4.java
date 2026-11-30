package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class rm4 implements pn0 {
    public final pn0 a;
    public long b;
    public Uri c = Uri.EMPTY;
    public Map d = Collections.EMPTY_MAP;

    public rm4(pn0 pn0Var) {
        this.a = (pn0) fw3.n(pn0Var);
    }

    @Override // defpackage.pn0
    public long a(un0 un0Var) {
        this.c = un0Var.a;
        this.d = Collections.EMPTY_MAP;
        try {
            return this.a.a(un0Var);
        } finally {
            Uri uri = getUri();
            if (uri != null) {
                this.c = uri;
            }
            this.d = f();
        }
    }

    @Override // defpackage.pn0
    public void close() {
        this.a.close();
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

    public long p() {
        return this.b;
    }

    public Uri q() {
        return this.c;
    }

    public Map r() {
        return this.d;
    }

    @Override // defpackage.ln0
    public int read(byte[] bArr, int i, int i2) {
        int i3 = this.a.read(bArr, i, i2);
        if (i3 != -1) {
            this.b += (long) i3;
        }
        return i3;
    }
}
