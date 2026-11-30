package com.amap.api.col.s;

import cn.jpush.android.api.JThirdPlatFormInterface;
import java.io.File;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class dp {
    /* JADX WARN: Code duplicated, block: B:55:0x008e A[DONT_GENERATE, EXC_TOP_SPLITTER, PHI: r2
  0x008e: PHI (r2v1 com.amap.api.col.s.dd) = (r2v2 com.amap.api.col.s.dd), (r2v3 com.amap.api.col.s.dd) binds: [B:45:0x009e, B:39:0x008c] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    public static int a(Cdo cdo) {
        dd ddVar = null;
        if (cdo.f.c()) {
            cdo.f.a(true);
            dd ddVarA = dd.a(new File(cdo.a), cdo.b);
            try {
                ArrayList arrayList = new ArrayList();
                byte[] bArrA = a(ddVarA, cdo, arrayList);
                if (bArrA != null && bArrA.length != 0) {
                    cr crVar = new cr(bArrA, cdo.c);
                    dg.a();
                    JSONObject jSONObject = new JSONObject(new String(dg.a(crVar).a));
                    if (jSONObject.has(JThirdPlatFormInterface.KEY_CODE) && jSONObject.getInt(JThirdPlatFormInterface.KEY_CODE) == 1) {
                        eh ehVar = cdo.f;
                        if (ehVar != null) {
                            ehVar.a(bArrA.length);
                        }
                        if (cdo.f.b() < Integer.MAX_VALUE) {
                            a(ddVarA, arrayList);
                        } else {
                            try {
                                ddVarA.c();
                            } catch (Throwable th) {
                                cs.c(th, "ofm", "dlo");
                            }
                        }
                        return bArrA.length;
                    }
                    ddVar = ddVarA;
                }
                if (ddVarA != null) {
                    try {
                        ddVarA.close();
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                }
                return -1;
            } catch (Throwable th3) {
                th = th3;
                ddVar = ddVarA;
                try {
                    cs.c(th, "leg", "uts");
                    return -1;
                } finally {
                    if (ddVar != null) {
                        try {
                            ddVar.close();
                        } catch (Throwable th4) {
                            th4.printStackTrace();
                        }
                    }
                }
            }
        }
        if (ddVar != null) {
        }
        return -1;
    }

    public static void a(String str, byte[] bArr, Cdo cdo) throws Throwable {
        dd ddVarA;
        OutputStream outputStreamA = null;
        try {
            if (a(cdo.a, str)) {
                return;
            }
            File file = new File(cdo.a);
            if (!file.exists()) {
                file.mkdirs();
            }
            ddVarA = dd.a(file, cdo.b);
            try {
                ddVarA.a(cdo.d);
                byte[] bArrB = cdo.e.b(bArr);
                dd$a dd_aB = ddVarA.b(str);
                outputStreamA = dd_aB.a();
                outputStreamA.write(bArrB);
                dd_aB.b();
                ddVarA.b();
                try {
                    outputStreamA.close();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                try {
                    ddVarA.close();
                    return;
                } catch (Throwable th2) {
                    th2.printStackTrace();
                    return;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            ddVarA = null;
        }
        if (outputStreamA != null) {
            try {
                outputStreamA.close();
            } catch (Throwable th5) {
                th5.printStackTrace();
            }
        }
        if (ddVarA != null) {
            try {
                ddVarA.close();
                throw th;
            } catch (Throwable th6) {
                th6.printStackTrace();
                throw th;
            }
        }
        throw th;
    }

    private static byte[] a(dd ddVar, Cdo cdo, List<String> list) {
        try {
            File fileA = ddVar.a();
            if (fileA != null && fileA.exists()) {
                int length = 0;
                for (String str : fileA.list()) {
                    if (str.contains(".0")) {
                        String str2 = str.split("\\.")[0];
                        byte[] bArrA = du.a(ddVar, str2);
                        length += bArrA.length;
                        list.add(str2);
                        if (length > cdo.f.b()) {
                            break;
                        }
                        cdo.g.b(bArrA);
                    }
                }
                if (length <= 0) {
                    return null;
                }
                return cdo.g.a();
            }
        } catch (Throwable th) {
            cs.c(th, "leg", "gCo");
        }
        return new byte[0];
    }

    private static void a(dd ddVar, List<String> list) {
        if (ddVar != null) {
            try {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    ddVar.c(it.next());
                }
                ddVar.close();
            } catch (Throwable th) {
                cs.c(th, "ofm", "dlo");
            }
        }
    }

    private static boolean a(String str, String str2) {
        try {
            return new File(str, str2 + ".0").exists();
        } catch (Throwable th) {
            cs.c(th, "leg", "fet");
            return false;
        }
    }
}
