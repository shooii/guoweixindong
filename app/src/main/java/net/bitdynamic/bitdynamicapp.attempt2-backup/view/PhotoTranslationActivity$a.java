package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.graphics.Bitmap;
import androidx.camera.core.c;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class PhotoTranslationActivity$a extends i62$e {
    public final /* synthetic */ PhotoTranslationActivity a;

    public PhotoTranslationActivity$a(PhotoTranslationActivity photoTranslationActivity) {
        this.a = photoTranslationActivity;
    }

    public void c(c cVar) {
        Bitmap bitmapB1 = PhotoTranslationActivity.b1(this.a, cVar);
        PhotoTranslationActivity.a1(this.a, "photo_translation_" + System.currentTimeMillis() + ".png");
        PhotoTranslationActivity.c1(this.a, bitmapB1);
        cVar.close();
    }

    public void d(m62 m62Var) {
        super.d(m62Var);
    }
}
