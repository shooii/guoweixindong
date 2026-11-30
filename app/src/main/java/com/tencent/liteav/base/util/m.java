package com.tencent.liteav.base.util;

import android.os.Looper;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class m implements r {
    final ThreadPoolExecutor a;
    final CustomHandler b;
    final List<m$a> c;

    public m(String str) {
        this.a = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), n.a(str));
        this.b = new CustomHandler(Looper.getMainLooper());
        this.c = new ArrayList();
    }

    public final void a(Runnable runnable, long j) {
        m$a m_a = new m$a(this, runnable, j);
        synchronized (this) {
            this.c.add(m_a);
        }
        m_a.a();
    }

    @Override // com.tencent.liteav.base.util.r
    public final void a(Runnable runnable) {
        this.a.execute(runnable);
    }

    private m(byte b) {
        this("SequenceTaskRunner_");
    }

    public m() {
        this((byte) 0);
    }
}
