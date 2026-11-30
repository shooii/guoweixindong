package defpackage;

import com.bluetrum.utils.BluetoothUtils;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class xu extends FilterOutputStream {
    public final OutputStream a;
    public ByteOrder b;

    public xu(OutputStream outputStream, ByteOrder byteOrder) {
        super(outputStream);
        this.a = outputStream;
        this.b = byteOrder;
    }

    public void a(ByteOrder byteOrder) {
        this.b = byteOrder;
    }

    public void b(int i) throws IOException {
        this.a.write(i);
    }

    public void e(int i) throws IOException {
        ByteOrder byteOrder = this.b;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            this.a.write(i & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
            this.a.write((i >>> 8) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
            this.a.write((i >>> 16) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
            this.a.write((i >>> 24) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
            return;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            this.a.write((i >>> 24) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
            this.a.write((i >>> 16) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
            this.a.write((i >>> 8) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
            this.a.write(i & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
        }
    }

    public void i(short s) throws IOException {
        ByteOrder byteOrder = this.b;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            this.a.write(s & 255);
            this.a.write((s >>> 8) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
        } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
            this.a.write((s >>> 8) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
            this.a.write(s & 255);
        }
    }

    public void j(long j) throws IOException {
        e((int) j);
    }

    public void k(int i) throws IOException {
        i((short) i);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        this.a.write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.a.write(bArr, i, i2);
    }
}
