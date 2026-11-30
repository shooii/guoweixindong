package defpackage;

import com.alibaba.fastjson.parser.JSONToken;
import com.bluetrum.devicemanager.cmd.Command;
import com.google.common.collect.p;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class mx4 extends s52 {
    public final String b;
    public final String c;
    public final p d;

    public mx4(String str, String str2, List list) {
        super(str);
        fw3.d(!list.isEmpty());
        this.b = str2;
        p pVarCopyOf = p.copyOf(list);
        this.d = pVarCopyOf;
        this.c = (String) pVarCopyOf.get(0);
    }

    public static List d(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
                return arrayList;
            }
            if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                return arrayList;
            }
            if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.wx2$a
    public void b(hu2$b hu2_b) {
        String str = this.a;
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case 82815:
                if (str.equals("TAL")) {
                    b = 0;
                }
                break;
            case 82878:
                if (str.equals("TCM")) {
                    b = 1;
                }
                break;
            case 82897:
                if (str.equals("TDA")) {
                    b = 2;
                }
                break;
            case 83253:
                if (str.equals("TP1")) {
                    b = 3;
                }
                break;
            case 83254:
                if (str.equals("TP2")) {
                    b = 4;
                }
                break;
            case 83255:
                if (str.equals("TP3")) {
                    b = 5;
                }
                break;
            case 83341:
                if (str.equals("TRK")) {
                    b = 6;
                }
                break;
            case 83378:
                if (str.equals("TT2")) {
                    b = 7;
                }
                break;
            case 83536:
                if (str.equals("TXT")) {
                    b = 8;
                }
                break;
            case 83552:
                if (str.equals("TYE")) {
                    b = 9;
                }
                break;
            case 2567331:
                if (str.equals("TALB")) {
                    b = 10;
                }
                break;
            case 2569357:
                if (str.equals("TCOM")) {
                    b = Command.INFO_AUTO_ANSWER;
                }
                break;
            case 2569358:
                if (str.equals("TCON")) {
                    b = 12;
                }
                break;
            case 2569891:
                if (str.equals("TDAT")) {
                    b = Command.INFO_IS_TWS;
                }
                break;
            case 2570401:
                if (str.equals("TDRC")) {
                    b = 14;
                }
                break;
            case 2570410:
                if (str.equals("TDRL")) {
                    b = 15;
                }
                break;
            case 2571565:
                if (str.equals("TEXT")) {
                    b = Command.INFO_FW_CHECKSUM;
                }
                break;
            case 2575251:
                if (str.equals("TIT2")) {
                    b = 17;
                }
                break;
            case 2581512:
                if (str.equals("TPE1")) {
                    b = 18;
                }
                break;
            case 2581513:
                if (str.equals("TPE2")) {
                    b = Command.INFO_ANC_GAIN_NUM;
                }
                break;
            case 2581514:
                if (str.equals("TPE3")) {
                    b = Command.INFO_TRANSPARENCY_GAIN_NUM;
                }
                break;
            case 2583398:
                if (str.equals("TRCK")) {
                    b = Command.INFO_ALL_EQ_SETTINGS;
                }
                break;
            case 2590194:
                if (str.equals("TYER")) {
                    b = 22;
                }
                break;
        }
        try {
            switch (b) {
                case 0:
                case 10:
                    hu2_b.Q((CharSequence) this.d.get(0));
                    break;
                case 1:
                case 11:
                    hu2_b.V((CharSequence) this.d.get(0));
                    break;
                case 2:
                case 13:
                    String str2 = (String) this.d.get(0);
                    hu2_b.i0(Integer.valueOf(Integer.parseInt(str2.substring(2, 4)))).h0(Integer.valueOf(Integer.parseInt(str2.substring(0, 2))));
                    break;
                case 3:
                case 18:
                    hu2_b.R((CharSequence) this.d.get(0));
                    break;
                case 4:
                case 19:
                    hu2_b.P((CharSequence) this.d.get(0));
                    break;
                case 5:
                case 20:
                    hu2_b.W((CharSequence) this.d.get(0));
                    break;
                case 6:
                case JSONToken.SET /* 21 */:
                    String[] strArrH1 = f85.h1((String) this.d.get(0), "/");
                    hu2_b.t0(Integer.valueOf(Integer.parseInt(strArrH1[0]))).s0(strArrH1.length > 1 ? Integer.valueOf(Integer.parseInt(strArrH1[1])) : null);
                    break;
                case 7:
                case 17:
                    hu2_b.q0((CharSequence) this.d.get(0));
                    break;
                case 8:
                case 16:
                    hu2_b.u0((CharSequence) this.d.get(0));
                    break;
                case 9:
                case JSONToken.TREE_SET /* 22 */:
                    hu2_b.j0(Integer.valueOf(Integer.parseInt((String) this.d.get(0))));
                    break;
                case 12:
                    Integer numP = qc2.p((String) this.d.get(0));
                    if (numP != null) {
                        String strA = v52.a(numP.intValue());
                        if (strA != null) {
                            hu2_b.d0(strA);
                        }
                    } else {
                        hu2_b.d0((CharSequence) this.d.get(0));
                    }
                    break;
                case 14:
                    List listD = d((String) this.d.get(0));
                    int size = listD.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                hu2_b.h0((Integer) listD.get(2));
                            }
                        }
                        hu2_b.i0((Integer) listD.get(1));
                    }
                    hu2_b.j0((Integer) listD.get(0));
                    break;
                case 15:
                    List listD2 = d((String) this.d.get(0));
                    int size2 = listD2.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                hu2_b.k0((Integer) listD2.get(2));
                            }
                        }
                        hu2_b.l0((Integer) listD2.get(1));
                    }
                    hu2_b.m0((Integer) listD2.get(0));
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && mx4.class == obj.getClass()) {
            mx4 mx4Var = (mx4) obj;
            if (Objects.equals(this.a, mx4Var.a) && Objects.equals(this.b, mx4Var.b) && this.d.equals(mx4Var.d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (527 + this.a.hashCode()) * 31;
        String str = this.b;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.d.hashCode();
    }

    @Override // defpackage.s52
    public String toString() {
        return this.a + ": description=" + this.b + ": values=" + this.d;
    }
}
