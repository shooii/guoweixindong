package defpackage;

import android.content.DialogInterface;
import android.content.DialogInterface$OnDismissListener;
import android.widget.ImageView;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class m11 implements DialogInterface$OnDismissListener {
    public final /* synthetic */ ImageView a;

    public /* synthetic */ m11(ImageView imageView) {
        this.a = imageView;
    }

    @Override // android.content.DialogInterface$OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        p11.a(this.a, dialogInterface);
    }
}
