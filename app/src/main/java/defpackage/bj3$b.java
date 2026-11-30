package defpackage;

import com.bluetrum.utils.BluetoothUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class bj3$b {
    public final boolean a;

    public bj3$b(bj3$e bj3_e, bj3$d bj3_d) throws bj3$c {
        int i = bj3_d.a;
        fw3.d(i == 6 || i == 3);
        byte[] bArr = new byte[Math.min(4, bj3_d.b.remaining())];
        bj3_d.b.asReadOnlyBuffer().get(bArr);
        np3 np3Var = new np3(bArr);
        bj3.b(bj3_e.a);
        if (np3Var.g()) {
            this.a = false;
            return;
        }
        int iH = np3Var.h(2);
        boolean zG = np3Var.g();
        bj3.b(bj3_e.b);
        if (!zG) {
            this.a = true;
            return;
        }
        boolean zG2 = (iH == 3 || iH == 0) ? true : np3Var.g();
        np3Var.q();
        bj3.b(!bj3_e.d);
        if (np3Var.g()) {
            bj3.b(!bj3_e.e);
            np3Var.q();
        }
        bj3.b(bj3_e.c);
        if (iH != 3) {
            np3Var.q();
        }
        np3Var.r(bj3_e.f);
        if (iH != 2 && iH != 0 && !zG2) {
            np3Var.r(3);
        }
        this.a = ((iH == 3 || iH == 0) ? BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA : np3Var.h(8)) != 0;
    }

    public static bj3$b b(bj3$e bj3_e, bj3$d bj3_d) {
        try {
            return new bj3$b(bj3_e, bj3_d);
        } catch (bj3$c unused) {
            return null;
        }
    }

    public boolean a() {
        return this.a;
    }
}
