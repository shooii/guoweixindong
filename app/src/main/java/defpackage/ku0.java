package defpackage;

import android.animation.Animator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class ku0 implements d70$a {
    public final /* synthetic */ Animator a;
    public final /* synthetic */ sk4$c b;

    public /* synthetic */ ku0(Animator animator, sk4$c sk4_c) {
        this.a = animator;
        this.b = sk4_c;
    }

    @Override // defpackage.d70$a
    public final void onCancel() {
        qu0.w(this.a, this.b);
    }
}
