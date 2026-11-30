package defpackage;

import android.view.View;
import android.view.View$OnClickListener;
import net.bitdynamic.bitdynamicapp.view.MessageListActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class ox2 implements View$OnClickListener {
    public final /* synthetic */ MessageListActivity a;

    public /* synthetic */ ox2(MessageListActivity messageListActivity) {
        this.a = messageListActivity;
    }

    @Override // android.view.View$OnClickListener
    public final void onClick(View view) {
        MessageListActivity.L0(this.a, view);
    }
}
