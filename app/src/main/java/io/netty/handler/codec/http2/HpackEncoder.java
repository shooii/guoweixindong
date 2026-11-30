package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.dns.DnsRecord;
import io.netty.util.AsciiString;
import io.netty.util.CharsetUtil;
import io.netty.util.internal.MathUtil;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
final class HpackEncoder {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    static final int HUFF_CODE_THRESHOLD = 512;
    static final int NOT_FOUND = -1;
    private final byte hashMask;
    private final HpackEncoder$NameValueEntry head;
    private final HpackHuffmanEncoder hpackHuffmanEncoder;
    private final int huffCodeThreshold;
    private final boolean ignoreMaxHeaderListSize;
    private HpackEncoder$NameValueEntry latest;
    private long maxHeaderListSize;
    private long maxHeaderTableSize;
    private final HpackEncoder$NameEntry[] nameEntries;
    private final HpackEncoder$NameValueEntry[] nameValueEntries;
    private long size;

    public HpackEncoder(boolean z, int i, int i2) {
        AsciiString asciiString = AsciiString.EMPTY_STRING;
        HpackEncoder$NameValueEntry hpackEncoder$NameValueEntry = new HpackEncoder$NameValueEntry(-1, asciiString, asciiString, Http2CodecUtil.MAX_INITIAL_WINDOW_SIZE, null);
        this.head = hpackEncoder$NameValueEntry;
        this.latest = hpackEncoder$NameValueEntry;
        this.hpackHuffmanEncoder = new HpackHuffmanEncoder();
        this.ignoreMaxHeaderListSize = z;
        this.maxHeaderTableSize = 4096L;
        this.maxHeaderListSize = 4294967295L;
        HpackEncoder$NameEntry[] hpackEncoder$NameEntryArr = new HpackEncoder$NameEntry[MathUtil.findNextPositivePowerOfTwo(Math.max(2, Math.min(i, 128)))];
        this.nameEntries = hpackEncoder$NameEntryArr;
        this.nameValueEntries = new HpackEncoder$NameValueEntry[hpackEncoder$NameEntryArr.length];
        this.hashMask = (byte) (hpackEncoder$NameEntryArr.length - 1);
        this.huffCodeThreshold = i2;
    }

    private void addNameEntry(CharSequence charSequence, int i, int i2) {
        int iBucket = bucket(i);
        HpackEncoder$NameEntry[] hpackEncoder$NameEntryArr = this.nameEntries;
        hpackEncoder$NameEntryArr[iBucket] = new HpackEncoder$NameEntry(i, charSequence, i2, hpackEncoder$NameEntryArr[iBucket]);
    }

    private void addNameValueEntry(CharSequence charSequence, CharSequence charSequence2, int i, int i2, int i3) {
        int iHash = hash(i, i2);
        int iBucket = bucket(iHash);
        HpackEncoder$NameValueEntry hpackEncoder$NameValueEntry = new HpackEncoder$NameValueEntry(iHash, charSequence, charSequence2, i3, this.nameValueEntries[iBucket]);
        this.nameValueEntries[iBucket] = hpackEncoder$NameValueEntry;
        this.latest.after = hpackEncoder$NameValueEntry;
        this.latest = hpackEncoder$NameValueEntry;
    }

    private int bucket(int i) {
        return this.hashMask & i;
    }

    private void encodeAndAddEntries(ByteBuf byteBuf, CharSequence charSequence, int i, CharSequence charSequence2, int i2) {
        int index = HpackStaticTable.getIndex(charSequence);
        int iLatestCounter = latestCounter() - 1;
        if (index != -1) {
            encodeLiteral(byteBuf, charSequence, charSequence2, HpackUtil$IndexType.INCREMENTAL, index);
            addNameValueEntry(HpackStaticTable.getEntry(index).name, charSequence2, i, i2, iLatestCounter);
            return;
        }
        HpackEncoder$NameEntry entry = getEntry(charSequence, i);
        if (entry == null) {
            encodeLiteral(byteBuf, charSequence, charSequence2, HpackUtil$IndexType.INCREMENTAL, -1);
            addNameEntry(charSequence, i, iLatestCounter);
            addNameValueEntry(charSequence, charSequence2, i, i2, iLatestCounter);
        } else {
            encodeLiteral(byteBuf, charSequence, charSequence2, HpackUtil$IndexType.INCREMENTAL, getIndexPlusOffset(entry.counter));
            addNameValueEntry(entry.name, charSequence2, i, i2, iLatestCounter);
            entry.counter = iLatestCounter;
        }
    }

