package defpackage;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class h91$b implements h91$c {
    @Override // defpackage.h91$c
    public void a(String str, StringBuilder sb) {
        if (str.startsWith("%")) {
            if (str.length() == 3) {
                sb.append(str);
                return;
            } else {
                sb.append("%25");
                sb.append((CharSequence) str, 1, str.length());
                return;
            }
        }
        for (byte b : str.getBytes(Charset.forName("UTF-8"))) {
            sb.append('%');
            sb.append(h91.a()[(b >> 4) & 15]);
            sb.append(h91.a()[b & 15]);
        }
    }
}
