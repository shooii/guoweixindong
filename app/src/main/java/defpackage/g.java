package defpackage;

import com.tencent.bugly.BuglyStrategy$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class g extends k {
    public final String c;
    public final String d;

    public g(kq kqVar, String str, String str2) {
        super(kqVar);
        this.c = str2;
        this.d = str;
    }

    @Override // defpackage.r0
    public String d() throws f53 {
        if (c().g() != 84) {
            throw f53.getNotFoundInstance();
        }
        StringBuilder sb = new StringBuilder();
        f(sb, 8);
        j(sb, 48, 20);
        k(sb, 68);
        return sb.toString();
    }

    @Override // defpackage.k
    public void h(StringBuilder sb, int i) {
        sb.append('(');
        sb.append(this.d);
        sb.append(i / BuglyStrategy$a.MAX_USERDATA_VALUE_LENGTH);
        sb.append(')');
    }

    @Override // defpackage.k
    public int i(int i) {
        return i % BuglyStrategy$a.MAX_USERDATA_VALUE_LENGTH;
    }

    public final void k(StringBuilder sb, int i) {
        int iF = b().f(i, 16);
        if (iF == 38400) {
            return;
        }
        sb.append('(');
        sb.append(this.c);
        sb.append(')');
        int i2 = iF % 32;
        int i3 = iF / 32;
        int i4 = (i3 % 12) + 1;
        int i5 = i3 / 12;
        if (i5 / 10 == 0) {
            sb.append('0');
        }
        sb.append(i5);
        if (i4 / 10 == 0) {
            sb.append('0');
        }
        sb.append(i4);
        if (i2 / 10 == 0) {
            sb.append('0');
        }
        sb.append(i2);
    }
}
