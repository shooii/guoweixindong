package com.umeng.analytics.pro;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class dn {
    private final ByteArrayOutputStream a;
    private final ep b;
    private ed c;

    public dn(ef efVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.a = byteArrayOutputStream;
        ep epVar = new ep(byteArrayOutputStream);
        this.b = epVar;
        this.c = efVar.a(epVar);
    }

    public String a(de deVar, String str) throws dk {
        try {
            return new String(a(deVar), str);
        } catch (UnsupportedEncodingException unused) {
            throw new dk("JVM DOES NOT SUPPORT ENCODING: " + str);
        }
    }

    public String b(de deVar) throws dk {
        return new String(a(deVar));
    }

    public dn() {
        this(new dx$a());
    }

    public byte[] a(de deVar) throws dk {
        this.a.reset();
        deVar.write(this.c);
        return this.a.toByteArray();
    }
}
