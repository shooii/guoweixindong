package com.tencent.liteav.base.util;

import android.text.TextUtils;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class q<T> {
    private T a;
    private Callable<T> b;

    public q(Callable<T> callable) {
        this.b = callable;
    }

    public final T a() {
        T t = this.a;
        if (t instanceof String) {
            if (!TextUtils.isEmpty((CharSequence) t)) {
                return this.a;
            }
        } else if (t != null) {
            return t;
        }
        synchronized (this) {
            try {
                T t2 = this.a;
                if (t2 instanceof String) {
                    if (!TextUtils.isEmpty((CharSequence) t2)) {
                        return this.a;
                    }
                } else if (t2 != null) {
                    return t2;
                }
                try {
                    this.a = this.b.call();
                } catch (Exception e) {
                    e.printStackTrace();
                    LiteavLog.e("Stash", "Get value failed. msg:" + e.getMessage());
                }
                return this.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a(T t) {
        synchronized (this) {
            this.a = t;
        }
    }
}
