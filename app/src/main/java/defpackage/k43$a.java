package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import net.bitdynamic.bitdynamicapp.R$string;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class k43$a implements m3$b {
    public final /* synthetic */ Context a;
    public final /* synthetic */ k43 b;

    public k43$a(k43 k43Var, Context context) {
        this.b = k43Var;
        this.a = context;
    }

    public static /* synthetic */ void b(Context context) {
        r05.d(context, context.getString(R$string.W0));
    }

    @Override // defpackage.m3$b
    public void a(long j, double d) {
        k43 k43Var = this.b;
        if (d > 800.0d) {
            k43.d(k43Var, k43.b(k43Var) + 1);
        } else {
            k43.d(k43Var, 0);
        }
        if (k43.b(this.b) >= 3) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - k43.a(this.b) > 30000) {
                k43.c(this.b, jCurrentTimeMillis);
                Log.e("AABB", "⚠️ 弱网提示（连续3次）");
                new Handler(Looper.getMainLooper()).post(new j43(this.a));
            }
        }
    }

    @Override // defpackage.m3$b
    public void onDisconnected() {
    }
}
