package okhttp3.internal.http2;

import defpackage.ae;
import defpackage.pf0;
import defpackage.ts0;
import defpackage.y32;
import io.netty.handler.codec.dns.DnsRecord;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Okio;
import okio.Source;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Hpack$Reader {
    public Header[] dynamicTable;
    public int dynamicTableByteCount;
    public int headerCount;
    private final List<Header> headerList;
    private final int headerTableSizeSetting;
    private int maxDynamicTableByteCount;
    private int nextHeaderIndex;
    private final BufferedSource source;

    public Hpack$Reader(Source source, int i, int i2) {
        source.getClass();
        this.headerTableSizeSetting = i;
        this.maxDynamicTableByteCount = i2;
        this.headerList = new ArrayList();
        this.source = Okio.buffer(source);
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

    private final int dynamicTableIndex(int i) {
        return this.nextHeaderIndex + 1 + i;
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
                int i4 = header.hpackSize;
                i -= i4;
                this.dynamicTableByteCount -= i4;
                this.headerCount--;
                i3++;
            }
            Header[] headerArr = this.dynamicTable;
            System.arraycopy(headerArr, i2 + 1, headerArr, i2 + 1 + i3, this.headerCount);
            this.nextHeaderIndex += i3;
        }
        return i3;
    }

    private final ByteString getName(int i) throws IOException {
        if (isStaticHeader(i)) {
            return Hpack.INSTANCE.getSTATIC_HEADER_TABLE()[i].name;
        }
        int iDynamicTableIndex = dynamicTableIndex(i - Hpack.INSTANCE.getSTATIC_HEADER_TABLE().length);
        if (iDynamicTableIndex >= 0) {
            Header[] headerArr = this.dynamicTable;
            if (iDynamicTableIndex < headerArr.length) {
                Header header = headerArr[iDynamicTableIndex];
                header.getClass();
                return header.name;
            }
        }
        y32.a("Header index too large ", i + 1);
        return null;
    }

    private final void insertIntoDynamicTable(int i, Header header) {
        this.headerList.add(header);
        int i2 = header.hpackSize;
        if (i != -1) {
            Header header2 = this.dynamicTable[dynamicTableIndex(i)];
            header2.getClass();
            i2 -= header2.hpackSize;
        }
        int i3 = this.maxDynamicTableByteCount;
        if (i2 > i3) {
            clearDynamicTable();
            return;
        }
        int iEvictToRecoverBytes = evictToRecoverBytes((this.dynamicTableByteCount + i2) - i3);
        if (i == -1) {
            int i4 = this.headerCount + 1;
            Header[] headerArr = this.dynamicTable;
            if (i4 > headerArr.length) {
                Header[] headerArr2 = new Header[headerArr.length * 2];
                System.arraycopy(headerArr, 0, headerArr2, headerArr.length, headerArr.length);
                this.nextHeaderIndex = this.dynamicTable.length - 1;
                this.dynamicTable = headerArr2;
                headerArr = headerArr2;
            }
            int i5 = this.nextHeaderIndex;
            this.nextHeaderIndex = i5 - 1;
            headerArr[i5] = header;
            this.headerCount++;
        } else {
            this.dynamicTable[i + dynamicTableIndex(i) + iEvictToRecoverBytes] = header;
        }
        this.dynamicTableByteCount += i2;
    }

    private final boolean isStaticHeader(int i) {
        return i >= 0 && i <= Hpack.INSTANCE.getSTATIC_HEADER_TABLE().length - 1;
    }

    private final int readByte() throws IOException {
        return Util.and(this.source.readByte(), DnsRecord.CLASS_ANY);
    }

    private final void readIndexedHeader(int i) throws IOException {
        if (isStaticHeader(i)) {
            this.headerList.add(Hpack.INSTANCE.getSTATIC_HEADER_TABLE()[i]);
            return;
        }
        int iDynamicTableIndex = dynamicTableIndex(i - Hpack.INSTANCE.getSTATIC_HEADER_TABLE().length);
        if (iDynamicTableIndex >= 0) {
            Header[] headerArr = this.dynamicTable;
            if (iDynamicTableIndex < headerArr.length) {
                List<Header> list = this.headerList;
                Header header = headerArr[iDynamicTableIndex];
                header.getClass();
                list.add(header);
                return;
            }
        }
        y32.a("Header index too large ", i + 1);
    }

    private final void readLiteralHeaderWithIncrementalIndexingIndexedName(int i) throws IOException {
        insertIntoDynamicTable(-1, new Header(getName(i), readByteString()));
    }

    private final void readLiteralHeaderWithIncrementalIndexingNewName() throws IOException {
        insertIntoDynamicTable(-1, new Header(Hpack.INSTANCE.checkLowercase(readByteString()), readByteString()));
    }

    private final void readLiteralHeaderWithoutIndexingIndexedName(int i) throws IOException {
        this.headerList.add(new Header(getName(i), readByteString()));
    }

    private final void readLiteralHeaderWithoutIndexingNewName() throws IOException {
        this.headerList.add(new Header(Hpack.INSTANCE.checkLowercase(readByteString()), readByteString()));
    }

    public final List<Header> getAndResetHeaderList() {
        List<Header> listJ0 = pf0.j0(this.headerList);
        this.headerList.clear();
        return listJ0;
    }

    public final int maxDynamicTableByteCount() {
        return this.maxDynamicTableByteCount;
    }

    public final ByteString readByteString() throws IOException {
        int i = readByte();
        boolean z = (i & 128) == 128;
        long j = readInt(i, 127);
        if (!z) {
            return this.source.readByteString(j);
        }
        Buffer buffer = new Buffer();
        Huffman.INSTANCE.decode(this.source, j, buffer);
        return buffer.readByteString();
    }

    public final void readHeaders() throws IOException {
        while (!this.source.exhausted()) {
            int iAnd = Util.and(this.source.readByte(), DnsRecord.CLASS_ANY);
            if (iAnd == 128) {
                sk5.a("index == 0");
                return;
            }
            if ((iAnd & 128) == 128) {
                readIndexedHeader(readInt(iAnd, 127) - 1);
            } else if (iAnd == 64) {
                readLiteralHeaderWithIncrementalIndexingNewName();
            } else if ((iAnd & 64) == 64) {
                readLiteralHeaderWithIncrementalIndexingIndexedName(readInt(iAnd, 63) - 1);
            } else if ((iAnd & 32) == 32) {
                int i = readInt(iAnd, 31);
                this.maxDynamicTableByteCount = i;
                if (i < 0 || i > this.headerTableSizeSetting) {
                    y32.a("Invalid dynamic table size update ", this.maxDynamicTableByteCount);
                    return;
                }
                adjustDynamicTableByteCount();
            } else if (iAnd == 16 || iAnd == 0) {
                readLiteralHeaderWithoutIndexingNewName();
            } else {
                readLiteralHeaderWithoutIndexingIndexedName(readInt(iAnd, 15) - 1);
            }
        }
    }

    public final int readInt(int i, int i2) throws IOException {
        int i3 = i & i2;
        if (i3 < i2) {
            return i3;
        }
        int i4 = 0;
        while (true) {
            int i5 = readByte();
            if ((i5 & 128) == 0) {
                return i2 + (i5 << i4);
            }
            i2 += (i5 & 127) << i4;
            i4 += 7;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Hpack$Reader(Source source, int i) {
        this(source, i, 0, 4, null);
        source.getClass();
    }

    public /* synthetic */ Hpack$Reader(Source source, int i, int i2, int i3, ts0 ts0Var) {
        this(source, i, (i3 & 4) != 0 ? i : i2);
    }
}
