package com.amap.api.col.s;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bs$1 extends el {
    final /* synthetic */ String a;
    final /* synthetic */ String b;
    final /* synthetic */ String c;
    final /* synthetic */ String d;

    public bs$1(String str, String str2, String str3, String str4) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    @Override // com.amap.api.col.s.el
    public final void a() {
        bs$d bs_d = (bs$d) bs.g().get(this.a);
        if (bs_d == null) {
            return;
        }
        bs$a bs_a = bs_d.c;
        bs$b bs_bA = bs.a(bs.c, bs_d.a, bs_d.b, this.b, this.c, this.d);
        if (bs_bA == null || bs_a == null) {
            return;
        }
        bs_a.a(bs_bA);
    }
}
