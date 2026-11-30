package cn.jpush.android.helper;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class g {
    private static long a = 1;

    public static long a() {
        long j = a + 1;
        a = j;
        if (j < 2147483647L) {
            return j;
        }
        a = 1L;
        return 1L;
    }
}
