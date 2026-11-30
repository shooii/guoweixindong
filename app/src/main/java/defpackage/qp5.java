package defpackage;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class qp5 extends zq5 {
    public Map l = null;
    public Map m = null;
    public String n = "";
    public byte[] o = null;
    public String p = null;

    public final void J(Map map) {
        this.l = map;
    }

    public final void K(byte[] bArr) {
        this.o = bArr;
    }

    public final void L(String str) {
        this.n = str;
    }

    public final void M(Map map) {
        this.m = map;
    }

    public final void N(String str) {
        this.p = str;
    }

    @Override // defpackage.fl5
    public final Map b() {
        return this.l;
    }

    @Override // defpackage.fl5
    public final String j() {
        return this.n;
    }

    @Override // defpackage.zq5, defpackage.fl5
    public final String m() {
        return !TextUtils.isEmpty(this.p) ? this.p : super.m();
    }

    @Override // defpackage.fl5
    public final Map q() {
        return this.m;
    }

    @Override // defpackage.fl5
    public final byte[] r() {
        return this.o;
    }
}
