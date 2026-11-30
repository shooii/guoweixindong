package defpackage;

import android.app.Activity;
import android.widget.EditText;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class m61 implements Runnable {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ EditText b;

    public /* synthetic */ m61(Activity activity, EditText editText) {
        this.a = activity;
        this.b = editText;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n61.a(this.a, this.b);
    }
}
