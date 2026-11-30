package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class vh5 extends uc5 {
    private final int containerId;
    private final ws1 expectedParentFragment;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vh5(ws1 ws1Var, ws1 ws1Var2, int i) {
        super(ws1Var, "Attempting to nest fragment " + ws1Var + " within the view of parent fragment " + ws1Var2 + " via container with ID " + i + " without using parent's childFragmentManager");
        ws1Var.getClass();
        ws1Var2.getClass();
        this.expectedParentFragment = ws1Var2;
        this.containerId = i;
    }

    public final int getContainerId() {
        return this.containerId;
    }

    public final ws1 getExpectedParentFragment() {
        return this.expectedParentFragment;
    }
}
