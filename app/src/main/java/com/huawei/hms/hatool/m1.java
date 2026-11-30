package com.huawei.hms.hatool;

import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class m1 {
    private static m1 b = new m1();
    private m1$a a = new m1$a(this);

    public static m1 d() {
        return b;
    }

    public void a(String str, String str2) {
        long jB = b();
        String strC = w0.c(str, str2);
        if (strC == null || strC.isEmpty()) {
            v.e("WorkKeyHandler", "get rsa pubkey config error");
            return;
        }
        if (jB == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strGenerateSecureRandomStr = EncryptUtil.generateSecureRandomStr(16);
            String strA = h0.a(strC, strGenerateSecureRandomStr);
            this.a.a(jCurrentTimeMillis);
            this.a.b(strGenerateSecureRandomStr);
            this.a.a(strA);
            return;
        }
        if (System.currentTimeMillis() - jB > 43200000) {
            String strGenerateSecureRandomStr2 = EncryptUtil.generateSecureRandomStr(16);
            String strA2 = h0.a(strC, strGenerateSecureRandomStr2);
            this.a.a(jB);
            this.a.b(strGenerateSecureRandomStr2);
            this.a.a(strA2);
        }
    }

    public long b() {
        return this.a.c;
    }

    public String c() {
        return this.a.a;
    }

    public String a() {
        return this.a.b;
    }

    public static /* synthetic */ m1$a a(m1 m1Var) {
        return m1Var.a;
    }
}
