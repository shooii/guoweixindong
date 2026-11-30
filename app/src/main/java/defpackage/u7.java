package defpackage;

import android.view.View;
import android.view.View$OnClickListener;
import java.io.File;
import net.bitdynamic.bitdynamicapp.view.AiMeetingSummaryActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class u7 implements View$OnClickListener {
    public final /* synthetic */ AiMeetingSummaryActivity a;
    public final /* synthetic */ File b;

    public /* synthetic */ u7(AiMeetingSummaryActivity aiMeetingSummaryActivity, File file) {
        this.a = aiMeetingSummaryActivity;
        this.b = file;
    }

    @Override // android.view.View$OnClickListener
    public final void onClick(View view) {
        AiMeetingSummaryActivity.N0(this.a, this.b, view);
    }
}
