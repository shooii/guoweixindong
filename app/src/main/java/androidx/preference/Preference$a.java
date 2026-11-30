package androidx.preference;

import android.view.View;
import android.view.View$OnClickListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class Preference$a implements View$OnClickListener {
    public final /* synthetic */ Preference a;

    public Preference$a(Preference preference) {
        this.a = preference;
    }

    @Override // android.view.View$OnClickListener
    public void onClick(View view) {
        this.a.D(view);
    }
}
