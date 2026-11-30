package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class zk5 extends fl5 {
    public byte[] l;
    public Map m;

    public zk5(byte[] bArr, Map map) {
        this.l = bArr;
        this.m = map;
        d(fl5$a.SINGLE);
        f(fl5$c.HTTPS);
    }

    @Override // defpackage.fl5
    public final Map b() {
        return null;
    }

    @Override // defpackage.fl5
    public final String j() {
        return "https://adiu.amap.com/ws/device/adius";
    }

    @Override // defpackage.fl5
    public final Map q() {
        return this.m;
    }

    @Override // defpackage.fl5
    public final byte[] r() {
        return this.l;
    }
}
