package defpackage;

import android.media.DeniedByServerException;
import android.media.MediaDrm$MediaDrmStateException;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.os.Build$VERSION;
import android.os.SystemClock;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class i41 {
    public static bu2$b a(pn0 pn0Var, String str, byte[] bArr, Map map) throws Throwable {
        un0 un0Var;
        sn0 sn0Var;
        rm4 rm4Var = new rm4(pn0Var);
        un0 un0VarA = new un0$b().j(str).e(map).d(2).c(bArr).b(1).a();
        int i = 0;
        un0 un0VarA2 = un0VarA;
        while (true) {
            try {
                sn0 sn0Var2 = new sn0(rm4Var, un0VarA2);
                try {
                    byte[] bArrB = yu.b(sn0Var2);
                    try {
                        un0Var = un0VarA;
                        sn0Var = sn0Var2;
                        try {
                            try {
                                bu2$b bu2_bC = new bu2$b$a(bArrB).d(new om2(-1L, un0Var, rm4Var.q(), rm4Var.r(), SystemClock.elapsedRealtime(), 0L, bArrB.length)).c();
                                f85.l(sn0Var);
                                return bu2_bC;
                            } catch (h42 e) {
                                e = e;
                                String strC = c(e, i);
                                if (strC == null) {
                                    throw e;
                                }
                                i++;
                                un0VarA2 = un0VarA2.a().j(strC).a();
                                try {
                                    f85.l(sn0Var);
                                    un0VarA = un0Var;
                                } catch (Exception e2) {
                                    e = e2;
                                    throw new cu2(un0Var, rm4Var.q(), rm4Var.f(), rm4Var.p(), e);
                                }
                            }
                        } catch (Throwable th) {
                            th = th;
                            f85.l(sn0Var);
                            throw th;
                        }
                    } catch (h42 e3) {
                        e = e3;
                        un0Var = un0VarA;
                        sn0Var = sn0Var2;
                    } catch (Throwable th2) {
                        th = th2;
                        sn0Var = sn0Var2;
                        f85.l(sn0Var);
                        throw th;
                    }
                } catch (h42 e4) {
                    e = e4;
                    sn0Var = sn0Var2;
                    un0Var = un0VarA;
                } catch (Throwable th3) {
                    th = th3;
                    sn0Var = sn0Var2;
                }
                un0VarA = un0Var;
            } catch (Exception e5) {
                e = e5;
                un0Var = un0VarA;
            }
        }
    }

    public static int b(Throwable th, int i) {
        if (th instanceof MediaDrm$MediaDrmStateException) {
            return f85.X(f85.Y(((MediaDrm$MediaDrmStateException) th).getDiagnosticInfo()));
        }
        if (th instanceof MediaDrmResetException) {
            return wt3.ERROR_CODE_DRM_SYSTEM_ERROR;
        }
        if ((th instanceof NotProvisionedException) || d(th)) {
            return wt3.ERROR_CODE_DRM_PROVISIONING_FAILED;
        }
        if (th instanceof DeniedByServerException) {
            return wt3.ERROR_CODE_DRM_DEVICE_REVOKED;
        }
        if (th instanceof o65) {
            return wt3.ERROR_CODE_DRM_SCHEME_UNSUPPORTED;
        }
        if (th instanceof dt0$e) {
            return wt3.ERROR_CODE_DRM_CONTENT_ERROR;
        }
        if (th instanceof ji2) {
            return wt3.ERROR_CODE_DRM_LICENSE_EXPIRED;
        }
        if (i == 1) {
            return wt3.ERROR_CODE_DRM_SYSTEM_ERROR;
        }
        if (i == 2) {
            return wt3.ERROR_CODE_DRM_LICENSE_ACQUISITION_FAILED;
        }
        if (i == 3) {
            return wt3.ERROR_CODE_DRM_PROVISIONING_FAILED;
        }
        ce4.a();
        return 0;
    }

    public static String c(h42 h42Var, int i) {
        Map<String, List<String>> map;
        List<String> list;
        int i2 = h42Var.responseCode;
        if ((i2 != 307 && i2 != 308) || i >= 5 || (map = h42Var.headerFields) == null || (list = map.get("Location")) == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static boolean d(Throwable th) {
        return Build$VERSION.SDK_INT == 34 && (th instanceof NoSuchMethodError) && th.getMessage() != null && th.getMessage().contains("Landroid/media/NotProvisionedException;.<init>(");
    }

    public static boolean e(Throwable th) {
        return Build$VERSION.SDK_INT == 34 && (th instanceof NoSuchMethodError) && th.getMessage() != null && th.getMessage().contains("Landroid/media/ResourceBusyException;.<init>(");
    }
}
