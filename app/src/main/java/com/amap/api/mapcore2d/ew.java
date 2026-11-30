package com.amap.api.mapcore2d;

import android.text.TextUtils;
import java.net.Proxy;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class ew {
    int c = 20000;
    int d = 20000;
    Proxy e = null;

    public final void a(int i) {
        this.c = i;
    }

    public byte[] a_() {
        return null;
    }

    public final void b(int i) {
        this.d = i;
    }

    public abstract Map<String, String> f();

    public abstract Map<String, String> g();

    public abstract String h();

    public String l() {
        byte[] bArrA_ = a_();
        if (bArrA_ == null || bArrA_.length == 0) {
            return h();
        }
        Map<String, String> mapG = g();
        if (mapG == null) {
            return h();
        }
        String strA = eu.a(mapG);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(h());
        stringBuffer.append("?");
        stringBuffer.append(strA);
        return stringBuffer.toString();
    }

    public String m() {
        return "";
    }

    public boolean n() {
        return !TextUtils.isEmpty(m());
    }

    public boolean o() {
        return false;
    }

    public byte[] p() {
        byte[] bArrA_ = a_();
        if (bArrA_ == null || bArrA_.length == 0) {
            String strA = eu.a(g());
            if (!TextUtils.isEmpty(strA)) {
                return db.a(strA);
            }
        }
        return bArrA_;
    }

    public final void a(Proxy proxy) {
        this.e = proxy;
    }
}
