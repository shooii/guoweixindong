package defpackage;

import android.view.View;
import android.view.View$OnClickListener;
import android.widget.ImageView;
import net.bitdynamic.bitdynamicapp.view.HelpSupportActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class k02 implements View$OnClickListener {
    public final /* synthetic */ HelpSupportActivity a;
    public final /* synthetic */ ImageView b;

    public /* synthetic */ k02(HelpSupportActivity helpSupportActivity, ImageView imageView) {
        this.a = helpSupportActivity;
        this.b = imageView;
    }

    @Override // android.view.View$OnClickListener
    public final void onClick(View view) {
        HelpSupportActivity.V0(this.a, this.b, view);
    }
}
