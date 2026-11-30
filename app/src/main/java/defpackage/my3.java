package defpackage;

import android.content.Context;
import androidx.profileinstaller.ProfileInstallerInitializer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class my3 implements Runnable {
    public final /* synthetic */ Context a;

    public /* synthetic */ my3(Context context) {
        this.a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ProfileInstallerInitializer.c(this.a);
    }
}
