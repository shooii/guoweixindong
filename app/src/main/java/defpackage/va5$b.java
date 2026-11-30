package defpackage;

import android.text.TextUtils;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class va5$b extends va5$f {
    public va5$b(int i, Class cls, int i2, int i3) {
        super(i, cls, i2, i3);
    }

    @Override // defpackage.va5$f
    public /* bridge */ /* synthetic */ Object c(View view) {
        return h(view);
    }

    @Override // defpackage.va5$f
    public /* bridge */ /* synthetic */ void d(View view, Object obj) {
        i(view, (CharSequence) obj);
    }

    @Override // defpackage.va5$f
    public /* bridge */ /* synthetic */ boolean g(Object obj, Object obj2) {
        return j((CharSequence) obj, (CharSequence) obj2);
    }

    public CharSequence h(View view) {
        return va5$l.b(view);
    }

    public void i(View view, CharSequence charSequence) {
        va5$l.h(view, charSequence);
    }

    public boolean j(CharSequence charSequence, CharSequence charSequence2) {
        return !TextUtils.equals(charSequence, charSequence2);
    }
}
