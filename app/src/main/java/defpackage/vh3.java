package defpackage;

import java.lang.reflect.Type;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class vh3 implements be3 {
    public static final vh3 b = new vh3();

    /* JADX WARN: Code duplicated, block: B:30:0x0096  */
    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        String strPattern;
        if (obj == null) {
            ig2Var.G1();
            return;
        }
        String name = obj.getClass().getName();
        if (name.equals("java.util.regex.Pattern")) {
            strPattern = ((Pattern) obj).pattern();
        } else {
            if (name.equals("net.sf.json.JSONNull")) {
                ig2Var.G1();
                return;
            }
            if (name.equals("java.net.Inet6Address")) {
                strPattern = ((InetAddress) obj).getHostName();
            } else {
                if (name.equals("com.fasterxml.jackson.databind.node.ArrayNode")) {
                    String string = obj.toString();
                    if (ig2Var.f0()) {
                        ig2Var.M1(string.getBytes(StandardCharsets.UTF_8));
                        return;
                    } else {
                        ig2Var.L1(string);
                        return;
                    }
                }
                if (name.equals("java.net.Inet4Address")) {
                    strPattern = ((InetAddress) obj).getHostName();
                } else {
                    if (!name.equals("java.text.SimpleDateFormat")) {
                        if (!name.equals("java.net.InetSocketAddress")) {
                            he2.a("not support class : ".concat(name));
                            return;
                        }
                        InetSocketAddress inetSocketAddress = (InetSocketAddress) obj;
                        ig2Var.E0();
                        ig2Var.B1("address");
                        ig2Var.S0();
                        ig2Var.J0(inetSocketAddress.getAddress());
                        ig2Var.B1("port");
                        ig2Var.S0();
                        ig2Var.m1(inetSocketAddress.getPort());
                        ig2Var.i();
                        return;
                    }
                    strPattern = ((SimpleDateFormat) obj).toPattern();
                }
            }
        }
        ig2Var.S1(strPattern);
    }
}
