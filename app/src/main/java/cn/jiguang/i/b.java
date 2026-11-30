package cn.jiguang.i;

import android.text.TextUtils;
import cn.jiguang.av.v;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b {
    private static long a = 1;

    public static byte[] a(long j, String str) {
        cn.jiguang.j.a aVar = new cn.jiguang.j.a(20480);
        aVar.a(0);
        aVar.a(j);
        if (str != null && !TextUtils.isEmpty(str)) {
            aVar.a(v.j(str));
        }
        return aVar.a();
    }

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
