package com.tencent.bugly.proguard;

import android.os.Handler;
import android.os.SystemClock;
import com.iflytek.sparkchain.utils.Encrypter;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class bf implements Runnable {
    final Handler a;
    long d;
    private final String e;
    private final List<ba> f = new LinkedList();
    long b = 5000;
    private final long g = 5000;
    boolean c = true;

    public bf(Handler handler, String str) {
        this.a = handler;
        this.e = str;
    }

    private Thread e() {
        return this.a.getLooper().getThread();
    }

    public final boolean a() {
        return !this.c && SystemClock.uptimeMillis() >= this.d + this.b;
    }

    public final long b() {
        return SystemClock.uptimeMillis() - this.d;
    }

    public final List<ba> c() {
        ArrayList arrayList;
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this.f) {
            try {
                arrayList = new ArrayList(this.f.size());
                for (int i = 0; i < this.f.size(); i++) {
                    ba baVar = this.f.get(i);
                    if (!baVar.e && jCurrentTimeMillis - baVar.b < 200000) {
                        arrayList.add(baVar);
                        baVar.e = true;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    public final void d() {
        StringBuilder sb = new StringBuilder(Encrypter.BUFFER_SIZE);
        long jNanoTime = System.nanoTime();
        try {
            StackTraceElement[] stackTrace = e().getStackTrace();
            if (stackTrace.length == 0) {
                sb.append("Thread does not have stack trace.\n");
            } else {
                for (StackTraceElement stackTraceElement : stackTrace) {
                    sb.append(stackTraceElement);
                    sb.append("\n");
                }
            }
        } catch (SecurityException e) {
            sb.append("getStackTrace() encountered:\n");
            sb.append(e.getMessage());
            sb.append("\n");
            al.a(e);
        }
        long jNanoTime2 = System.nanoTime();
        ba baVar = new ba(sb.toString(), System.currentTimeMillis());
        baVar.d = jNanoTime2 - jNanoTime;
        String name = e().getName();
        if (name == null) {
            name = "";
        }
        baVar.a = name;
        synchronized (this.f) {
            while (true) {
                try {
                    int size = this.f.size();
                    List<ba> list = this.f;
                    if (size >= 32) {
                        list.remove(0);
                    } else {
                        list.add(baVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c = true;
        this.b = this.g;
    }
}
