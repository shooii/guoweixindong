package defpackage;

import android.widget.LinearLayout;
import android.widget.TextView;
import net.bitdynamic.bitdynamicapp.view.MoreTranslateActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class r13 implements aj3 {
    public final /* synthetic */ LinearLayout a;
    public final /* synthetic */ TextView b;

    public /* synthetic */ r13(LinearLayout linearLayout, TextView textView) {
        this.a = linearLayout;
        this.b = textView;
    }

    public final void onChanged(Object obj) {
        MoreTranslateActivity.M0(this.a, this.b, (String) obj);
    }
}
