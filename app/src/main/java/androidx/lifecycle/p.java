package androidx.lifecycle;

import android.app.Fragment;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class p extends Fragment {
    public static final p$b b = new p$b(null);
    public p$a a;

    public final void b(p$a p_a) {
        if (p_a != null) {
            p_a.a();
        }
    }

    public final void c(p$a p_a) {
        if (p_a != null) {
            p_a.onResume();
        }
    }

    public final void d(p$a p_a) {
        if (p_a != null) {
            p_a.onStart();
        }
    }

    @Override // android.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        b(this.a);
        a(g$a.ON_CREATE);
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        a(g$a.ON_DESTROY);
        this.a = null;
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
        a(g$a.ON_PAUSE);
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        c(this.a);
        a(g$a.ON_RESUME);
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        d(this.a);
        a(g$a.ON_START);
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        a(g$a.ON_STOP);
    }

    public final void a(g$a g_a) {
    }
}
