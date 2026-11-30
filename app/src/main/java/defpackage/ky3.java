package defpackage;

import android.content.Context;
import android.view.Choreographer$FrameCallback;
import androidx.profileinstaller.ProfileInstallerInitializer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class ky3 implements Choreographer$FrameCallback {
    public final /* synthetic */ ProfileInstallerInitializer a;
    public final /* synthetic */ Context b;

    public /* synthetic */ ky3(ProfileInstallerInitializer profileInstallerInitializer, Context context) {
        this.a = profileInstallerInitializer;
        this.b = context;
    }

    @Override // android.view.Choreographer$FrameCallback
    public final void doFrame(long j) {
        ProfileInstallerInitializer.e(this.a, this.b, j);
    }
}
