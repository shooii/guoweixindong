package defpackage;

import android.content.IntentFilter;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ob$p extends ob$o {
    public final s45 c;
    public final /* synthetic */ ob d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ob$p(ob obVar, s45 s45Var) {
        super(obVar);
        this.d = obVar;
        this.c = s45Var;
    }

    @Override // defpackage.ob$o
    public IntentFilter b() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.TIME_SET");
        intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
        intentFilter.addAction("android.intent.action.TIME_TICK");
        return intentFilter;
    }

    @Override // defpackage.ob$o
    public int c() {
        return this.c.d() ? 2 : 1;
    }

    @Override // defpackage.ob$o
    public void d() {
        this.d.f();
    }
}
