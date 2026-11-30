package defpackage;

import android.media.CamcorderProfile;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class l00$a implements ny {
    public final /* synthetic */ l00 a;

    public l00$a(l00 l00Var) {
        this.a = l00Var;
    }

    @Override // defpackage.ny
    public CamcorderProfile a(int i, int i2) {
        return CamcorderProfile.get(i, i2);
    }

    @Override // defpackage.ny
    public boolean b(int i, int i2) {
        return CamcorderProfile.hasProfile(i, i2);
    }
}
