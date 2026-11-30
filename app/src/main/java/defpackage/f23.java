package defpackage;

import com.bluetrum.utils.BluetoothUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class f23 {
    public final int a;

    public f23(int i) {
        this.a = i;
    }

    public static String a(int i) {
        return "" + ((char) ((i >> 24) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA)) + ((char) ((i >> 16) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA)) + ((char) ((i >> 8) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA)) + ((char) (i & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA));
    }

    public String toString() {
        return a(this.a);
    }

    public /* synthetic */ f23(int i, f23$a f23_a) {
        this(i);
    }
}
