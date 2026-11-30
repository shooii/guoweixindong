package defpackage;

import android.content.Context;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class sp5 extends bl5 {
    public Map o;
    public String p;
    public String q;
    public String r;
    public byte[] s;
    public byte[] t;
    public boolean u;
    public String v;
    public Map w;
    public boolean x;

    public sp5(Context context, er5 er5Var) {
        super(context, er5Var);
        this.o = null;
        this.p = "";
        this.q = "";
        this.r = "";
        this.s = null;
        this.t = null;
        this.u = false;
        this.v = null;
        this.w = null;
        this.x = false;
    }

    @Override // defpackage.bl5
    public final byte[] O() {
        return this.s;
    }

    @Override // defpackage.bl5
    public final byte[] P() {
        return this.t;
    }

    @Override // defpackage.bl5
    public final boolean R() {
        return this.u;
    }

    @Override // defpackage.bl5
    public final String S() {
        return this.v;
    }

    @Override // defpackage.bl5
    public final boolean T() {
        return this.x;
    }

    public final void U(Map map) {
        this.w = map;
    }

    public final void V(String str) {
        this.v = str;
    }

    public final void W(Map map) {
        this.o = map;
    }

    public final void X(boolean z) {
        this.u = z;
    }

    public final void Y(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                if (bArr != null) {
                    try {
                        byteArrayOutputStream2.write(bl5.N(bArr));
                        byteArrayOutputStream2.write(bArr);
                    } catch (Throwable th) {
                        th = th;
                        byteArrayOutputStream = byteArrayOutputStream2;
                        try {
                            th.printStackTrace();
                            if (byteArrayOutputStream != null) {
                                byteArrayOutputStream.close();
                                return;
                            }
                            return;
                        } catch (Throwable th2) {
                            if (byteArrayOutputStream != null) {
                                try {
                                    byteArrayOutputStream.close();
                                } catch (IOException e) {
                                    e.printStackTrace();
                                }
                            }
                            throw th2;
                        }
                    }
                }
                this.t = byteArrayOutputStream2.toByteArray();
                byteArrayOutputStream2.close();
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public final void Z(String str) {
        this.q = str;
    }

    public final void a0(boolean z) {
        this.x = z;
    }

    @Override // defpackage.fl5
    public final Map b() {
        return this.o;
    }

    public final void b0(byte[] bArr) {
        this.s = bArr;
    }

    public final void c0(String str) {
        this.r = str;
    }

    public final void d0(String str) {
        if (TextUtils.isEmpty(str)) {
            this.p = "";
        } else {
            this.p = str;
        }
    }

    @Override // defpackage.fl5
    public final String j() {
        return this.q;
    }

    @Override // defpackage.zq5, defpackage.fl5
    public final String m() {
        return this.r;
    }

    @Override // defpackage.bl5, defpackage.fl5
    public final Map q() {
        return this.w;
    }

    @Override // defpackage.fl5
    public final String s() {
        return this.p;
    }

    @Override // defpackage.fl5
    public final String t() {
        return "loc";
    }
}
