package defpackage;

import android.view.View;
import android.view.View$OnLongClickListener;
import net.bitdynamic.bitdynamicapp.view.ImagePreviewActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class f72 implements View$OnLongClickListener {
    public final /* synthetic */ ImagePreviewActivity a;
    public final /* synthetic */ String b;

    public /* synthetic */ f72(ImagePreviewActivity imagePreviewActivity, String str) {
        this.a = imagePreviewActivity;
        this.b = str;
    }

    @Override // android.view.View$OnLongClickListener
    public final boolean onLongClick(View view) {
        return ImagePreviewActivity.x0(this.a, this.b, view);
    }
}
