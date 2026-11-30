package defpackage;

import net.bitdynamic.bitdynamicapp.view.WarrantyOrderActivity$b;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class gf5 implements Runnable {
    public final /* synthetic */ WarrantyOrderActivity$b a;
    public final /* synthetic */ String b;

    public /* synthetic */ gf5(WarrantyOrderActivity$b warrantyOrderActivity$b, String str) {
        this.a = warrantyOrderActivity$b;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WarrantyOrderActivity$b.b(this.a, this.b);
    }
}
