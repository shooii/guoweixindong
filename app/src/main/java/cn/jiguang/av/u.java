package cn.jiguang.av;

import java.security.SecureRandom;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class u {
    private static final SecureRandom a = new SecureRandom();

    public static int a(int i) {
        if (i > 0) {
            return a.nextInt(i);
        }
        xm5.a("bound must be positive");
        return 0;
    }

    public static byte[] b(int i) {
        byte[] bArr = new byte[i];
        a.nextBytes(bArr);
        return bArr;
    }
}
