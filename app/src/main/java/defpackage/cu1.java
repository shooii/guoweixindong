package defpackage;

import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class cu1 extends uc5 {
    private final ViewGroup parentContainer;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cu1(ws1 ws1Var, ViewGroup viewGroup) {
        super(ws1Var, "Attempting to use <fragment> tag to add fragment " + ws1Var + " to container " + viewGroup);
        ws1Var.getClass();
        this.parentContainer = viewGroup;
    }

    public final ViewGroup getParentContainer() {
        return this.parentContainer;
    }
}
