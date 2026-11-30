package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class to4 extends qo4 {
    public static /* synthetic */ String b(String str) {
        return e(str);
    }

    public static /* synthetic */ String c(String str, String str2) {
        return f(str, str2);
    }

    public static final Function1 d(String str) {
        return str.length() == 0 ? new ro4() : new so4(str);
    }

    public static final String e(String str) {
        str.getClass();
        return str;
    }

    public static final String f(String str, String str2) {
        str2.getClass();
        return str + str2;
    }

    public static final String g(String str, String str2, String str3) {
        int i;
        String strSubstring;
        String str4;
        str.getClass();
        str2.getClass();
        str3.getClass();
        if (cp4.R(str3)) {
            xm5.a("marginPrefix must be non-blank string.");
            return null;
        }
        List listY = cp4.Y(str);
        int length = str.length() + (str2.length() * listY.size());
        Function1 function1D = d(str2);
        int iM = hf0.m(listY);
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (Object obj : listY) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                hf0.t();
            }
            String str5 = (String) obj;
            if ((i2 == 0 || i2 == iM) && cp4.R(str5)) {
                str5 = null;
            } else {
                int length2 = str5.length();
                int i4 = 0;
                while (true) {
                    if (i4 >= length2) {
                        i = -1;
                        break;
                    }
                    if (!ba0.c(str5.charAt(i4))) {
                        i = i4;
                        break;
                    }
                    i4++;
                }
                if (i != -1 && ap4.A(str5, str3, i, false, 4, null)) {
                    int length3 = i + str3.length();
                    str5.getClass();
                    strSubstring = str5.substring(length3);
                } else {
                    strSubstring = null;
                }
                if (strSubstring != null && (str4 = (String) function1D.invoke(strSubstring)) != null) {
                    str5 = str4;
                }
            }
            if (str5 != null) {
                arrayList.add(str5);
            }
            i2 = i3;
        }
        return ((StringBuilder) pf0.Z(arrayList, new StringBuilder(length), "\n", null, null, 0, null, null, 124, null)).toString();
    }

    public static final String h(String str, String str2) {
        str.getClass();
        str2.getClass();
        return g(str, "", str2);
    }

    public static /* synthetic */ String i(String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str2 = "|";
        }
        return h(str, str2);
    }
}
