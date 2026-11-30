package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class br5$a extends km5 {
    public final /* synthetic */ Context b;

    public br5$a(Context context) {
        this.b = context;
    }

    @Override // defpackage.km5
    public final void a() {
        ArrayList arrayListC = br5.c(br5.b(this.b));
        int size = arrayListC.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListC.get(i);
            i++;
            br5.e(this.b, ((File) obj).getName());
        }
        br5.n(this.b);
    }
}
