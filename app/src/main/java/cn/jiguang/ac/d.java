package cn.jiguang.ac;

import defpackage.ym5;
import java.security.SecureRandom;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d implements Cloneable {
    private static SecureRandom d = new SecureRandom();
    private int a;
    private int b;
    private int[] c;

    public d(b bVar) {
        this(bVar.g());
        this.b = bVar.g();
        int i = 0;
        while (true) {
            int[] iArr = this.c;
            if (i >= iArr.length) {
                return;
            }
            iArr[i] = bVar.g();
            i++;
        }
    }

    public int a() {
        int iNextInt;
        int i = this.a;
        if (i >= 0) {
            return i;
        }
        synchronized (this) {
            try {
                iNextInt = this.a;
                if (iNextInt < 0) {
                    iNextInt = d.nextInt(65535);
                    this.a = iNextInt;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iNextInt;
    }

    public void b(int i) {
        int[] iArr = this.c;
        int i2 = iArr[i];
        if (i2 != 65535) {
            iArr[i] = i2 + 1;
        } else {
            uk5.a("DNS section count cannot be incremented");
        }
    }

    public int c(int i) {
        return this.c[i];
    }

    public Object clone() {
        d dVar = new d();
        dVar.a = this.a;
        dVar.b = this.b;
        int[] iArr = this.c;
        System.arraycopy(iArr, 0, dVar.c, 0, iArr.length);
        return dVar;
    }

    public String d(int i) {
        StringBuffer stringBuffer = new StringBuffer(";; ->>HEADER<<- ");
        stringBuffer.append(", id: " + a());
        stringBuffer.append("\n; ");
        for (int i2 = 0; i2 < 4; i2++) {
            stringBuffer.append(n.a(i2) + ": " + c(i2) + " ");
        }
        return stringBuffer.toString();
    }

    public String toString() {
        return d(b());
    }

    public int c() {
        return this.b;
    }

    public int b() {
        return this.b & 15;
    }

    public void a(int i) {
        if (i < 0 || i > 65535) {
            ym5.a("DNS message ID ", i, " is out of range");
        } else {
            this.a = i;
        }
    }

    public d(int i) {
        this.b = 256;
        d();
        a(i);
    }

    public void a(c cVar) {
        cVar.c(a());
        cVar.c(this.b);
        int i = 0;
        while (true) {
            int[] iArr = this.c;
            if (i >= iArr.length) {
                return;
            }
            cVar.c(iArr[i]);
            i++;
        }
    }

    public d() {
        this.b = 256;
        d();
    }

    private void d() {
        this.c = new int[4];
        this.b = 256;
        this.a = -1;
    }
}
