package defpackage;

import com.umeng.analytics.pro.cl;
import java.io.File;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class il5 {
    /* JADX WARN: Code duplicated, block: B:54:0x008c A[DONT_GENERATE, EXC_TOP_SPLITTER, PHI: r2
  0x008c: PHI (r2v1 vk5) = (r2v2 vk5), (r2v3 vk5) binds: [B:44:0x009c, B:38:0x008a] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    public static int a(hl5 hl5Var) {
        vk5 vk5Var = null;
        if (hl5Var.f.e()) {
            hl5Var.f.b(true);
            vk5 vk5VarB = vk5.b(new File(hl5Var.a), hl5Var.b);
            try {
                ArrayList arrayList = new ArrayList();
                byte[] bArrE = e(vk5VarB, hl5Var, arrayList);
                if (bArrE != null && bArrE.length != 0) {
                    zj5 zj5Var = new zj5(bArrE, hl5Var.c);
                    al5.b();
                    JSONObject jSONObject = new JSONObject(new String(al5.c(zj5Var).a));
                    if (jSONObject.has(cl.g) && jSONObject.getInt(cl.g) == 1) {
                        gm5 gm5Var = hl5Var.f;
                        if (gm5Var != null) {
                            gm5Var.a(bArrE.length);
                        }
                        if (hl5Var.f.d() < Integer.MAX_VALUE) {
                            b(vk5VarB, arrayList);
                        } else {
                            try {
                                vk5VarB.c0();
                            } catch (Throwable th) {
                                ak5.l(th, "ofm", "dlo");
                            }
                        }
                        return bArrE.length;
                    }
                    vk5Var = vk5VarB;
                }
                try {
                    vk5VarB.close();
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
                return -1;
            } catch (Throwable th3) {
                th = th3;
                vk5Var = vk5VarB;
                try {
                    ak5.l(th, "leg", "uts");
                    return -1;
                } finally {
                    if (vk5Var != null) {
                        try {
                            vk5Var.close();
                        } catch (Throwable th4) {
                            th4.printStackTrace();
                        }
                    }
                }
            }
        }
        if (vk5Var != null) {
        }
        return -1;
    }

    public static void b(vk5 vk5Var, List list) {
        if (vk5Var != null) {
            try {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    vk5Var.a0((String) it.next());
                }
                vk5Var.close();
            } catch (Throwable th) {
                ak5.l(th, "ofm", "dlo");
            }
        }
    }

    public static void c(String str, byte[] bArr, hl5 hl5Var) throws Throwable {
        vk5 vk5VarB;
        OutputStream outputStreamB = null;
        try {
            if (d(hl5Var.a, str)) {
                return;
            }
            File file = new File(hl5Var.a);
            if (!file.exists()) {
                file.mkdirs();
            }
            vk5VarB = vk5.b(file, hl5Var.b);
            try {
                vk5VarB.j(hl5Var.d);
                byte[] bArrB = hl5Var.e.b(bArr);
                vk5$d vk5_dU = vk5VarB.U(str);
                outputStreamB = vk5_dU.b();
                outputStreamB.write(bArrB);
                vk5_dU.c();
                vk5VarB.Y();
                try {
                    outputStreamB.close();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                try {
                    vk5VarB.close();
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
            vk5VarB = null;
        }
        if (outputStreamB != null) {
            try {
                outputStreamB.close();
            } catch (Throwable th5) {
                th5.printStackTrace();
            }
        }
        if (vk5VarB == null) {
            throw th;
        }
        try {
            vk5VarB.close();
            throw th;
        } catch (Throwable th6) {
            th6.printStackTrace();
            throw th;
        }
    }

    public static boolean d(String str, String str2) {
        try {
            return new File(str, str2 + ".0").exists();
        } catch (Throwable th) {
            ak5.l(th, "leg", "fet");
            return false;
        }
    }

    public static byte[] e(vk5 vk5Var, hl5 hl5Var, List list) {
        try {
            File fileV = vk5Var.V();
            if (fileV != null && fileV.exists()) {
                int length = 0;
                for (String str : fileV.list()) {
                    if (str.contains(".0")) {
                        String str2 = str.split("\\.")[0];
                        byte[] bArrF = pl5.f(vk5Var, str2);
                        length += bArrF.length;
                        list.add(str2);
                        if (length > hl5Var.f.d()) {
                            break;
                        }
                        hl5Var.g.c(bArrF);
                    }
                }
                if (length <= 0) {
                    return null;
                }
                return hl5Var.g.a();
            }
        } catch (Throwable th) {
            ak5.l(th, "leg", "gCo");
        }
        return new byte[0];
    }
}
