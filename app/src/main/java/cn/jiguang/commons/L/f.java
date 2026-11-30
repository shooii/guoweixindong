package cn.jiguang.commons.L;

import android.telephony.CellIdentityCdma;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityNr;
import android.telephony.CellIdentityTdscdma;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoNr;
import android.telephony.CellInfoTdscdma;
import android.telephony.CellInfoWcdma;
import android.telephony.CellSignalStrength;
import android.telephony.CellSignalStrengthCdma;
import android.telephony.CellSignalStrengthGsm;
import android.telephony.CellSignalStrengthLte;
import android.telephony.CellSignalStrengthTdscdma;
import android.telephony.CellSignalStrengthWcdma;
import android.text.TextUtils;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class f {
    /* JADX WARN: Code duplicated, block: B:31:0x01e5 A[Catch: Exception -> 0x0061, TRY_LEAVE, TryCatch #0 {Exception -> 0x0061, blocks: (B:5:0x000a, B:8:0x0011, B:9:0x0059, B:28:0x01df, B:29:0x01e1, B:31:0x01e5, B:12:0x0064, B:14:0x0068, B:15:0x00b1, B:18:0x00b7, B:19:0x00ff, B:21:0x0103, B:22:0x0143, B:24:0x0147, B:25:0x0193, B:27:0x0197), top: B:51:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:33:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:36:0x01ef  */
    public static cn.jiguang.commons.p001c.h a(CellInfo cellInfo) {
        int i;
        String strA;
        String str;
        if (cellInfo != null) {
            cn.jiguang.commons.p001c.h hVar = new cn.jiguang.commons.p001c.h();
            try {
                String str2 = "";
                if (cellInfo instanceof CellInfoGsm) {
                    CellInfoGsm cellInfoGsm = (CellInfoGsm) cellInfo;
                    CellSignalStrengthGsm cellSignalStrength = cellInfoGsm.getCellSignalStrength();
                    CellIdentityGsm cellIdentity = cellInfoGsm.getCellIdentity();
                    hVar.j = a(cellSignalStrength.getDbm());
                    hVar.a = a(cellIdentity.getCid(), false);
                    hVar.c = c(cellIdentity.getLac());
                    a(hVar, cellIdentity.getMccString(), cellIdentity.getMncString());
                    hVar.h = "2G";
                    hVar.i = "gsm";
                    hVar.g = a(cellIdentity.getOperatorAlphaLong());
                    i = hVar.d;
                } else if (cellInfo instanceof CellInfoLte) {
                    CellInfoLte cellInfoLte = (CellInfoLte) cellInfo;
                    CellSignalStrengthLte cellSignalStrength2 = cellInfoLte.getCellSignalStrength();
                    CellIdentityLte cellIdentity2 = cellInfoLte.getCellIdentity();
                    hVar.j = a(cellSignalStrength2.getDbm());
                    hVar.a = a(cellIdentity2.getCi(), false);
                    hVar.c = c(cellIdentity2.getTac());
                    a(hVar, cellIdentity2.getMccString(), cellIdentity2.getMncString());
                    hVar.h = "4G";
                    hVar.i = "lte";
                    hVar.g = a(cellIdentity2.getOperatorAlphaLong());
                    i = hVar.d;
                } else {
                    if (!(cellInfo instanceof CellInfoWcdma)) {
                        if (cellInfo instanceof CellInfoCdma) {
                            CellInfoCdma cellInfoCdma = (CellInfoCdma) cellInfo;
                            CellSignalStrengthCdma cellSignalStrength3 = cellInfoCdma.getCellSignalStrength();
                            CellIdentityCdma cellIdentity3 = cellInfoCdma.getCellIdentity();
                            hVar.j = a(cellSignalStrength3.getDbm());
                            hVar.a = a(cellIdentity3.getBasestationId(), false);
                            hVar.c = c(cellIdentity3.getNetworkId());
                            hVar.d = 0;
                            hVar.e = 0;
                            hVar.h = "3G";
                            hVar.i = "cdma2000";
                            hVar.g = a(cellIdentity3.getOperatorAlphaLong());
                            strA = "";
                            hVar.f = strA;
                        } else if (cellInfo instanceof CellInfoNr) {
                            CellInfoNr cellInfoNr = (CellInfoNr) cellInfo;
                            CellSignalStrength cellSignalStrength4 = cellInfoNr.getCellSignalStrength();
                            CellIdentityNr cellIdentityNr = (CellIdentityNr) cellInfoNr.getCellIdentity();
                            hVar.j = a(cellSignalStrength4.getDbm());
                            hVar.a = a(cellIdentityNr.getNci(), true);
                            hVar.c = c(cellIdentityNr.getTac());
                            a(hVar, cellIdentityNr.getMccString(), cellIdentityNr.getMncString());
                            hVar.h = "5G";
                            hVar.i = "nr";
                            hVar.g = a(cellIdentityNr.getOperatorAlphaLong());
                            i = hVar.d;
                        } else if (cellInfo instanceof CellInfoTdscdma) {
                            CellInfoTdscdma cellInfoTdscdma = (CellInfoTdscdma) cellInfo;
                            CellSignalStrengthTdscdma cellSignalStrength5 = cellInfoTdscdma.getCellSignalStrength();
                            CellIdentityTdscdma cellIdentity4 = cellInfoTdscdma.getCellIdentity();
                            hVar.j = a(cellSignalStrength5.getDbm());
                            hVar.a = a(cellIdentity4.getCid(), false);
                            hVar.c = c(cellIdentity4.getLac());
                            a(hVar, cellIdentity4.getMccString(), cellIdentity4.getMncString());
                            hVar.h = "3G";
                            hVar.i = "tdscdma";
                            hVar.g = a(cellIdentity4.getOperatorAlphaLong());
                            i = hVar.d;
                        }
                        str = hVar.f;
                        if (str == null) {
                            hVar.f = "";
                        } else {
                            str2 = str;
                        }
                        if (TextUtils.isEmpty(str2)) {
                            hVar.f = a(hVar.d, hVar.e);
                        }
                        if (hVar.d != 0 && hVar.e == 0 && hVar.c == 0 && hVar.a == 0) {
                            cn.jiguang.commons.w.a.f("CellUtils", "Invalid MCC/MNC: " + hVar.toString());
                            return null;
                        }
                        cn.jiguang.commons.w.a.a("CellUtils", "processSelectedCell: " + hVar.toString());
                        return hVar;
                    }
                    CellInfoWcdma cellInfoWcdma = (CellInfoWcdma) cellInfo;
                    CellSignalStrengthWcdma cellSignalStrength6 = cellInfoWcdma.getCellSignalStrength();
                    CellIdentityWcdma cellIdentity5 = cellInfoWcdma.getCellIdentity();
                    hVar.j = a(cellSignalStrength6.getDbm());
                    hVar.a = a(cellIdentity5.getCid(), false);
                    hVar.c = c(cellIdentity5.getLac());
                    a(hVar, cellIdentity5.getMccString(), cellIdentity5.getMncString());
                    hVar.h = "3G";
                    hVar.i = "wcdma";
                    hVar.g = a(cellIdentity5.getOperatorAlphaLong());
                    i = hVar.d;
                }
                strA = a(i, hVar.e);
                hVar.f = strA;
                str = hVar.f;
                if (str == null) {
                    hVar.f = "";
                } else {
                    str2 = str;
                }
                if (TextUtils.isEmpty(str2)) {
                    hVar.f = a(hVar.d, hVar.e);
                }
                if (hVar.d != 0) {
                }
                cn.jiguang.commons.w.a.a("CellUtils", "processSelectedCell: " + hVar.toString());
                return hVar;
            } catch (Exception e) {
                cn.jiguang.commons.w.a.c("CellUtils", "Process cell info failed: " + e.getMessage());
            }
        }
        return null;
    }

    private static int c(int i) {
        if (i == -1 || i == Integer.MAX_VALUE || i == Integer.MIN_VALUE || i < 0 || i >= 65535) {
            return 0;
        }
        return i;
    }

    private static int d(int i) {
        if (i == Integer.MAX_VALUE || i == -1 || i < 1 || i > 999) {
            return 0;
        }
        return i;
    }

    private static int e(int i) {
        if (i == Integer.MAX_VALUE || i == -1 || i < 0 || i > 999) {
            return 0;
        }
        return i;
    }

    private static long a(long j, boolean z) {
        if (j == -1 || j == 2147483647L || j == Long.MAX_VALUE || j == -2147483648L || j == Long.MIN_VALUE || j < 0) {
            return 0L;
        }
        if (z) {
            if (j >= 68719476735L) {
                return 0L;
            }
        } else if (j >= 268435455) {
            return 0L;
        }
        return j;
    }

    private static int a(int i) {
        if (i == Integer.MAX_VALUE || i == Integer.MIN_VALUE || i < -140 || i > 0) {
            return 0;
        }
        return i;
    }

    private static String a(int i, int i2) {
        if (i <= 0 || i2 < 0) {
            return "";
        }
        if (i == 460) {
            return i2 == 11 ? "46011" : String.format("%03d%02d", Integer.valueOf(i), Integer.valueOf(i2));
        }
        return String.format("%03d", Integer.valueOf(i)) + i2;
    }

    private static String a(CharSequence charSequence) {
        return (charSequence == null || TextUtils.isEmpty(charSequence.toString())) ? "" : charSequence.toString().trim();
    }

    private static void a(cn.jiguang.commons.p001c.h hVar, String str, String str2) {
        try {
            if (TextUtils.isEmpty(str)) {
                hVar.d = 0;
            } else {
                hVar.d = Integer.parseInt(str);
            }
            if (TextUtils.isEmpty(str2)) {
                hVar.e = 0;
            } else {
                hVar.e = Integer.parseInt(str2);
            }
        } catch (NumberFormatException unused) {
            hVar.d = 0;
            hVar.e = 0;
        }
    }
}
