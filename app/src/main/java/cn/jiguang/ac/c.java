package cn.jiguang.ac;

import com.bluetrum.utils.BluetoothUtils;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c {
    private byte[] a;
    private int b;
    private int c;

    public c(int i) {
        this.a = new byte[i];
        this.b = 0;
        this.c = -1;
    }

    private void d(int i) {
        byte[] bArr = this.a;
        int length = bArr.length;
        int i2 = this.b;
        if (length - i2 >= i) {
            return;
        }
        int length2 = bArr.length * 2;
        if (length2 < i2 + i) {
            length2 = i2 + i;
        }
        byte[] bArr2 = new byte[length2];
        System.arraycopy(bArr, 0, bArr2, 0, i2);
        this.a = bArr2;
    }

    public void a(long j) {
        a(j, 32);
        d(4);
        byte[] bArr = this.a;
        int i = this.b;
        int i2 = i + 1;
        this.b = i2;
        bArr[i] = (byte) ((j >>> 24) & 255);
        int i3 = i + 2;
        this.b = i3;
        bArr[i2] = (byte) ((j >>> 16) & 255);
        int i4 = i + 3;
        this.b = i4;
        bArr[i3] = (byte) ((j >>> 8) & 255);
        this.b = i + 4;
        bArr[i4] = (byte) (j & 255);
    }

    public void b(int i) {
        a(i, 8);
        d(1);
        byte[] bArr = this.a;
        int i2 = this.b;
        this.b = i2 + 1;
        bArr[i2] = (byte) (i & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
    }

    public void c(int i) {
        a(i, 16);
        d(2);
        byte[] bArr = this.a;
        int i2 = this.b;
        int i3 = i2 + 1;
        this.b = i3;
        bArr[i2] = (byte) ((i >>> 8) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
        this.b = i2 + 2;
        bArr[i3] = (byte) (i & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
    }

    public c() {
        this(32);
    }

    public byte[] b() {
        int i = this.b;
        byte[] bArr = new byte[i];
        System.arraycopy(this.a, 0, bArr, 0, i);
        return bArr;
    }

    public void a(int i) {
        if (i <= this.b) {
            this.b = i;
        } else {
            xm5.a("cannot jump past end of data");
        }
    }

    public void a(int i, int i2) {
        a(i, 16);
        if (i2 > this.b - 2) {
            xm5.a("cannot write past end of data");
            return;
        }
        byte[] bArr = this.a;
        bArr[i2] = (byte) ((i >>> 8) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
        bArr[i2 + 1] = (byte) (i & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
    }

    public int a() {
        return this.b;
    }

    private void a(long j, int i) {
        long j2 = 1 << i;
        if (j < 0 || j > j2) {
            throw new IllegalArgumentException(j + " out of range for " + i + " bit value");
        }
    }

    public void a(byte[] bArr) {
        a(bArr, 0, bArr.length);
    }

    public void a(byte[] bArr, int i, int i2) {
        d(i2);
        System.arraycopy(bArr, i, this.a, this.b, i2);
        this.b += i2;
    }
}
