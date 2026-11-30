package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ft2 implements wx2$a {
    public final String a;
    public final byte[] b;
    public final int c;
    public final int d;

    public ft2(String str, byte[] bArr, int i, int i2) {
        f(str, bArr, i2);
        this.a = str;
        this.b = bArr;
        this.c = i;
        this.d = i2;
    }

    public static String e(List list) {
        StringBuilder sb = new StringBuilder();
        sb.append("track types = ");
        ah2.g(',').c(sb, list);
        return sb.toString();
    }

    public static void f(String str, byte[] bArr, int i) {
        byte b;
        str.getClass();
        boolean z = false;
        switch (str) {
            case "com.android.capture.fps":
                if (i == 23 && bArr.length == 4) {
                    z = true;
                }
                fw3.d(z);
                break;
            case "auxiliary.tracks.interleaved":
                if (i == 75 && bArr.length == 1 && ((b = bArr[0]) == 0 || b == 1)) {
                    z = true;
                }
                fw3.d(z);
                break;
            case "auxiliary.tracks.length":
            case "auxiliary.tracks.offset":
                if (i == 78 && bArr.length == 8) {
                    z = true;
                }
                fw3.d(z);
                break;
            case "auxiliary.tracks.map":
                fw3.d(i == 0);
                break;
        }
    }

    public List d() {
        fw3.t(this.a.equals("auxiliary.tracks.map"), "Metadata is not an auxiliary tracks map");
        byte b = this.b[1];
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < b; i++) {
            arrayList.add(Integer.valueOf(this.b[i + 2]));
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ft2.class == obj.getClass()) {
            ft2 ft2Var = (ft2) obj;
            if (this.a.equals(ft2Var.a) && Arrays.equals(this.b, ft2Var.b) && this.c == ft2Var.c && this.d == ft2Var.d) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((527 + this.a.hashCode()) * 31) + Arrays.hashCode(this.b)) * 31) + this.c) * 31) + this.d;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006a  */
    public String toString() {
        String strE;
        int i = this.d;
        if (i != 0) {
            if (i == 1) {
                strE = f85.G(this.b);
            } else if (i == 23) {
                strE = String.valueOf(Float.intBitsToFloat(qc2.h(this.b)));
            } else if (i == 67) {
                strE = String.valueOf(qc2.h(this.b));
            } else if (i == 75) {
                strE = String.valueOf(Byte.toUnsignedInt(this.b[0]));
            } else if (i != 78) {
                strE = f85.n1(this.b);
            } else {
                strE = String.valueOf(new op3(this.b).X());
            }
        } else if (this.a.equals("auxiliary.tracks.map")) {
            strE = e(d());
        } else {
            strE = f85.n1(this.b);
        }
        return "mdta: key=" + this.a + ", value=" + strE;
    }
}
