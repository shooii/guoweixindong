package com.journeyapps.barcodescanner;

import android.content.Context;
import android.os.Handler;
import android.os.Handler$Callback;
import android.util.AttributeSet;
import defpackage.d85;
import defpackage.dp0;
import defpackage.hp0;
import defpackage.lp0;
import defpackage.np0;
import defpackage.oo0;
import defpackage.ws0;
import defpackage.zm;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class BarcodeView extends a {
    public BarcodeView$b B;
    public zm C;
    public np0 D;
    public hp0 E;
    public Handler F;
    public final Handler$Callback G;

    public BarcodeView(Context context) {
        super(context);
        this.B = BarcodeView$b.NONE;
        this.C = null;
        this.G = new BarcodeView$a(this);
        K();
    }

    public static /* synthetic */ zm E(BarcodeView barcodeView) {
        return barcodeView.C;
    }

    public static /* synthetic */ BarcodeView$b F(BarcodeView barcodeView) {
        return barcodeView.B;
    }

    public final dp0 G() {
        if (this.E == null) {
            this.E = H();
        }
        lp0 lp0Var = new lp0();
        HashMap map = new HashMap();
        map.put(oo0.NEED_RESULT_POINT_CALLBACK, lp0Var);
        dp0 dp0VarA = this.E.a(map);
        lp0Var.b(dp0VarA);
        return dp0VarA;
    }

    public hp0 H() {
        return new ws0();
    }

    public void I(zm zmVar) {
        this.B = BarcodeView$b.CONTINUOUS;
        this.C = zmVar;
        L();
    }

    public void J(zm zmVar) {
        this.B = BarcodeView$b.SINGLE;
        this.C = zmVar;
        L();
    }

    public final void K() {
        this.E = new ws0();
        this.F = new Handler(this.G);
    }

    public final void L() {
        M();
        if (this.B == BarcodeView$b.NONE || !t()) {
            return;
        }
        np0 np0Var = new np0(getCameraInstance(), G(), this.F);
        this.D = np0Var;
        np0Var.i(getPreviewFramingRect());
        this.D.k();
    }

    public final void M() {
        np0 np0Var = this.D;
        if (np0Var != null) {
            np0Var.l();
            this.D = null;
        }
    }

    public void N() {
        this.B = BarcodeView$b.NONE;
        this.C = null;
        M();
    }

    public hp0 getDecoderFactory() {
        return this.E;
    }

    public void setDecoderFactory(hp0 hp0Var) {
        d85.a();
        this.E = hp0Var;
        np0 np0Var = this.D;
        if (np0Var != null) {
            np0Var.j(G());
        }
    }

    @Override // com.journeyapps.barcodescanner.a
    public void u() {
        M();
        super.u();
    }

    @Override // com.journeyapps.barcodescanner.a
    public void x() {
        super.x();
        L();
    }

    public BarcodeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.B = BarcodeView$b.NONE;
        this.C = null;
        this.G = new BarcodeView$a(this);
        K();
    }
}