    private void encodeHeader(ByteBuf byteBuf, CharSequence charSequence, CharSequence charSequence2, boolean z, long j) {
        if (z) {
            encodeLiteral(byteBuf, charSequence, charSequence2, HpackUtil$IndexType.NEVER, getNameIndex(charSequence));
            return;
        }
        long j2 = this.maxHeaderTableSize;
        if (j2 == 0) {
            int indexInsensitive = HpackStaticTable.getIndexInsensitive(charSequence, charSequence2);
            if (indexInsensitive != -1) {
                encodeInteger(byteBuf, 128, 7, indexInsensitive);
                return;
            } else {
                encodeLiteral(byteBuf, charSequence, charSequence2, HpackUtil$IndexType.NONE, HpackStaticTable.getIndex(charSequence));
                return;
            }
        }
        if (j > j2) {
            encodeLiteral(byteBuf, charSequence, charSequence2, HpackUtil$IndexType.NONE, getNameIndex(charSequence));
            return;
        }
        int iHashCode = AsciiString.hashCode(charSequence);
        int iHashCode2 = AsciiString.hashCode(charSequence2);
        HpackEncoder$NameValueEntry entryInsensitive = getEntryInsensitive(charSequence, iHashCode, charSequence2, iHashCode2);
        if (entryInsensitive != null) {
            encodeInteger(byteBuf, 128, 7, getIndexPlusOffset(entryInsensitive.counter));
            return;
        }
        int indexInsensitive2 = HpackStaticTable.getIndexInsensitive(charSequence, charSequence2);
        if (indexInsensitive2 != -1) {
            encodeInteger(byteBuf, 128, 7, indexInsensitive2);
            return;
        }
        ensureCapacity(j);
        encodeAndAddEntries(byteBuf, charSequence, iHashCode, charSequence2, iHashCode2);
        this.size += j;
    }

    private void encodeHeadersEnforceMaxHeaderListSize(int i, ByteBuf byteBuf, Http2Headers http2Headers, Http2HeadersEncoder$SensitivityDetector http2HeadersEncoder$SensitivityDetector) throws Http2Exception {
        long jSizeOf = 0;
        for (Map$Entry<CharSequence, CharSequence> map$Entry : http2Headers) {
            jSizeOf += HpackHeaderField.sizeOf(map$Entry.getKey(), map$Entry.getValue());
            long j = this.maxHeaderListSize;
            if (jSizeOf > j) {
                Http2CodecUtil.headerListSizeExceeded(i, j, false);
            }
        }
        encodeHeadersIgnoreMaxHeaderListSize(byteBuf, http2Headers, http2HeadersEncoder$SensitivityDetector);
    }

    private void encodeHeadersIgnoreMaxHeaderListSize(ByteBuf byteBuf, Http2Headers http2Headers, Http2HeadersEncoder$SensitivityDetector http2HeadersEncoder$SensitivityDetector) {
        for (Map$Entry<CharSequence, CharSequence> map$Entry : http2Headers) {
            CharSequence key = map$Entry.getKey();
            CharSequence value = map$Entry.getValue();
            encodeHeader(byteBuf, key, value, http2HeadersEncoder$SensitivityDetector.isSensitive(key, value), HpackHeaderField.sizeOf(key, value));
        }
    }

    private static void encodeInteger(ByteBuf byteBuf, int i, int i2, long j) {
        int i3 = DnsRecord.CLASS_ANY >>> (8 - i2);
        long j2 = i3;
        if (j < j2) {
            byteBuf.writeByte((int) (((long) i) | j));
            return;
        }
        byteBuf.writeByte(i | i3);
        long j3 = j - j2;
        while (((-128) & j3) != 0) {
            byteBuf.writeByte((int) ((127 & j3) | 128));
            j3 >>>= 7;
        }
        byteBuf.writeByte((int) j3);
    }

    private void encodeLiteral(ByteBuf byteBuf, CharSequence charSequence, CharSequence charSequence2, HpackUtil$IndexType hpackUtil$IndexType, int i) {
        boolean z = i != -1;
        int i2 = HpackEncoder$1.$SwitchMap$io$netty$handler$codec$http2$HpackUtil$IndexType[hpackUtil$IndexType.ordinal()];
        if (i2 == 1) {
            if (!z) {
                i = 0;
            }
            encodeInteger(byteBuf, 64, 6, i);
        } else if (i2 == 2) {
            if (!z) {
                i = 0;
            }
            encodeInteger(byteBuf, 0, 4, i);
        } else {
            if (i2 != 3) {
                throw new Error("should not reach here");
            }
            if (!z) {
                i = 0;
            }
            encodeInteger(byteBuf, 16, 4, i);
        }
        if (!z) {
            encodeStringLiteral(byteBuf, charSequence);
        }
        encodeStringLiteral(byteBuf, charSequence2);
    }

