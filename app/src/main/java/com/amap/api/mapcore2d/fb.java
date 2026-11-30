package com.amap.api.mapcore2d;

import cn.jpush.android.api.JThirdPlatFormInterface;
import java.io.File;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class fb {
    public static void a(fa faVar) {
        em emVar = null;
        try {
            if (faVar.f.c()) {
                faVar.f.a(true);
                em emVarA = em.a(new File(faVar.a), 1, 1, faVar.b);
                try {
                    ArrayList arrayList = new ArrayList();
                    byte[] bArrA = a(emVarA, faVar, arrayList);
                    if (bArrA != null && bArrA.length != 0) {
                        JSONObject jSONObject = new JSONObject(new String(er.a().b(new dn(bArrA, faVar.c))));
                        if (jSONObject.has(JThirdPlatFormInterface.KEY_CODE) && jSONObject.getInt(JThirdPlatFormInterface.KEY_CODE) == 1) {
                            fu fuVar = faVar.f;
                            if (fuVar != null) {
                                fuVar.a(bArrA.length);
                            }
                            if (faVar.f.b() < Integer.MAX_VALUE) {
                                a(emVarA, arrayList);
                            } else {
                                a(emVarA);
                            }
                        } else {
                            emVar = emVarA;
                        }
                    }
                    if (emVarA != null) {
                        try {
                            emVarA.close();
                            return;
                        } catch (Throwable th) {
                            th.printStackTrace();
                            return;
                        }
                    }
                    return;
                } catch (Throwable th2) {
                    th = th2;
                    emVar = emVarA;
                    try {
                        Cdo.c(th, "leg", "uts");
                        if (emVar == null) {
                            return;
                        }
                    } finally {
                        if (emVar != null) {
                            try {
                                emVar.close();
                            } catch (Throwable th3) {
                                th3.printStackTrace();
                            }
                        }
                    }
                }
            }
            if (emVar == null) {
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public static void a(String str, byte[] bArr, fa faVar) throws Throwable {
        em emVarA;
        OutputStream outputStreamA = null;
        try {
            if (a(faVar.a, str)) {
                return;
            }
            File file = new File(faVar.a);
            if (!file.exists()) {
                file.mkdirs();
            }
            emVarA = em.a(file, 1, 1, faVar.b);
            try {
                emVarA.a(faVar.d);
                byte[] bArrB = faVar.e.b(bArr);
                em$a em_aB = emVarA.b(str);
                outputStreamA = em_aB.a(0);
                outputStreamA.write(bArrB);
                em_aB.a();
                emVarA.d();
                try {
                    outputStreamA.close();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                try {
                    emVarA.close();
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
            emVarA = null;
        }
        if (outputStreamA != null) {
            try {
                outputStreamA.close();
            } catch (Throwable th5) {
                th5.printStackTrace();
            }
        }
        if (emVarA != null) {
            try {
                emVarA.close();
                throw th;
            } catch (Throwable th6) {
                th6.printStackTrace();
                throw th;
            }
        }
        throw th;
    }

    private static byte[] a(em emVar, fa faVar, List<String> list) {
        try {
            File fileC = emVar.c();
            if (fileC != null && fileC.exists()) {
                int length = 0;
                for (String str : fileC.list()) {
                    if (str.contains(".0")) {
                        String str2 = str.split("\\.")[0];
                        byte[] bArrA = fh.a(emVar, str2, false);
                        length += bArrA.length;
                        list.add(str2);
                        if (length > faVar.f.b()) {
                            break;
                        }
                        faVar.g.b(bArrA);
                    }
                }
                return faVar.g.a();
            }
        } catch (Throwable th) {
            Cdo.c(th, "leg", "gCo");
        }
        return new byte[0];
    }

    private static void a(em emVar) {
        if (emVar != null) {
            try {
                emVar.e();
            } catch (Throwable th) {
                Cdo.c(th, "ofm", "dlo");
            }
        }
    }

    private static void a(em emVar, List<String> list) {
        if (emVar != null) {
            try {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    emVar.c(it.next());
                }
                emVar.close();
            } catch (Throwable th) {
                Cdo.c(th, "ofm", "dlo");
            }
        }
    }

    private static boolean a(String str, String str2) {
        try {
            return new File(str, str2 + ".0").exists();
        } catch (Throwable th) {
            Cdo.c(th, "leg", "fet");
            return false;
        }
    }
}
