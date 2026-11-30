package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.u;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class HelpSupportActivity$a extends RecyclerView.u {
    public final /* synthetic */ HelpSupportActivity a;

    public HelpSupportActivity$a(HelpSupportActivity helpSupportActivity) {
        this.a = helpSupportActivity;
    }

    public void b(RecyclerView recyclerView, int i, int i2) {
        super.b(recyclerView, i, i2);
        LinearLayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null) {
            return;
        }
        int iA2 = layoutManager.a2();
        if (layoutManager.Y() == 0 || iA2 == -1 || iA2 != layoutManager.Y() - 1) {
            return;
        }
        HelpSupportActivity.Z0(this.a, iA2);
    }
}
