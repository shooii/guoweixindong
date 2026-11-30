package defpackage;

import android.net.Uri;
import android.util.Base64;
import cn.jpush.android.api.JThirdPlatFormInterface;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class nn0 extends nn {
    public un0 e;
    public byte[] f;
    public int g;
    public int h;

    public nn0() {
        super(false);
    }

    @Override // defpackage.pn0
    public long a(un0 un0Var) throws rp3, rn0 {
        byte[] bArrDecode;
        r(un0Var);
        this.e = un0Var;
        Uri uriNormalizeScheme = un0Var.a.normalizeScheme();
        String scheme = uriNormalizeScheme.getScheme();
        fw3.j(JThirdPlatFormInterface.KEY_DATA.equals(scheme), "Unsupported scheme: %s", scheme);
        String[] strArrH1 = f85.h1(uriNormalizeScheme.getSchemeSpecificPart(), ",");
        if (strArrH1.length != 2) {
            throw rp3.createForMalformedDataOfUnknownType("Unexpected URI format: " + uriNormalizeScheme, null);
        }
        String str = strArrH1[1];
        if (strArrH1[0].contains(";base64")) {
            try {
                bArrDecode = Base64.decode(str, 0);
                this.f = bArrDecode;
            } catch (IllegalArgumentException e) {
                throw rp3.createForMalformedDataOfUnknownType("Error while parsing Base64 encoded string: " + str, e);
            }
        } else {
            bArrDecode = f85.s0(URLDecoder.decode(str, StandardCharsets.US_ASCII.name()));
            this.f = bArrDecode;
        }
        long j = un0Var.g;
        if (j > bArrDecode.length) {
            this.f = null;
            throw new rn0(2008);
        }
        int i = (int) j;
        this.g = i;
        int length = bArrDecode.length - i;
        this.h = length;
        long j2 = un0Var.h;
        if (j2 != -1) {
            this.h = (int) Math.min(length, j2);
        }
        s(un0Var);
        long j3 = un0Var.h;
        return j3 != -1 ? j3 : this.h;
    }

    @Override // defpackage.pn0
    public void close() {
        if (this.f != null) {
            this.f = null;
            q();
        }
        this.e = null;
    }

    @Override // defpackage.pn0
    public Uri getUri() {
        un0 un0Var = this.e;
        if (un0Var != null) {
            return un0Var.a;
        }
        return null;
    }

    @Override // defpackage.ln0
    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.h;
        if (i3 == 0) {
            return -1;
        }
        int iMin = Math.min(i2, i3);
        System.arraycopy(f85.h(this.f), this.g, bArr, i, iMin);
        this.g += iMin;
        this.h -= iMin;
        p(iMin);
        return iMin;
    }
}
