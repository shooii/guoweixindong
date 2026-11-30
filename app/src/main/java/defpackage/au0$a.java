package defpackage;

import android.graphics.ImageDecoder$DecodeException;
import android.graphics.ImageDecoder$OnPartialImageListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class au0$a implements ImageDecoder$OnPartialImageListener {
    public final /* synthetic */ au0 a;

    public au0$a(au0 au0Var) {
        this.a = au0Var;
    }

    @Override // android.graphics.ImageDecoder$OnPartialImageListener
    public boolean onPartialImage(ImageDecoder$DecodeException imageDecoder$DecodeException) {
        return false;
    }
}
