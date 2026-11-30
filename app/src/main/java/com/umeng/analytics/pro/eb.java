package com.umeng.analytics.pro;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class eb {
    public final String a;
    public final byte b;
    public final int c;

    public eb(String str, byte b, int i) {
        this.a = str;
        this.b = b;
        this.c = i;
    }

    public boolean a(eb ebVar) {
        return this.a.equals(ebVar.a) && this.b == ebVar.b && this.c == ebVar.c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof eb) {
            return a((eb) obj);
        }
        return false;
    }

    public String toString() {
        return "<TMessage name:'" + this.a + "' type: " + ((int) this.b) + " seqid:" + this.c + ">";
    }

    public eb() {
        this("", (byte) 0, 0);
    }
}
