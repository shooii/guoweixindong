package defpackage;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class hy1 {
    public static final Object a = new Object();
    public static i87 b = null;
    public static HandlerThread c = null;
    public static Executor d = null;
    public static boolean e = false;

    public static hy1 a(Context context) {
        i87 i87Var;
        synchronized (a) {
            try {
                i87Var = b;
                if (i87Var == null) {
                    i87Var = new i87(context.getApplicationContext(), e ? b().getLooper() : context.getMainLooper(), d);
                    b = i87Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i87Var;
    }

    public static HandlerThread b() {
        synchronized (a) {
            try {
                HandlerThread handlerThread = c;
                if (handlerThread != null) {
                    return handlerThread;
                }
                HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                c = handlerThread2;
                handlerThread2.start();
                return c;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void c(q27 q27Var, ServiceConnection serviceConnection, String str);

    public final void d(String str, String str2, int i, ServiceConnection serviceConnection, String str3, boolean z) {
        c(new q27(str, str2, 4225, z), serviceConnection, str3);
    }

    public abstract boolean e(q27 q27Var, ServiceConnection serviceConnection, String str, Executor executor);
}
