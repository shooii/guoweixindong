package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.os.PowerManager;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ob$n extends ob$o {
    public final PowerManager c;
    public final /* synthetic */ ob d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ob$n(ob obVar, Context context) {
        super(obVar);
        this.d = obVar;
        this.c = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    @Override // defpackage.ob$o
    public IntentFilter b() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
        return intentFilter;
    }

    @Override // defpackage.ob$o
    public int c() {
        return ob$i.a(this.c) ? 2 : 1;
    }

    @Override // defpackage.ob$o
    public void d() {
        this.d.f();
    }
}
