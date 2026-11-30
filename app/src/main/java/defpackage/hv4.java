package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class hv4 implements mz1 {
    public static final List b = new ArrayList(50);
    public final Handler a;

    public hv4(Handler handler) {
        this.a = handler;
    }

    public static /* synthetic */ void o(hv4$b hv4_b) {
        q(hv4_b);
    }

    public static hv4$b p() {
        hv4$b hv4_b;
        List list = b;
        synchronized (list) {
            try {
                hv4_b = list.isEmpty() ? new hv4$b(null) : (hv4$b) list.remove(list.size() - 1);
            } catch (Throwable th) {
                throw th;
            }
        }
        return hv4_b;
    }

    public static void q(hv4$b hv4_b) {
        List list = b;
        synchronized (list) {
            try {
                if (list.size() < 50) {
                    list.add(hv4_b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.mz1
    public boolean a(int i, int i2) {
        return this.a.sendEmptyMessageDelayed(i, i2);
    }

    @Override // defpackage.mz1
    public mz1$a b(int i) {
        return p().d(this.a.obtainMessage(i), this);
    }

    @Override // defpackage.mz1
    public boolean c(int i) {
        fw3.d(i != 0);
        return this.a.hasMessages(i);
    }

    @Override // defpackage.mz1
    public mz1$a d(int i, int i2, int i3, Object obj) {
        return p().d(this.a.obtainMessage(i, i2, i3, obj), this);
    }

    @Override // defpackage.mz1
    public mz1$a e(int i, Object obj) {
        return p().d(this.a.obtainMessage(i, obj), this);
    }

    @Override // defpackage.mz1
    public void f(Object obj) {
        this.a.removeCallbacksAndMessages(obj);
    }

    @Override // defpackage.mz1
    public Looper g() {
        return this.a.getLooper();
    }

    @Override // defpackage.mz1
    public mz1$a h(int i, int i2, int i3) {
        return p().d(this.a.obtainMessage(i, i2, i3), this);
    }

    @Override // defpackage.mz1
    public boolean i(mz1$a mz1_a) {
        return ((hv4$b) mz1_a).c(this.a);
    }

    @Override // defpackage.mz1
    public boolean j(Runnable runnable) {
        return this.a.post(runnable);
    }

    @Override // defpackage.mz1
    public boolean k(Runnable runnable, long j) {
        return this.a.postDelayed(runnable, j);
    }

    @Override // defpackage.mz1
    public boolean l(int i) {
        return this.a.sendEmptyMessage(i);
    }

    @Override // defpackage.mz1
    public boolean m(int i, long j) {
        return this.a.sendEmptyMessageAtTime(i, j);
    }

    @Override // defpackage.mz1
    public void n(int i) {
        fw3.d(i != 0);
        this.a.removeMessages(i);
    }
}
