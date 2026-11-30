package okhttp3.internal.http2;

import defpackage.ae;
import defpackage.nc2;
import defpackage.ts0;
import io.netty.handler.codec.http2.Http2CodecUtil;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import okio.Buffer;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Hpack$Writer {
    public Header[] dynamicTable;
    public int dynamicTableByteCount;
    private boolean emitDynamicTableSizeUpdate;
    public int headerCount;
    public int headerTableSizeSetting;
    public int maxDynamicTableByteCount;
    private int nextHeaderIndex;
    private final Buffer out;
    private int smallestHeaderTableSizeSetting;
    private final boolean useCompression;

    public Hpack$Writer(int i, boolean z, Buffer buffer) {
        buffer.getClass();
        this.headerTableSizeSetting = i;
        this.useCompression = z;
        this.out = buffer;
        this.smallestHeaderTableSizeSetting = Http2CodecUtil.MAX_INITIAL_WINDOW_SIZE;
        this.maxDynamicTableByteCount = i;
        Header[] headerArr = new Header[8];
        this.dynamicTable = headerArr;
        this.nextHeaderIndex = headerArr.length - 1;
    }

    private final void adjustDynamicTableByteCount() {
        int i = this.maxDynamicTableByteCount;
        int i2 = this.dynamicTableByteCount;
        if (i < i2) {
            if (i == 0) {
                clearDynamicTable();
            } else {
                evictToRecoverBytes(i2 - i);
            }
        }
    }

    private final void clearDynamicTable() {
        ae.p(this.dynamicTable, null, 0, 0, 6, null);
        this.nextHeaderIndex = this.dynamicTable.length - 1;
        this.headerCount = 0;
        this.dynamicTableByteCount = 0;
    }

    private final int evictToRecoverBytes(int i) {
        int i2;
        int i3 = 0;
        if (i > 0) {
            int length = this.dynamicTable.length;
            while (true) {
                length--;
                i2 = this.nextHeaderIndex;
                if (length < i2 || i <= 0) {
                    break;
                }
                Header header = this.dynamicTable[length];
                header.getClass();
                i -= header.hpackSize;
                int i4 = this.dynamicTableByteCount;
                Header header2 = this.dynamicTable[length];
                header2.getClass();
                this.dynamicTableByteCount = i4 - header2.hpackSize;
                this.headerCount--;
                i3++;
            }
            Header[] headerArr = this.dynamicTable;
            System.arraycopy(headerArr, i2 + 1, headerArr, i2 + 1 + i3, this.headerCount);
            Header[] headerArr2 = this.dynamicTable;
            int i5 = this.nextHeaderIndex;
            Arrays.fill(headerArr2, i5 + 1, i5 + 1 + i3, (Object) null);
            this.nextHeaderIndex += i3;
        }
        return i3;
    }

    private final void insertIntoDynamicTable(Header header) {
        int i = header.hpackSize;
        int i2 = this.maxDynamicTableByteCount;
        if (i > i2) {
            clearDynamicTable();
            return;
        }
        evictToRecoverBytes((this.dynamicTableByteCount + i) - i2);
        int i3 = this.headerCount + 1;
        Header[] headerArr = this.dynamicTable;
        if (i3 > headerArr.length) {
            Header[] headerArr2 = new Header[headerArr.length * 2];
            System.arraycopy(headerArr, 0, headerArr2, headerArr.length, headerArr.length);
            this.nextHeaderIndex = this.dynamicTable.length - 1;
            this.dynamicTable = headerArr2;
            headerArr = headerArr2;
        }
        int i4 = this.nextHeaderIndex;
        this.nextHeaderIndex = i4 - 1;
        headerArr[i4] = header;
        this.headerCount++;
        this.dynamicTableByteCount += i;
    }

    public final void resizeHeaderTable(int i) {
        this.headerTableSizeSetting = i;
        int iMin = Math.min(i, 16384);
        int i2 = this.maxDynamicTableByteCount;
        if (i2 == iMin) {
            return;
        }
        if (iMin < i2) {
            this.smallestHeaderTableSizeSetting = Math.min(this.smallestHeaderTableSizeSetting, iMin);
        }
        this.emitDynamicTableSizeUpdate = true;
        this.maxDynamicTableByteCount = iMin;
        adjustDynamicTableByteCount();
    }

    public final void writeByteString(ByteString byteString) throws IOException {
        byteString.getClass();
        if (this.useCompression) {
            Huffman huffman = Huffman.INSTANCE;
            if (huffman.encodedLength(byteString) < byteString.size()) {
                Buffer buffer = new Buffer();
                huffman.encode(byteString, buffer);
                ByteString byteString2 = buffer.readByteString();
                writeInt(byteString2.size(), 127, 128);
                this.out.write(byteString2);
                return;
            }
        }
        writeInt(byteString.size(), 127, 0);
        this.out.write(byteString);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0075  */
    public final void writeHeaders(List<Header> list) throws IOException {
        int length;
        int length2;
        list.getClass();
        if (this.emitDynamicTableSizeUpdate) {
            int i = this.smallestHeaderTableSizeSetting;
            if (i < this.maxDynamicTableByteCount) {
                writeInt(i, 31, 32);
            }
            this.emitDynamicTableSizeUpdate = false;
            this.smallestHeaderTableSizeSetting = Http2CodecUtil.MAX_INITIAL_WINDOW_SIZE;
            writeInt(this.maxDynamicTableByteCount, 31, 32);
        }
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Header header = list.get(i2);
            ByteString asciiLowercase = header.name.toAsciiLowercase();
            ByteString byteString = header.value;
            Hpack hpack = Hpack.INSTANCE;
            Integer num = hpack.getNAME_TO_FIRST_INDEX().get(asciiLowercase);
            if (num != null) {
                int iIntValue = num.intValue();
                length2 = iIntValue + 1;
                if (2 > length2 || length2 >= 8) {
                    length = length2;
                    length2 = -1;
                } else if (nc2.a(hpack.getSTATIC_HEADER_TABLE()[iIntValue].value, byteString)) {
                    length = length2;
                } else if (nc2.a(hpack.getSTATIC_HEADER_TABLE()[length2].value, byteString)) {
                    length = length2;
                    length2 = iIntValue + 2;
                } else {
                    length = length2;
                    length2 = -1;
                }
            } else {
                length = -1;
                length2 = -1;
            }
            if (length2 == -1) {
                int length3 = this.dynamicTable.length;
                for (int i3 = this.nextHeaderIndex + 1; i3 < length3; i3++) {
                    Header header2 = this.dynamicTable[i3];
                    header2.getClass();
                    if (nc2.a(header2.name, asciiLowercase)) {
                        Header header3 = this.dynamicTable[i3];
                        header3.getClass();
                        if (nc2.a(header3.value, byteString)) {
                            length2 = Hpack.INSTANCE.getSTATIC_HEADER_TABLE().length + (i3 - this.nextHeaderIndex);
                            break;
                        } else if (length == -1) {
                            length = (i3 - this.nextHeaderIndex) + Hpack.INSTANCE.getSTATIC_HEADER_TABLE().length;
                        }
                    }
                }
            }
            if (length2 != -1) {
                writeInt(length2, 127, 128);
            } else if (length == -1) {
                this.out.writeByte(64);
                writeByteString(asciiLowercase);
                writeByteString(byteString);
                insertIntoDynamicTable(header);
            } else if (!asciiLowercase.startsWith(Header.PSEUDO_PREFIX) || nc2.a(Header.TARGET_AUTHORITY, asciiLowercase)) {
                writeInt(length, 63, 64);
                writeByteString(byteString);
                insertIntoDynamicTable(header);
            } else {
                writeInt(length, 15, 0);
                writeByteString(byteString);
            }
        }
    }

    public final void writeInt(int i, int i2, int i3) {
        Buffer buffer = this.out;
        if (i < i2) {
            buffer.writeByte(i3 | i);
            return;
        }
        buffer.writeByte(i3 | i2);
        int i4 = i - i2;
        while (true) {
            Buffer buffer2 = this.out;
            if (i4 < 128) {
                buffer2.writeByte(i4);
                return;
            } else {
                buffer2.writeByte(128 | (i4 & 127));
                i4 >>>= 7;
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Hpack$Writer(Buffer buffer) {
        this(0, false, buffer, 3, null);
        buffer.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Hpack$Writer(int i, Buffer buffer) {
        this(i, false, buffer, 2, null);
        buffer.getClass();
    }

    public /* synthetic */ Hpack$Writer(int i, boolean z, Buffer buffer, int i2, ts0 ts0Var) {
        this((i2 & 1) != 0 ? 4096 : i, (i2 & 2) != 0 ? true : z, buffer);
    }
}
