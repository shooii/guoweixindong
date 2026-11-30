package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class dy1 implements fi2 {
    public final tz1 b;
    public final URL c;
    public final String d;
    public String e;
    public URL f;
    public volatile byte[] g;
    public int h;

    public dy1(URL url, tz1 tz1Var) {
        this.c = (URL) cw3.d(url);
        this.d = null;
        this.b = (tz1) cw3.d(tz1Var);
    }

    @Override // defpackage.fi2
    public void b(MessageDigest messageDigest) {
        messageDigest.update(d());
    }

    public String c() {
        String str = this.d;
        return str != null ? str : ((URL) cw3.d(this.c)).toString();
    }

    public final byte[] d() {
        if (this.g == null) {
            this.g = c().getBytes(fi2.a);
        }
        return this.g;
    }

    public Map e() {
        return this.b.a();
    }

    @Override // defpackage.fi2
    public boolean equals(Object obj) {
        if (obj instanceof dy1) {
            dy1 dy1Var = (dy1) obj;
            if (c().equals(dy1Var.c()) && this.b.equals(dy1Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final String f() {
        if (TextUtils.isEmpty(this.e)) {
            String string = this.d;
            if (TextUtils.isEmpty(string)) {
                string = ((URL) cw3.d(this.c)).toString();
            }
            this.e = Uri.encode(string, "@#&=*+-_.,:!?()/~'%;$");
        }
        return this.e;
    }

    public final URL g() {
        URL url = this.f;
        if (url != null) {
            return url;
        }
        URL url2 = new URL(f());
        this.f = url2;
        return url2;
    }

    public URL h() {
        return g();
    }

    @Override // defpackage.fi2
    public int hashCode() {
        int i = this.h;
        if (i != 0) {
            return i;
        }
        int iHashCode = c().hashCode();
        this.h = iHashCode;
        int iHashCode2 = (iHashCode * 31) + this.b.hashCode();
        this.h = iHashCode2;
        return iHashCode2;
    }

    public String toString() {
        return c();
    }

    public dy1(String str) {
        this(str, tz1.b);
    }

    public dy1(URL url) {
        this(url, tz1.b);
    }

    public dy1(String str, tz1 tz1Var) {
        this.c = null;
        this.d = cw3.b(str);
        this.b = (tz1) cw3.d(tz1Var);
    }
}
