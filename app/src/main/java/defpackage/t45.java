package defpackage;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.utils.BluetoothUtils;
import com.google.common.collect.p;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class t45 implements eq4 {
    public final op3 a = new op3();
    public final boolean b;
    public final int c;
    public final int d;
    public final String e;
    public final float f;
    public final int g;

    public t45(List list) {
        if (list.size() != 1 || (((byte[]) list.get(0)).length != 48 && ((byte[]) list.get(0)).length != 53)) {
            this.c = 0;
            this.d = -1;
            this.e = "sans-serif";
            this.b = false;
            this.f = 0.85f;
            this.g = -1;
            return;
        }
        byte[] bArr = (byte[]) list.get(0);
        this.c = bArr[24];
        this.d = ((bArr[26] & Command.INFO_MAX_PACKET_SIZE) << 24) | ((bArr[27] & Command.INFO_MAX_PACKET_SIZE) << 16) | ((bArr[28] & Command.INFO_MAX_PACKET_SIZE) << 8) | (bArr[29] & Command.INFO_MAX_PACKET_SIZE);
        this.e = "Serif".equals(f85.H(bArr, 43, bArr.length - 43)) ? "serif" : "sans-serif";
        int i = bArr[25] * Command.INFO_TRANSPARENCY_GAIN_NUM;
        this.g = i;
        boolean z = (bArr[0] & 32) != 0;
        this.b = z;
        if (z) {
            this.f = f85.m(((bArr[11] & Command.INFO_MAX_PACKET_SIZE) | ((bArr[10] & Command.INFO_MAX_PACKET_SIZE) << 8)) / i, BitmapDescriptorFactory.HUE_RED, 0.95f);
        } else {
            this.f = 0.85f;
        }
    }

    public static void d(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i >>> 8) | ((i & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA) << 24)), i3, i4, i5 | 33);
        }
    }

    public static void e(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            int i6 = i5 | 33;
            boolean z = (i & 1) != 0;
            boolean z2 = (i & 2) != 0;
            if (z) {
                if (z2) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i3, i4, i6);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i3, i4, i6);
                }
            } else if (z2) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i3, i4, i6);
            }
            boolean z3 = (i & 4) != 0;
            if (z3) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i3, i4, i6);
            }
            if (z3 || z || z2) {
                return;
            }
            spannableStringBuilder.setSpan(new StyleSpan(0), i3, i4, i6);
        }
    }

    public static void f(SpannableStringBuilder spannableStringBuilder, String str, int i, int i2) {
        if (str != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), i, i2, 16711713);
        }
    }

    public static String g(op3 op3Var) {
        fw3.d(op3Var.a() >= 2);
        int iY = op3Var.Y();
        if (iY == 0) {
            return "";
        }
        int iG = op3Var.g();
        Charset charsetA0 = op3Var.a0();
        int iG2 = iY - (op3Var.g() - iG);
        if (charsetA0 == null) {
            charsetA0 = StandardCharsets.UTF_8;
        }
        return op3Var.O(iG2, charsetA0);
    }

    @Override // defpackage.eq4
    public void a(byte[] bArr, int i, int i2, eq4$b eq4_b, wj0 wj0Var) {
        this.a.d0(bArr, i2 + i);
        this.a.f0(i);
        String strG = g(this.a);
        if (strG.isEmpty()) {
            wj0Var.accept(new dm0(p.of(), -9223372036854775807L, -9223372036854775807L));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strG);
        e(spannableStringBuilder, this.c, 0, 0, spannableStringBuilder.length(), 16711680);
        d(spannableStringBuilder, this.d, -1, 0, spannableStringBuilder.length(), 16711680);
        f(spannableStringBuilder, this.e, 0, spannableStringBuilder.length());
        float fM = this.f;
        while (this.a.a() >= 8) {
            int iG = this.a.g();
            int iZ = this.a.z();
            int iZ2 = this.a.z();
            if (iZ2 == 1937013100) {
                fw3.d(this.a.a() >= 2);
                int iY = this.a.Y();
                for (int i3 = 0; i3 < iY; i3++) {
                    c(this.a, spannableStringBuilder);
                }
            } else if (iZ2 == 1952608120 && this.b) {
                fw3.d(this.a.a() >= 2);
                fM = f85.m(this.a.Y() / this.g, BitmapDescriptorFactory.HUE_RED, 0.95f);
            }
            this.a.f0(iG + iZ);
        }
        wj0Var.accept(new dm0(p.of(new vl0$b().o(spannableStringBuilder).h(fM, 0).i(0).a()), -9223372036854775807L, -9223372036854775807L));
    }

    public final void c(op3 op3Var, SpannableStringBuilder spannableStringBuilder) {
        fw3.d(op3Var.a() >= 12);
        int iY = op3Var.Y();
        int iY2 = op3Var.Y();
        op3Var.g0(2);
        int iQ = op3Var.Q();
        op3Var.g0(1);
        int iZ = op3Var.z();
        if (iY2 > spannableStringBuilder.length()) {
            nn2.h("Tx3gParser", "Truncating styl end (" + iY2 + ") to cueText.length() (" + spannableStringBuilder.length() + ").");
            iY2 = spannableStringBuilder.length();
        }
        int i = iY2;
        if (iY < i) {
            e(spannableStringBuilder, iQ, this.c, iY, i, 0);
            d(spannableStringBuilder, iZ, this.d, iY, i, 0);
            return;
        }
        nn2.h("Tx3gParser", "Ignoring styl with start (" + iY + ") >= end (" + i + ").");
    }
}
