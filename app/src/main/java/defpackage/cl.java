package defpackage;

import net.bitdynamic.bitdynamicapp.view.AvatarSelectActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class cl implements Runnable {
    public final /* synthetic */ AvatarSelectActivity a;
    public final /* synthetic */ String b;

    public /* synthetic */ cl(AvatarSelectActivity avatarSelectActivity, String str) {
        this.a = avatarSelectActivity;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AvatarSelectActivity.L0(this.a, this.b);
    }
}
