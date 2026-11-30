package cn.jiguang.ai;

import cn.jiguang.av.v;
import cn.jiguang.w.f;
import com.bluetrum.utils.BluetoothUtils;
import java.math.BigInteger;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b {
    private static final BigInteger d = BigInteger.ONE.shiftLeft(64);
    private byte[] a;
    private int b;
    private int c;

    public b(int i) {
        this.a = new byte[i];
        this.b = 0;
        this.c = -1;
    }

    private void c(int i) {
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
        c(4);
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

    public void b(long j) {
        c(8);
        byte[] bArr = this.a;
        int i = this.b;
        int i2 = i + 1;
        this.b = i2;
        bArr[i] = (byte) ((j >>> 56) & 255);
        int i3 = i + 2;
        this.b = i3;
        bArr[i2] = (byte) ((j >>> 48) & 255);
        int i4 = i + 3;
        this.b = i4;
        bArr[i3] = (byte) ((j >>> 40) & 255);
        int i5 = i + 4;
        this.b = i5;
        bArr[i4] = (byte) ((j >>> 32) & 255);
        int i6 = i + 5;
        this.b = i6;
        bArr[i5] = (byte) ((j >>> 24) & 255);
        int i7 = i + 6;
        this.b = i7;
        bArr[i6] = (byte) ((j >>> 16) & 255);
        int i8 = i + 7;
        this.b = i8;
        bArr[i7] = (byte) ((j >>> 8) & 255);
        this.b = i + 8;
        bArr[i8] = (byte) (j & 255);
    }

    public b() {
        this(32);
    }

    public void a(int i) {
        a(i, 8);
        c(1);
        byte[] bArr = this.a;
        int i2 = this.b;
        this.b = i2 + 1;
        bArr[i2] = (byte) (i & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
    }

    public void a(int i, int i2) {
        a(i, 8);
        if (i2 <= this.b - 1) {
            this.a[i2] = (byte) (i & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
        } else {
            xm5.a("cannot write past end of data");
        }
    }

    public int a() {
        return this.b;
    }

    private void a(long j, int i) {
        long j2 = 1 << i;
        if (j < 0 || j > j2) {
            f.i("Outputer", j + " out of range for " + i + " bit value max:" + j2);
        }
    }

    public void a(String str) {
        byte[] bArrJ = v.j(str);
        b(bArrJ.length);
        a(bArrJ, 0, bArrJ.length);
    }

    public void a(byte[] bArr) {
        a(bArr, 0, bArr.length);
    }

    public void a(byte[] bArr, int i, int i2) {
        c(i2);
        System.arraycopy(bArr, i, this.a, this.b, i2);
        this.b += i2;
    }

    public void b(int i, int i2) {
        a(i, 16);
        if (i2 > this.b - 2) {
            xm5.a("cannot write past end of data");
            return;
        }
        byte[] bArr = this.a;
        bArr[i2] = (byte) ((i >>> 8) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
        bArr[i2 + 1] = (byte) (i & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
    }

    public void b(int i) {
        a(i, 16);
        c(2);
        byte[] bArr = this.a;
        int i2 = this.b;
        int i3 = i2 + 1;
        this.b = i3;
        bArr[i2] = (byte) ((i >>> 8) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
        this.b = i2 + 2;
        bArr[i3] = (byte) (i & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
    }

    public void b(byte[] bArr) {
        b(bArr.length);
        a(bArr, 0, bArr.length);
    }

    public byte[] b() {
        int i = this.b;
        byte[] bArr = new byte[i];
        System.arraycopy(this.a, 0, bArr, 0, i);
        return bArr;
    }
}
