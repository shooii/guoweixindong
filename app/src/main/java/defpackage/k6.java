package defpackage;

import android.view.View;
import android.view.View$OnClickListener;
import java.io.File;
import net.bitdynamic.bitdynamicapp.view.AiMeetingDetailActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class k6 implements View$OnClickListener {
    public final /* synthetic */ AiMeetingDetailActivity a;
    public final /* synthetic */ View b;
    public final /* synthetic */ File c;

    public /* synthetic */ k6(AiMeetingDetailActivity aiMeetingDetailActivity, View view, File file) {
        this.a = aiMeetingDetailActivity;
        this.b = view;
        this.c = file;
    }

    @Override // android.view.View$OnClickListener
    public final void onClick(View view) {
        AiMeetingDetailActivity.g1(this.a, this.b, this.c, view);
    }
}
