package defpackage;

import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.EventListener$Factory;
import okhttp3.internal.Util;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class x75 implements EventListener$Factory {
    public final /* synthetic */ EventListener a;

    public /* synthetic */ x75(EventListener eventListener) {
        this.a = eventListener;
    }

    @Override // okhttp3.EventListener$Factory
    public final EventListener create(Call call) {
        return Util.a(this.a, call);
    }
}
