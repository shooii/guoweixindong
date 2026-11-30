package cn.jiguang.ac;

import com.bluetrum.devicemanager.cmd.Command;
import defpackage.mq5;
import java.io.Serializable;
import java.text.DecimalFormat;
import java.util.Arrays;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class i implements Serializable, Cloneable, Comparable {
    private static final DecimalFormat e;
    protected g a;
    protected int b;
    protected int c;
    protected long d;

    static {
        DecimalFormat decimalFormat = new DecimalFormat();
        e = decimalFormat;
        decimalFormat.setMinimumIntegerDigits(3);
    }

    private static i a(g gVar, int i, int i2, long j, int i3, b bVar) {
        String str;
        i iVarA = a(gVar, i, i2, j, bVar != null);
        if (bVar == null) {
            return iVarA;
        }
        if (bVar.b() >= i3) {
            bVar.a(i3);
            iVarA.a(bVar);
            if (bVar.b() <= 0) {
                bVar.c();
                return iVarA;
            }
            str = "invalid record length";
        } else {
            str = "truncated record";
        }
        sk5.a(str);
        return null;
    }

    public abstract void a(b bVar);

    public abstract void a(c cVar, a aVar, boolean z);

    public abstract String b();

    public String c() {
        return b();
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        i iVar = (i) obj;
        if (this == iVar) {
            return 0;
        }
        int iCompareTo = this.a.compareTo(iVar.a);
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        int i = this.c - iVar.c;
        if (i != 0) {
            return i;
        }
        int i2 = this.b - iVar.b;
        if (i2 != 0) {
            return i2;
        }
        byte[] bArrA = a();
        byte[] bArrA2 = iVar.a();
        for (int i3 = 0; i3 < bArrA.length && i3 < bArrA2.length; i3++) {
            int i4 = (bArrA[i3] & Command.INFO_MAX_PACKET_SIZE) - (bArrA2[i3] & Command.INFO_MAX_PACKET_SIZE);
            if (i4 != 0) {
                return i4;
            }
        }
        return bArrA.length - bArrA2.length;
    }

    public g d() {
        return this.a;
    }

    public int e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof i)) {
            i iVar = (i) obj;
            if (this.b == iVar.b && this.c == iVar.c && this.a.equals(iVar.a)) {
                return Arrays.equals(a(), iVar.a());
            }
        }
        return false;
    }

    public int f() {
        return this.b;
    }

    public int g() {
        return this.c;
    }

    public long h() {
        return this.d;
    }

    public int hashCode() {
        int i = 0;
        for (byte b : a(true)) {
            i += (i << 3) + (b & Command.INFO_MAX_PACKET_SIZE);
        }
        return i;
    }

    public i i() {
        try {
            return (i) clone();
        } catch (CloneNotSupportedException unused) {
            mq5.a();
            return null;
        }
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.a);
        if (stringBuffer.length() < 8) {
            stringBuffer.append("\t");
        }
        if (stringBuffer.length() < 16) {
            stringBuffer.append("\t");
        }
        stringBuffer.append("\t");
        String strB = b();
        if (!strB.equals("")) {
            stringBuffer.append("\t");
            stringBuffer.append(strB);
        }
        return stringBuffer.toString();
    }

    public static i a(g gVar, int i, int i2) {
        return a(gVar, i, i2, 0L);
    }

    public static i a(g gVar, int i, int i2, long j) {
        if (gVar.a()) {
            return a(gVar, i, i2, j, false);
        }
        throw new j(gVar);
    }

    public static i a(b bVar, int i) {
        g gVar = new g(bVar);
        int iG = bVar.g();
        int iG2 = bVar.g();
        return i == 0 ? a(gVar, iG, iG2) : a(gVar, iG, iG2, bVar.h(), bVar.g(), bVar);
    }

    private static final i a(g gVar, int i, int i2, long j, boolean z) {
        m mVar = new m();
        mVar.a = gVar;
        mVar.b = i;
        mVar.c = i2;
        mVar.d = j;
        return mVar;
    }

    public void a(long j) {
        this.d = j;
    }

    public void a(c cVar, int i, a aVar) {
        this.a.a(cVar, aVar);
        cVar.c(this.b);
        cVar.c(this.c);
    }

    private void a(c cVar, boolean z) {
        this.a.a(cVar);
        cVar.c(this.b);
        cVar.c(this.c);
        cVar.a(z ? 0L : this.d);
        int iA = cVar.a();
        cVar.c(0);
        a(cVar, (a) null, true);
        cVar.a((cVar.a() - iA) - 2, iA);
    }

    public boolean a(i iVar) {
        return f() == iVar.f() && this.c == iVar.c && this.a.equals(iVar.a);
    }

    public byte[] a() {
        c cVar = new c();
        a(cVar, (a) null, true);
        return cVar.b();
    }

    private byte[] a(boolean z) {
        c cVar = new c();
        a(cVar, z);
        return cVar.b();
    }
}
