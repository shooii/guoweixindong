package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ob$a implements Runnable {
    public final /* synthetic */ ob a;

    public ob$a(ob obVar) {
        this.a = obVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ob obVar = this.a;
        if ((obVar.c0 & 1) != 0) {
            obVar.g0(0);
        }
        ob obVar2 = this.a;
        if ((obVar2.c0 & 4096) != 0) {
            obVar2.g0(108);
        }
        ob obVar3 = this.a;
        obVar3.Z = false;
        obVar3.c0 = 0;
    }
}
