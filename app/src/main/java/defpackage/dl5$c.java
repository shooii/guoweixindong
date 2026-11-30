package defpackage;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class dl5$c implements Cloneable {
    public String a = "";
    public fl5$b b = fl5$b.FIRST_NONDEGRADE;
    public String c = "";
    public String d = "";
    public String e = "";
    public long f = 0;
    public long g = 0;
    public long h = 0;
    public long i = 0;
    public long j = 0;
    public String k = "-";
    public String l = "-";
    public int m = 0;
    public int n = 0;

    public final dl5$c a() {
        try {
            return (dl5$c) super.clone();
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public final String b() {
        String str;
        String strConcat;
        if (TextUtils.isEmpty(this.c)) {
            str = "-#";
        } else {
            str = this.c + "#";
        }
        if (TextUtils.isEmpty(this.d)) {
            strConcat = str.concat("-#");
        } else {
            strConcat = str + this.d + "#";
        }
        StringBuilder sb = new StringBuilder(strConcat + this.b.a() + "#");
        sb.append(this.h);
        sb.append("#");
        StringBuilder sb2 = new StringBuilder(sb.toString() + this.j + "#");
        sb2.append(this.f);
        String strF = xq5.f(rk5.a(sb2.toString().getBytes(), "YXBtX25ldHdvcmtf".getBytes()));
        dl5.h();
        return strF;
    }

    public final /* synthetic */ Object clone() {
        return a();
    }

    public final String toString() {
        return "RequestInfo{csid='" + this.a + "', degradeType=" + this.b + ", serverIp='" + this.c + "', path='" + this.d + "', hostname='" + this.e + "', totalTime=" + this.f + ", DNSTime=" + this.g + ", connectionTime=" + this.h + ", writeTime=" + this.i + ", readTime=" + this.j + ", serverTime='" + this.k + "', datasize='" + this.l + "', errorcode=" + this.m + ", errorcodeSub=" + this.n + '}';
    }
}
