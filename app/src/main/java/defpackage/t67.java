package defpackage;

import android.content.ComponentName;
import android.os.Handler$Callback;
import android.os.Message;
import android.util.Log;
import com.huawei.hms.android.SystemUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class t67 implements Handler$Callback {
    public final /* synthetic */ i87 a;

    public /* synthetic */ t67(i87 i87Var, k57 k57Var) {
        this.a = i87Var;
    }

    @Override // android.os.Handler$Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            synchronized (i87.j(this.a)) {
                try {
                    q27 q27Var = (q27) message.obj;
                    a47 a47Var = (a47) i87.j(this.a).get(q27Var);
                    if (a47Var != null && a47Var.i()) {
                        if (a47Var.j()) {
                            a47Var.g("GmsClientSupervisor");
                        }
                        i87.j(this.a).remove(q27Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        }
        if (i != 1) {
            return false;
        }
        synchronized (i87.j(this.a)) {
            try {
                q27 q27Var2 = (q27) message.obj;
                a47 a47Var2 = (a47) i87.j(this.a).get(q27Var2);
                if (a47Var2 != null && a47Var2.a() == 3) {
                    Log.e("GmsClientSupervisor", "Timeout waiting for ServiceConnection callback ".concat(String.valueOf(q27Var2)), new Exception());
                    ComponentName componentNameB = a47Var2.b();
                    if (componentNameB == null) {
                        componentNameB = q27Var2.a();
                    }
                    if (componentNameB == null) {
                        String strC = q27Var2.c();
                        ew3.k(strC);
                        componentNameB = new ComponentName(strC, SystemUtils.UNKNOWN);
                    }
                    a47Var2.onServiceDisconnected(componentNameB);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }
}
