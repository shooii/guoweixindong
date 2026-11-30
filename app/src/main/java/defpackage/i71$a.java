package defpackage;

import android.widget.EditText;
import androidx.emoji2.text.c$e;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class i71$a extends c$e {
    public final Reference a;

    public i71$a(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override // androidx.emoji2.text.c$e
    public void b() {
        super.b();
        i71.b((EditText) this.a.get(), 1);
    }
}
