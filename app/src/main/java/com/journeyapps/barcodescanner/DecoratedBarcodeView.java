package com.journeyapps.barcodescanner;

import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import defpackage.c60;
import defpackage.g14;
import defpackage.hp0;
import defpackage.lo0;
import defpackage.no0;
import defpackage.p24;
import defpackage.v23;
import defpackage.w14;
import defpackage.ws0;
import defpackage.xm5;
import defpackage.zm;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class DecoratedBarcodeView extends FrameLayout {
    public BarcodeView a;
    public ViewfinderView b;
    public TextView c;

    public DecoratedBarcodeView(Context context) {
        super(context);
        d();
    }

    public static /* synthetic */ ViewfinderView a(DecoratedBarcodeView decoratedBarcodeView) {
        return decoratedBarcodeView.b;
    }

    public void b(zm zmVar) {
        this.a.I(new DecoratedBarcodeView$b(this, zmVar));
    }

    public void c(zm zmVar) {
        this.a.J(new DecoratedBarcodeView$b(this, zmVar));
    }

    public final void d() {
        e(null);
    }

    public final void e(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, p24.l);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(p24.m, w14.a);
        typedArrayObtainStyledAttributes.recycle();
        View.inflate(getContext(), resourceId, this);
        BarcodeView barcodeView = (BarcodeView) findViewById(g14.b);
        this.a = barcodeView;
        if (barcodeView == null) {
            xm5.a("There is no a com.journeyapps.barcodescanner.BarcodeView on provided layout with the id \"zxing_barcode_surface\".");
            return;
        }
        barcodeView.q(attributeSet);
        ViewfinderView viewfinderView = (ViewfinderView) findViewById(g14.l);
        this.b = viewfinderView;
        if (viewfinderView == null) {
            xm5.a("There is no a com.journeyapps.barcodescanner.ViewfinderView on provided layout with the id \"zxing_viewfinder_view\".");
        } else {
            viewfinderView.setCameraPreview(this.a);
            this.c = (TextView) findViewById(g14.k);
        }
    }

    public void f(Intent intent) {
        int intExtra;
        Set setA = lo0.a(intent);
        Map mapA = no0.a(intent);
        c60 c60Var = new c60();
        if (intent.hasExtra("SCAN_CAMERA_ID") && (intExtra = intent.getIntExtra("SCAN_CAMERA_ID", -1)) >= 0) {
            c60Var.k(intExtra);
        }
        if (intent.hasExtra("TORCH_ENABLED") && intent.getBooleanExtra("TORCH_ENABLED", false)) {
            k();
        }
        String stringExtra = intent.getStringExtra("PROMPT_MESSAGE");
        if (stringExtra != null) {
            setStatusText(stringExtra);
        }
        int intExtra2 = intent.getIntExtra("SCAN_TYPE", 0);
        String stringExtra2 = intent.getStringExtra("CHARACTER_SET");
        new v23().e(mapA);
        this.a.setCameraSettings(c60Var);
        this.a.setDecoderFactory(new ws0(setA, mapA, stringExtra2, intExtra2));
    }

    public void g() {
        this.a.u();
    }

    public BarcodeView getBarcodeView() {
        return (BarcodeView) findViewById(g14.b);
    }

    public c60 getCameraSettings() {
        return this.a.getCameraSettings();
    }

    public hp0 getDecoderFactory() {
        return this.a.getDecoderFactory();
    }

    public TextView getStatusView() {
        return this.c;
    }

    public ViewfinderView getViewFinder() {
        return this.b;
    }

    public void h() {
        this.a.v();
    }

    public void i() {
        this.a.y();
    }

    public void j() {
        this.a.setTorch(false);
    }

    public void k() {
        this.a.setTorch(true);
    }

    @Override // android.view.View, android.view.KeyEvent$Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 24) {
            k();
            return true;
        }
        if (i == 25) {
            j();
            return true;
        }
        if (i == 27 || i == 80) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void setCameraSettings(c60 c60Var) {
        this.a.setCameraSettings(c60Var);
    }

    public void setDecoderFactory(hp0 hp0Var) {
        this.a.setDecoderFactory(hp0Var);
    }

    public void setStatusText(String str) {
        TextView textView = this.c;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public DecoratedBarcodeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        e(attributeSet);
    }

    public void setTorchListener(DecoratedBarcodeView$a decoratedBarcodeView$a) {
    }
}