    private void encodeStringLiteral(ByteBuf byteBuf, CharSequence charSequence) {
        int encodedLength;
        if (charSequence.length() >= this.huffCodeThreshold && (encodedLength = this.hpackHuffmanEncoder.getEncodedLength(charSequence)) < charSequence.length()) {
            encodeInteger(byteBuf, 128, 7, encodedLength);
            this.hpackHuffmanEncoder.encode(byteBuf, charSequence);
            return;
        }
        encodeInteger(byteBuf, 0, 7, charSequence.length());
        if (!(charSequence instanceof AsciiString)) {
            byteBuf.writeCharSequence(charSequence, CharsetUtil.ISO_8859_1);
        } else {
            AsciiString asciiString = (AsciiString) charSequence;
            byteBuf.writeBytes(asciiString.array(), asciiString.arrayOffset(), asciiString.length());
        }
    }

    private void ensureCapacity(long j) {
        while (this.maxHeaderTableSize - this.size < j) {
            remove();
        }
    }

    private HpackEncoder$NameEntry getEntry(CharSequence charSequence, int i) {
        for (HpackEncoder$NameEntry hpackEncoder$NameEntry = this.nameEntries[bucket(i)]; hpackEncoder$NameEntry != null; hpackEncoder$NameEntry = hpackEncoder$NameEntry.next) {
            if (hpackEncoder$NameEntry.hash == i && HpackUtil.equalsConstantTime(charSequence, hpackEncoder$NameEntry.name) != 0) {
                return hpackEncoder$NameEntry;
            }
        }
        return null;
    }

    private HpackEncoder$NameValueEntry getEntryInsensitive(CharSequence charSequence, int i, CharSequence charSequence2, int i2) {
        int iHash = hash(i, i2);
        for (HpackEncoder$NameValueEntry hpackEncoder$NameValueEntry = this.nameValueEntries[bucket(iHash)]; hpackEncoder$NameValueEntry != null; hpackEncoder$NameValueEntry = hpackEncoder$NameValueEntry.next) {
            if (hpackEncoder$NameValueEntry.hash == iHash && HpackUtil.equalsVariableTime(charSequence2, hpackEncoder$NameValueEntry.value) && HpackUtil.equalsVariableTime(charSequence, hpackEncoder$NameValueEntry.name)) {
                return hpackEncoder$NameValueEntry;
            }
        }
        return null;
    }

    private int getIndex(int i) {
        return (i - latestCounter()) + 1;
    }

    private int getIndexPlusOffset(int i) {
        return getIndex(i) + HpackStaticTable.length;
    }

    private int getNameIndex(CharSequence charSequence) {
        int index = HpackStaticTable.getIndex(charSequence);
        if (index != -1) {
            return index;
        }
        HpackEncoder$NameEntry entry = getEntry(charSequence, AsciiString.hashCode(charSequence));
        if (entry == null) {
            return -1;
        }
        return getIndexPlusOffset(entry.counter);
    }

    private static int hash(int i, int i2) {
        return (i * 31) + i2;
    }

    private boolean isEmpty() {
        return this.size == 0;
    }

    private int latestCounter() {
        return this.latest.counter;
    }

    private void remove() {
        HpackEncoder$NameValueEntry hpackEncoder$NameValueEntry = this.head.after;
        removeNameValueEntry(hpackEncoder$NameValueEntry);
        removeNameEntryMatchingCounter(hpackEncoder$NameValueEntry.name, hpackEncoder$NameValueEntry.counter);
        this.head.after = hpackEncoder$NameValueEntry.after;
        hpackEncoder$NameValueEntry.unlink();
        this.size -= (long) hpackEncoder$NameValueEntry.size();
        if (isEmpty()) {
            this.latest = this.head;
        }
    }

