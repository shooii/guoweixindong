package defpackage;

import android.view.View;
import android.view.WindowId;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class eh5 implements fh5 {
    public final WindowId a;

    public eh5(View view) {
        this.a = view.getWindowId();
    }

    public boolean equals(Object obj) {
        return (obj instanceof eh5) && ((eh5) obj).a.equals(this.a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }
}
