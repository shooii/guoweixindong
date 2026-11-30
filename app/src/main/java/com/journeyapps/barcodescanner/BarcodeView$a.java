package com.journeyapps.barcodescanner;

import android.os.Handler$Callback;
import android.os.Message;
import defpackage.cn;
import defpackage.g14;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class BarcodeView$a implements Handler$Callback {
    public final /* synthetic */ BarcodeView a;

    public BarcodeView$a(BarcodeView barcodeView) {
        this.a = barcodeView;
    }

    @Override // android.os.Handler$Callback
    public boolean handleMessage(Message message) {
        int i = message.what;
        if (i == g14.g) {
            cn cnVar = (cn) message.obj;
            if (cnVar != null && BarcodeView.E(this.a) != null && BarcodeView.F(this.a) != BarcodeView$b.NONE) {
                BarcodeView.E(this.a).b(cnVar);
                if (BarcodeView.F(this.a) == BarcodeView$b.SINGLE) {
                    this.a.N();
                }
            }
            return true;
        }
        if (i == g14.f) {
            return true;
        }
        if (i != g14.h) {
            return false;
        }
        List list = (List) message.obj;
        if (BarcodeView.E(this.a) != null && BarcodeView.F(this.a) != BarcodeView$b.NONE) {
            BarcodeView.E(this.a).a(list);
        }
        return true;
    }
}
