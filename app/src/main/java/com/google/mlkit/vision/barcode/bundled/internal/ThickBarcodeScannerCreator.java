package com.google.mlkit.vision.barcode.bundled.internal;

import android.content.Context;
import defpackage.i16;
import defpackage.i52;
import defpackage.od3;
import defpackage.ov5;
import defpackage.t26;
import defpackage.z26;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ThickBarcodeScannerCreator extends z26 {
    @Override // defpackage.c36
    public t26 newBarcodeScanner(i52 i52Var, i16 i16Var) {
        return new ov5((Context) od3.y(i52Var), i16Var);
    }
}
