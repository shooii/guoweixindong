package defpackage;

import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class uh5 extends uc5 {
    private final ViewGroup container;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uh5(ws1 ws1Var, ViewGroup viewGroup) {
        super(ws1Var, "Attempting to add fragment " + ws1Var + " to container " + viewGroup + " which is not a FragmentContainerView");
        ws1Var.getClass();
        viewGroup.getClass();
        this.container = viewGroup;
    }

    public final ViewGroup getContainer() {
        return this.container;
    }
}
