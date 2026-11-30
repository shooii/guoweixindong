package com.huawei.hms.hatool;

import com.huawei.secure.android.common.encrypt.hash.SHA;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class j$a extends e0 {
    String a;
    String b;

    public j$a(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    @Override // com.huawei.hms.hatool.e0
    public String a() {
        return z.d(this.a, this.b);
    }

    @Override // com.huawei.hms.hatool.e0
    public String b() {
        return z.g(this.a, this.b);
    }

    @Override // com.huawei.hms.hatool.e0
    public String c() {
        return z.j(this.a, this.b);
    }

    @Override // com.huawei.hms.hatool.e0
    public int d() {
        return (z.h(this.a, this.b) ? 1 : 0) | (z.k(this.a, this.b) ? 4 : 0) | (z.e(this.a, this.b) ? 2 : 0);
    }

    @Override // com.huawei.hms.hatool.e0
    public String a(String str) {
        return SHA.sha256Encrypt(str);
    }
}
