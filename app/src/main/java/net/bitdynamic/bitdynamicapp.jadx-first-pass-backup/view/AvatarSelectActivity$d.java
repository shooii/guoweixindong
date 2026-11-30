package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.b0;
import androidx.recyclerview.widget.RecyclerView.o;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AvatarSelectActivity$d extends RecyclerView.o {
    public int a;
    public final /* synthetic */ AvatarSelectActivity b;

    public AvatarSelectActivity$d(AvatarSelectActivity avatarSelectActivity, int i) {
        this.b = avatarSelectActivity;
        this.a = i;
    }

    public void e(Rect rect, View view, RecyclerView recyclerView, RecyclerView.b0 recyclerView.b0) {
        if (recyclerView.g0(view) >= 3) {
            rect.top = this.a;
        }
    }
}
