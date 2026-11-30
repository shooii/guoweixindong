package defpackage;

import android.app.Dialog;
import android.view.View;
import android.view.View$OnClickListener;
import java.io.File;
import net.bitdynamic.bitdynamicapp.view.AiMeetingDetailActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class u5 implements View$OnClickListener {
    public final /* synthetic */ AiMeetingDetailActivity a;
    public final /* synthetic */ File b;
    public final /* synthetic */ View c;
    public final /* synthetic */ Dialog d;

    public /* synthetic */ u5(AiMeetingDetailActivity aiMeetingDetailActivity, File file, View view, Dialog dialog) {
        this.a = aiMeetingDetailActivity;
        this.b = file;
        this.c = view;
        this.d = dialog;
    }

    @Override // android.view.View$OnClickListener
    public final void onClick(View view) {
        AiMeetingDetailActivity.X0(this.a, this.b, this.c, this.d, view);
    }
}
