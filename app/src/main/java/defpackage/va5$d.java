package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class va5$d extends va5$f {
    public va5$d(int i, Class cls, int i2) {
        super(i, cls, i2);
    }

    @Override // defpackage.va5$f
    public /* bridge */ /* synthetic */ Object c(View view) {
        return h(view);
    }

    @Override // defpackage.va5$f
    public /* bridge */ /* synthetic */ void d(View view, Object obj) {
        i(view, (Boolean) obj);
    }

    @Override // defpackage.va5$f
    public /* bridge */ /* synthetic */ boolean g(Object obj, Object obj2) {
        return j((Boolean) obj, (Boolean) obj2);
    }

    public Boolean h(View view) {
        return Boolean.valueOf(va5$l.c(view));
    }

    public void i(View view, Boolean bool) {
        va5$l.g(view, bool.booleanValue());
    }

    public boolean j(Boolean bool, Boolean bool2) {
        return !a(bool, bool2);
    }
}