    private void removeNameEntryMatchingCounter(CharSequence charSequence, int i) {
        int iBucket = bucket(AsciiString.hashCode(charSequence));
        HpackEncoder$NameEntry[] hpackEncoder$NameEntryArr = this.nameEntries;
        HpackEncoder$NameEntry hpackEncoder$NameEntry = hpackEncoder$NameEntryArr[iBucket];
        if (hpackEncoder$NameEntry == null) {
            return;
        }
        int i2 = hpackEncoder$NameEntry.counter;
        HpackEncoder$NameEntry hpackEncoder$NameEntry2 = hpackEncoder$NameEntry.next;
        if (i == i2) {
            hpackEncoder$NameEntryArr[iBucket] = hpackEncoder$NameEntry2;
            hpackEncoder$NameEntry.unlink();
            return;
        }
        HpackEncoder$NameEntry hpackEncoder$NameEntry3 = hpackEncoder$NameEntry;
        HpackEncoder$NameEntry hpackEncoder$NameEntry4 = hpackEncoder$NameEntry2;
        while (hpackEncoder$NameEntry4 != null) {
            int i3 = hpackEncoder$NameEntry4.counter;
            HpackEncoder$NameEntry hpackEncoder$NameEntry5 = hpackEncoder$NameEntry4.next;
            if (i == i3) {
                hpackEncoder$NameEntry3.next = hpackEncoder$NameEntry5;
                hpackEncoder$NameEntry4.unlink();
                return;
            } else {
                hpackEncoder$NameEntry3 = hpackEncoder$NameEntry4;
                hpackEncoder$NameEntry4 = hpackEncoder$NameEntry5;
            }
        }
    }

    private void removeNameValueEntry(HpackEncoder$NameValueEntry hpackEncoder$NameValueEntry) {
        int iBucket = bucket(hpackEncoder$NameValueEntry.hash);
        HpackEncoder$NameValueEntry[] hpackEncoder$NameValueEntryArr = this.nameValueEntries;
        HpackEncoder$NameValueEntry hpackEncoder$NameValueEntry2 = hpackEncoder$NameValueEntryArr[iBucket];
        if (hpackEncoder$NameValueEntry2 == hpackEncoder$NameValueEntry) {
            hpackEncoder$NameValueEntryArr[iBucket] = hpackEncoder$NameValueEntry.next;
            return;
        }
        while (true) {
            HpackEncoder$NameValueEntry hpackEncoder$NameValueEntry3 = hpackEncoder$NameValueEntry2.next;
            if (hpackEncoder$NameValueEntry3 == hpackEncoder$NameValueEntry) {
                hpackEncoder$NameValueEntry2.next = hpackEncoder$NameValueEntry.next;
                return;
            }
            hpackEncoder$NameValueEntry2 = hpackEncoder$NameValueEntry3;
        }
    }

    public void encodeHeaders(int i, ByteBuf byteBuf, Http2Headers http2Headers, Http2HeadersEncoder$SensitivityDetector http2HeadersEncoder$SensitivityDetector) throws Http2Exception {
        if (this.ignoreMaxHeaderListSize) {
            encodeHeadersIgnoreMaxHeaderListSize(byteBuf, http2Headers, http2HeadersEncoder$SensitivityDetector);
        } else {
            encodeHeadersEnforceMaxHeaderListSize(i, byteBuf, http2Headers, http2HeadersEncoder$SensitivityDetector);
        }
    }

    public HpackHeaderField getHeaderField(int i) {
        HpackEncoder$NameValueEntry hpackEncoder$NameValueEntry = this.head;
        while (true) {
            int i2 = i + 1;
            if (i >= length()) {
                return hpackEncoder$NameValueEntry;
            }
            hpackEncoder$NameValueEntry = hpackEncoder$NameValueEntry.after;
            i = i2;
        }
    }

    public long getMaxHeaderListSize() {
        return this.maxHeaderListSize;
    }

    public long getMaxHeaderTableSize() {
        return this.maxHeaderTableSize;
    }

    public int length() {
        if (isEmpty()) {
            return 0;
        }
        return getIndex(this.head.after.counter);
    }

    public void setMaxHeaderListSize(long j) throws Http2Exception {
        if (j < 0 || j > 4294967295L) {
            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Header List Size must be >= %d and <= %d but was %d", 0L, 4294967295L, Long.valueOf(j));
        }
        this.maxHeaderListSize = j;
    }

    public void setMaxHeaderTableSize(ByteBuf byteBuf, long j) throws Http2Exception {
        if (j < 0 || j > 4294967295L) {
            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Header Table Size must be >= %d and <= %d but was %d", 0L, 4294967295L, Long.valueOf(j));
        }
        if (this.maxHeaderTableSize == j) {
            return;
        }
        this.maxHeaderTableSize = j;
        ensureCapacity(0L);
        encodeInteger(byteBuf, 32, 5, j);
    }

    public long size() {
        return this.size;
    }

    private static void encodeInteger(ByteBuf byteBuf, int i, int i2, int i3) {
        encodeInteger(byteBuf, i, i2, i3);
    }

    public HpackEncoder(boolean z) {
        this(z, 64, HUFF_CODE_THRESHOLD);
    }

    public HpackEncoder() {
        this(false);
    }
}
