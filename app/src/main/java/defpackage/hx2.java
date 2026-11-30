package defpackage;

import android.view.View;
import android.view.View$OnClickListener;
import net.bitdynamic.bitdynamicapp.view.MessageDetailActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class hx2 implements View$OnClickListener {
    public final /* synthetic */ MessageDetailActivity a;

    public /* synthetic */ hx2(MessageDetailActivity messageDetailActivity) {
        this.a = messageDetailActivity;
    }

    @Override // android.view.View$OnClickListener
    public final void onClick(View view) {
        MessageDetailActivity.L0(this.a, view);
    }
}
