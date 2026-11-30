package cn.jpush.android.x;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class f {
    private static Queue<Integer> a = new ConcurrentLinkedQueue();

    public static int a() {
        if (a.size() > 0) {
            return a.poll().intValue();
        }
        return 0;
    }

    public static boolean b(int i) {
        return a.contains(Integer.valueOf(i));
    }

    public static int b() {
        return a.size();
    }

    public static boolean a(int i) {
        return a.offer(Integer.valueOf(i));
    }
}
