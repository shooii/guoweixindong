package cn.jpush.android.ad;

import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class o {
    private static final AtomicInteger a = new AtomicInteger((int) SystemClock.elapsedRealtime());

    public static int a() {
        return a.getAndIncrement();
    }
}
