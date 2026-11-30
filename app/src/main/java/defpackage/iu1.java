package defpackage;

import android.view.ViewGroup;
import android.view.ViewGroup$LayoutParams;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView$f0;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class iu1 extends RecyclerView$f0 {
    public iu1(FrameLayout frameLayout) {
        super(frameLayout);
    }

    public static iu1 N(ViewGroup viewGroup) {
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new ViewGroup$LayoutParams(-1, -1));
        frameLayout.setId(va5.j());
        frameLayout.setSaveEnabled(false);
        return new iu1(frameLayout);
    }

    public FrameLayout O() {
        return (FrameLayout) this.a;
    }
}
