package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class br5$b extends km5 {
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ long d;
    public final /* synthetic */ JSONObject e;

    public br5$b(boolean z, Context context, long j, JSONObject jSONObject) {
        this.b = z;
        this.c = context;
        this.d = j;
        this.e = jSONObject;
    }

    @Override // defpackage.km5
    public final void a() {
        if (this.b) {
            ArrayList arrayListC = br5.c(br5.b(this.c));
            int size = arrayListC.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayListC.get(i);
                i++;
                br5.e(this.c, ((File) obj).getName());
            }
        }
        br5.q(this.c);
        br5.f(this.c, this.e, this.d);
        boolean zK = br5.k(this.c, this.e);
        if (zK) {
            br5.o(this.c, br5.a(this.d));
        }
        if (this.b) {
            br5.n(this.c);
        }
        if (zK) {
            return;
        }
        br5.e(this.c, br5.a(this.d));
    }
}
