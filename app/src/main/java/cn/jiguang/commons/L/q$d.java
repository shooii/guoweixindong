package cn.jiguang.commons.L;

import android.location.Location;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class q$d {
    final Location a;
    final long b;

    public q$d(Location location, long j) {
        this.a = location;
        this.b = j;
    }

    public boolean a(long j) {
        return Math.abs(j - this.b) < 2000;
    }
}
