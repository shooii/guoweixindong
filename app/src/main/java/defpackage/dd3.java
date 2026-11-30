package defpackage;

import java.lang.reflect.Type;
import java.net.InetAddress;
import java.net.InetSocketAddress;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class dd3 implements w63 {
    public static final long c = wq1.a("address");
    public static final long d = wq1.a("port");
    public final Class b;

    public dd3(Class cls) {
        this.b = cls;
    }

    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        InetAddress inetAddress = null;
        if (xf2Var.Z0()) {
            return null;
        }
        Class cls = this.b;
        if (cls != InetSocketAddress.class) {
            he2.a(xf2Var.s0("not support : ".concat(cls.getName())));
            return null;
        }
        xf2Var.c1();
        int iIntValue = 0;
        while (!xf2Var.b1()) {
            long jK1 = xf2Var.K1();
            if (jK1 == c) {
                inetAddress = (InetAddress) xf2Var.q1(InetAddress.class);
            } else if (jK1 == d) {
                iIntValue = xf2Var.S1().intValue();
            } else {
                xf2Var.P2();
            }
        }
        xf2Var.Q0();
        return new InetSocketAddress(inetAddress, iIntValue);
    }
}
