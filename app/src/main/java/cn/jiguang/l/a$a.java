package cn.jiguang.l;

import com.bluetrum.utils.BluetoothUtils;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$a {
    public static int a(int i, int i2, int i3) {
        return ((i & 15) << 6) | ((i2 & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA) << 2) | (i3 & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
    }
}
