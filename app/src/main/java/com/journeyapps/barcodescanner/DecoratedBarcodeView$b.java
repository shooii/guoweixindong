package com.journeyapps.barcodescanner;

import defpackage.cn;
import defpackage.z74;
import defpackage.zm;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class DecoratedBarcodeView$b implements zm {
    public zm a;
    public final /* synthetic */ DecoratedBarcodeView b;

    public DecoratedBarcodeView$b(DecoratedBarcodeView decoratedBarcodeView, zm zmVar) {
        this.b = decoratedBarcodeView;
        this.a = zmVar;
    }

    @Override // defpackage.zm
    public void a(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            DecoratedBarcodeView.a(this.b).a((z74) it.next());
        }
        this.a.a(list);
    }

    @Override // defpackage.zm
    public void b(cn cnVar) {
        this.a.b(cnVar);
    }
}
