package defpackage;

import android.view.View;
import android.view.View$OnClickListener;
import androidx.appcompat.app.a;
import net.bitdynamic.bitdynamicapp.view.LoginActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class lo2 implements View$OnClickListener {
    public final /* synthetic */ LoginActivity a;
    public final /* synthetic */ a b;

    public /* synthetic */ lo2(LoginActivity loginActivity, a aVar) {
        this.a = loginActivity;
        this.b = aVar;
    }

    @Override // android.view.View$OnClickListener
    public final void onClick(View view) {
        LoginActivity.J0(this.a, this.b, view);
    }
}
