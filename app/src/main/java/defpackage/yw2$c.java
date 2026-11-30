package defpackage;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class yw2$c extends FrameLayout implements bd0 {
    public final CollapsibleActionView a;

    /* JADX WARN: Multi-variable type inference failed */
    public yw2$c(View view) {
        super(view.getContext());
        this.a = (CollapsibleActionView) view;
        addView(view);
    }

    public View a() {
        return (View) this.a;
    }

    @Override // defpackage.bd0
    public void onActionViewCollapsed() {
        this.a.onActionViewCollapsed();
    }

    @Override // defpackage.bd0
    public void onActionViewExpanded() {
        this.a.onActionViewExpanded();
    }
}
