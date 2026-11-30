package defpackage;

import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class zj5 extends zq5 {
    public byte[] l;
    public String m;

    public zj5(byte[] bArr, String str) {
        this.m = SdkVersion.MINI_VERSION;
        this.l = (byte[]) bArr.clone();
        this.m = str;
        d(fl5$a.SINGLE);
        f(fl5$c.HTTP);
    }

    @Override // defpackage.fl5
    public final Map b() {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/zip");
        map.put("Content-Length", String.valueOf(this.l.length));
        return map;
    }

    @Override // defpackage.fl5
    public final String j() {
        String strT = fr5.t(hj5.b);
        String str = this.m;
        byte[] bArrN = fr5.n(hj5.a);
        byte[] bArr = new byte[bArrN.length + 50];
        System.arraycopy(this.l, 0, bArr, 0, 50);
        System.arraycopy(bArrN, 0, bArr, 50, bArrN.length);
        return String.format(strT, SdkVersion.MINI_VERSION, str, SdkVersion.MINI_VERSION, "open", ar5.b(bArr));
    }

    @Override // defpackage.fl5
    public final boolean p() {
        return false;
    }

    @Override // defpackage.fl5
    public final Map q() {
        return null;
    }

    @Override // defpackage.fl5
    public final byte[] r() {
        return this.l;
    }
}
