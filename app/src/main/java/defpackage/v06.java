package defpackage;

import android.util.SparseArray;
import com.iflytek.sparkchain.utils.Encrypter;
import com.umeng.analytics.pro.bc;
import io.netty.channel.internal.ChannelUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.Map$Entry;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class v06 {
    public static final SparseArray a;
    public static final SparseArray b;
    public static final AtomicReference c;
    public static final Map d;

    static {
        SparseArray sparseArray = new SparseArray();
        a = sparseArray;
        SparseArray sparseArray2 = new SparseArray();
        b = sparseArray2;
        c = new AtomicReference();
        sparseArray.put(-1, h77.FORMAT_UNKNOWN);
        sparseArray.put(1, h77.FORMAT_CODE_128);
        sparseArray.put(2, h77.FORMAT_CODE_39);
        sparseArray.put(4, h77.FORMAT_CODE_93);
        sparseArray.put(8, h77.FORMAT_CODABAR);
        sparseArray.put(16, h77.FORMAT_DATA_MATRIX);
        sparseArray.put(32, h77.FORMAT_EAN_13);
        sparseArray.put(64, h77.FORMAT_EAN_8);
        sparseArray.put(bc.d, h77.FORMAT_ITF);
        sparseArray.put(bc.e, h77.FORMAT_QR_CODE);
        sparseArray.put(512, h77.FORMAT_UPC_A);
        sparseArray.put(Encrypter.BUFFER_SIZE, h77.FORMAT_UPC_E);
        sparseArray.put(2048, h77.FORMAT_PDF417);
        sparseArray.put(ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD, h77.FORMAT_AZTEC);
        sparseArray2.put(0, i77.TYPE_UNKNOWN);
        sparseArray2.put(1, i77.TYPE_CONTACT_INFO);
        sparseArray2.put(2, i77.TYPE_EMAIL);
        sparseArray2.put(3, i77.TYPE_ISBN);
        sparseArray2.put(4, i77.TYPE_PHONE);
        sparseArray2.put(5, i77.TYPE_PRODUCT);
        sparseArray2.put(6, i77.TYPE_SMS);
        sparseArray2.put(7, i77.TYPE_TEXT);
        sparseArray2.put(8, i77.TYPE_URL);
        sparseArray2.put(9, i77.TYPE_WIFI);
        sparseArray2.put(10, i77.TYPE_GEO);
        sparseArray2.put(11, i77.TYPE_CALENDAR_EVENT);
        sparseArray2.put(12, i77.TYPE_DRIVER_LICENSE);
        HashMap map = new HashMap();
        d = map;
        map.put(1, qd7.CODE_128);
        map.put(2, qd7.CODE_39);
        map.put(4, qd7.CODE_93);
        map.put(8, qd7.CODABAR);
        map.put(16, qd7.DATA_MATRIX);
        map.put(32, qd7.EAN_13);
        map.put(64, qd7.EAN_8);
        map.put(Integer.valueOf(bc.d), qd7.ITF);
        map.put(Integer.valueOf(bc.e), qd7.QR_CODE);
        map.put(512, qd7.UPC_A);
        map.put(Integer.valueOf(Encrypter.BUFFER_SIZE), qd7.UPC_E);
        map.put(2048, qd7.PDF417);
        map.put(Integer.valueOf(ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD), qd7.AZTEC);
    }

    public static h77 a(int i) {
        h77 h77Var = (h77) a.get(i);
        return h77Var == null ? h77.FORMAT_UNKNOWN : h77Var;
    }

    public static i77 b(int i) {
        i77 i77Var = (i77) b.get(i);
        return i77Var == null ? i77.TYPE_UNKNOWN : i77Var;
    }

    public static td7 c(en enVar) {
        int iA = enVar.a();
        n66 n66Var = new n66();
        if (iA == 0) {
            n66Var.f(d.values());
        } else {
            for (Map$Entry map$Entry : d.entrySet()) {
                if ((((Integer) map$Entry.getKey()).intValue() & iA) != 0) {
                    n66Var.e((qd7) map$Entry.getValue());
                }
            }
        }
        rd7 rd7Var = new rd7();
        rd7Var.b(n66Var.g());
        return rd7Var.c();
    }

    public static String d() {
        return true != f() ? "play-services-mlkit-barcode-scanning" : "barcode-scanning";
    }

    public static void e(se7 se7Var, v67 v67Var) {
        se7Var.f(new pv5(v67Var), w67.ON_DEVICE_BARCODE_LOAD);
    }

    public static boolean f() {
        AtomicReference atomicReference = c;
        if (atomicReference.get() != null) {
            return ((Boolean) atomicReference.get()).booleanValue();
        }
        boolean zB = o27.b(yz2.c().b());
        atomicReference.set(Boolean.valueOf(zB));
        return zB;
    }
}
