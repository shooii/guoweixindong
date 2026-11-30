package androidx.profileinstaller;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ProfileInstallReceiver$a implements c$c {
    public final /* synthetic */ ProfileInstallReceiver a;

    public ProfileInstallReceiver$a(ProfileInstallReceiver profileInstallReceiver) {
        this.a = profileInstallReceiver;
    }

    @Override // androidx.profileinstaller.c$c
    public void a(int i, Object obj) {
        c.b.a(i, obj);
        this.a.setResultCode(i);
    }

    @Override // androidx.profileinstaller.c$c
    public void b(int i, Object obj) {
        c.b.b(i, obj);
    }
}
