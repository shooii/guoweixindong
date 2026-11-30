package io.netty.handler.codec.http2;

import io.netty.handler.codec.CharSequenceValueConverter;
import io.netty.handler.codec.Headers;
import io.netty.util.AsciiString;
import io.netty.util.HashingStrategy;
import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.ObjectUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map$Entry;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ReadOnlyHttp2Headers implements Http2Headers {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final byte PSEUDO_HEADER_TOKEN = 58;
    private final AsciiString[] otherHeaders;
    private final AsciiString[] pseudoHeaders;

    private ReadOnlyHttp2Headers(boolean z, AsciiString[] asciiStringArr, AsciiString... asciiStringArr2) {
        if ((asciiStringArr2.length & 1) != 0) {
            throw newInvalidArraySizeException();
        }
        if (z) {
            validateHeaders(asciiStringArr, asciiStringArr2);
        }
        this.pseudoHeaders = asciiStringArr;
        this.otherHeaders = asciiStringArr2;
    }

    public static /* synthetic */ AsciiString[] access$100(ReadOnlyHttp2Headers readOnlyHttp2Headers) {
        return readOnlyHttp2Headers.pseudoHeaders;
    }

    public static /* synthetic */ AsciiString[] access$200(ReadOnlyHttp2Headers readOnlyHttp2Headers) {
        return readOnlyHttp2Headers.otherHeaders;
    }

    public static ReadOnlyHttp2Headers clientHeaders(boolean z, AsciiString asciiString, AsciiString asciiString2, AsciiString asciiString3, AsciiString asciiString4, AsciiString... asciiStringArr) {
        return new ReadOnlyHttp2Headers(z, new AsciiString[]{Http2Headers$PseudoHeaderName.METHOD.value(), asciiString, Http2Headers$PseudoHeaderName.PATH.value(), asciiString2, Http2Headers$PseudoHeaderName.SCHEME.value(), asciiString3, Http2Headers$PseudoHeaderName.AUTHORITY.value(), asciiString4}, asciiStringArr);
    }

    private static boolean contains(CharSequence charSequence, int i, CharSequence charSequence2, int i2, HashingStrategy<CharSequence> hashingStrategy, AsciiString[] asciiStringArr) {
        int length = asciiStringArr.length - 1;
        for (int i3 = 0; i3 < length; i3 += 2) {
            AsciiString asciiString = asciiStringArr[i3];
            AsciiString asciiString2 = asciiStringArr[i3 + 1];
            if (asciiString.hashCode() == i && asciiString2.hashCode() == i2 && asciiString.contentEqualsIgnoreCase(charSequence) && hashingStrategy.equals(asciiString2, charSequence2)) {
                return true;
            }
        }
        return false;
    }

    private AsciiString get0(CharSequence charSequence) {
        int iHashCode = AsciiString.hashCode(charSequence);
        int length = this.pseudoHeaders.length - 1;
        for (int i = 0; i < length; i += 2) {
            AsciiString asciiString = this.pseudoHeaders[i];
            if (asciiString.hashCode() == iHashCode && asciiString.contentEqualsIgnoreCase(charSequence)) {
                return this.pseudoHeaders[i + 1];
            }
        }
        int length2 = this.otherHeaders.length - 1;
        for (int i2 = 0; i2 < length2; i2 += 2) {
            AsciiString asciiString2 = this.otherHeaders[i2];
            if (asciiString2.hashCode() == iHashCode && asciiString2.contentEqualsIgnoreCase(charSequence)) {
                return this.otherHeaders[i2 + 1];
            }
        }
        return null;
    }

    private static IllegalArgumentException newInvalidArraySizeException() {
        return new IllegalArgumentException("pseudoHeaders and otherHeaders must be arrays of [name, value] pairs");
    }

    public static ReadOnlyHttp2Headers serverHeaders(boolean z, AsciiString asciiString, AsciiString... asciiStringArr) {
        return new ReadOnlyHttp2Headers(z, new AsciiString[]{Http2Headers$PseudoHeaderName.STATUS.value(), asciiString}, asciiStringArr);
    }

    public static ReadOnlyHttp2Headers trailers(boolean z, AsciiString... asciiStringArr) {
        return new ReadOnlyHttp2Headers(z, EmptyArrays.EMPTY_ASCII_STRINGS, asciiStringArr);
    }

    private static void validateHeaders(AsciiString[] asciiStringArr, AsciiString... asciiStringArr2) {
        for (int i = 1; i < asciiStringArr.length; i += 2) {
            ObjectUtil.checkNotNullArrayParam(asciiStringArr[i], i, "pseudoHeaders");
        }
        int length = asciiStringArr2.length - 1;
        boolean z = false;
        for (int i2 = 0; i2 < length; i2 += 2) {
            AsciiString asciiString = asciiStringArr2[i2];
            DefaultHttp2Headers.HTTP2_NAME_VALIDATOR.validateName(asciiString);
            if (z || asciiString.isEmpty() || asciiString.byteAt(0) == 58) {
                if (z && !asciiString.isEmpty() && asciiString.byteAt(0) == 58) {
                    ym5.a("otherHeaders name at index ", i2, " is a pseudo header that appears after non-pseudo headers.");
                    return;
                }
            } else {
                z = true;
            }
            int i3 = i2 + 1;
            ObjectUtil.checkNotNullArrayParam(asciiStringArr2[i3], i3, "otherHeaders");
        }
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers add(CharSequence charSequence, CharSequence charSequence2) {
        return add2(charSequence, charSequence2);
    }

    /* JADX INFO: renamed from: addBoolean, reason: avoid collision after fix types in other method */
    public Http2Headers addBoolean2(CharSequence charSequence, boolean z) {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: addByte, reason: avoid collision after fix types in other method */
    public Http2Headers addByte2(CharSequence charSequence, byte b) {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: addChar, reason: avoid collision after fix types in other method */
    public Http2Headers addChar2(CharSequence charSequence, char c) {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: addDouble, reason: avoid collision after fix types in other method */
    public Http2Headers addDouble2(CharSequence charSequence, double d) {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: addFloat, reason: avoid collision after fix types in other method */
    public Http2Headers addFloat2(CharSequence charSequence, float f) {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: addInt, reason: avoid collision after fix types in other method */
    public Http2Headers addInt2(CharSequence charSequence, int i) {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: addLong, reason: avoid collision after fix types in other method */
    public Http2Headers addLong2(CharSequence charSequence, long j) {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: addObject, reason: avoid collision after fix types in other method */
    public Http2Headers addObject2(CharSequence charSequence, Object obj) {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: addShort, reason: avoid collision after fix types in other method */
    public Http2Headers addShort2(CharSequence charSequence, short s) {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: addTimeMillis, reason: avoid collision after fix types in other method */
    public Http2Headers addTimeMillis2(CharSequence charSequence, long j) {
        throw new UnsupportedOperationException("read only");
    }

    @Override // io.netty.handler.codec.http2.Http2Headers
    public CharSequence authority() {
        return get2((CharSequence) Http2Headers$PseudoHeaderName.AUTHORITY.value());
    }

    @Override // io.netty.handler.codec.Headers
    public Http2Headers clear() {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: containsBoolean, reason: avoid collision after fix types in other method */
    public boolean containsBoolean2(CharSequence charSequence, boolean z) {
        return contains2(charSequence, (CharSequence) String.valueOf(z));
    }

    /* JADX INFO: renamed from: containsByte, reason: avoid collision after fix types in other method */
    public boolean containsByte2(CharSequence charSequence, byte b) {
        return contains2(charSequence, (CharSequence) String.valueOf((int) b));
    }

    /* JADX INFO: renamed from: containsChar, reason: avoid collision after fix types in other method */
    public boolean containsChar2(CharSequence charSequence, char c) {
        return contains2(charSequence, (CharSequence) String.valueOf(c));
    }

    /* JADX INFO: renamed from: containsDouble, reason: avoid collision after fix types in other method */
    public boolean containsDouble2(CharSequence charSequence, double d) {
        return contains2(charSequence, (CharSequence) String.valueOf(d));
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ boolean containsFloat(CharSequence charSequence, float f) {
        return containsFloat2(charSequence, f);
    }

    /* JADX INFO: renamed from: containsInt, reason: avoid collision after fix types in other method */
    public boolean containsInt2(CharSequence charSequence, int i) {
        return contains2(charSequence, (CharSequence) String.valueOf(i));
    }

    /* JADX INFO: renamed from: containsLong, reason: avoid collision after fix types in other method */
    public boolean containsLong2(CharSequence charSequence, long j) {
        return contains2(charSequence, (CharSequence) String.valueOf(j));
    }

    /* JADX INFO: renamed from: containsObject, reason: avoid collision after fix types in other method */
    public boolean containsObject2(CharSequence charSequence, Object obj) {
        return obj instanceof CharSequence ? contains2(charSequence, (CharSequence) obj) : contains2(charSequence, (CharSequence) obj.toString());
    }

    /* JADX INFO: renamed from: containsShort, reason: avoid collision after fix types in other method */
    public boolean containsShort2(CharSequence charSequence, short s) {
        return contains2(charSequence, (CharSequence) String.valueOf((int) s));
    }

    /* JADX INFO: renamed from: containsTimeMillis, reason: avoid collision after fix types in other method */
    public boolean containsTimeMillis2(CharSequence charSequence, long j) {
        return contains2(charSequence, (CharSequence) String.valueOf(j));
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ CharSequence get(CharSequence charSequence, CharSequence charSequence2) {
        return get2(charSequence, charSequence2);
    }

    /* JADX INFO: renamed from: getAll, reason: avoid collision after fix types in other method */
    public List<CharSequence> getAll2(CharSequence charSequence) {
        int iHashCode = AsciiString.hashCode(charSequence);
        ArrayList arrayList = new ArrayList();
        int length = this.pseudoHeaders.length - 1;
        for (int i = 0; i < length; i += 2) {
            AsciiString asciiString = this.pseudoHeaders[i];
            if (asciiString.hashCode() == iHashCode && asciiString.contentEqualsIgnoreCase(charSequence)) {
                arrayList.add(this.pseudoHeaders[i + 1]);
            }
        }
        int length2 = this.otherHeaders.length - 1;
        for (int i2 = 0; i2 < length2; i2 += 2) {
            AsciiString asciiString2 = this.otherHeaders[i2];
            if (asciiString2.hashCode() == iHashCode && asciiString2.contentEqualsIgnoreCase(charSequence)) {
                arrayList.add(this.otherHeaders[i2 + 1]);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: getAllAndRemove, reason: avoid collision after fix types in other method */
    public List<CharSequence> getAllAndRemove2(CharSequence charSequence) {
        throw new UnsupportedOperationException("read only");
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ CharSequence getAndRemove(CharSequence charSequence, CharSequence charSequence2) {
        return getAndRemove2(charSequence, charSequence2);
    }

    /* JADX INFO: renamed from: getBoolean, reason: avoid collision after fix types in other method */
    public Boolean getBoolean2(CharSequence charSequence) {
        AsciiString asciiString = get0(charSequence);
        if (asciiString != null) {
            return Boolean.valueOf(CharSequenceValueConverter.INSTANCE.convertToBoolean2((CharSequence) asciiString));
        }
        return null;
    }

    /* JADX INFO: renamed from: getBooleanAndRemove, reason: avoid collision after fix types in other method */
    public Boolean getBooleanAndRemove2(CharSequence charSequence) {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: getByte, reason: avoid collision after fix types in other method */
    public Byte getByte2(CharSequence charSequence) {
        AsciiString asciiString = get0(charSequence);
        if (asciiString != null) {
            return Byte.valueOf(CharSequenceValueConverter.INSTANCE.convertToByte2((CharSequence) asciiString));
        }
        return null;
    }

    /* JADX INFO: renamed from: getByteAndRemove, reason: avoid collision after fix types in other method */
    public Byte getByteAndRemove2(CharSequence charSequence) {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: getChar, reason: avoid collision after fix types in other method */
    public Character getChar2(CharSequence charSequence) {
        AsciiString asciiString = get0(charSequence);
        if (asciiString != null) {
            return Character.valueOf(CharSequenceValueConverter.INSTANCE.convertToChar2((CharSequence) asciiString));
        }
        return null;
    }

    /* JADX INFO: renamed from: getCharAndRemove, reason: avoid collision after fix types in other method */
    public Character getCharAndRemove2(CharSequence charSequence) {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: getDouble, reason: avoid collision after fix types in other method */
    public Double getDouble2(CharSequence charSequence) {
        AsciiString asciiString = get0(charSequence);
        if (asciiString != null) {
            return Double.valueOf(CharSequenceValueConverter.INSTANCE.convertToDouble2((CharSequence) asciiString));
        }
        return null;
    }

    /* JADX INFO: renamed from: getDoubleAndRemove, reason: avoid collision after fix types in other method */
    public Double getDoubleAndRemove2(CharSequence charSequence) {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: getFloat, reason: avoid collision after fix types in other method */
    public Float getFloat2(CharSequence charSequence) {
        AsciiString asciiString = get0(charSequence);
        if (asciiString != null) {
            return Float.valueOf(CharSequenceValueConverter.INSTANCE.convertToFloat2((CharSequence) asciiString));
        }
        return null;
    }

    /* JADX INFO: renamed from: getFloatAndRemove, reason: avoid collision after fix types in other method */
    public Float getFloatAndRemove2(CharSequence charSequence) {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: getInt, reason: avoid collision after fix types in other method */
    public Integer getInt2(CharSequence charSequence) {
        AsciiString asciiString = get0(charSequence);
        if (asciiString != null) {
            return Integer.valueOf(CharSequenceValueConverter.INSTANCE.convertToInt2((CharSequence) asciiString));
        }
        return null;
    }

    /* JADX INFO: renamed from: getIntAndRemove, reason: avoid collision after fix types in other method */
    public Integer getIntAndRemove2(CharSequence charSequence) {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: getLong, reason: avoid collision after fix types in other method */
    public Long getLong2(CharSequence charSequence) {
        AsciiString asciiString = get0(charSequence);
        if (asciiString != null) {
            return Long.valueOf(CharSequenceValueConverter.INSTANCE.convertToLong2((CharSequence) asciiString));
        }
        return null;
    }

    /* JADX INFO: renamed from: getLongAndRemove, reason: avoid collision after fix types in other method */
    public Long getLongAndRemove2(CharSequence charSequence) {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: getShort, reason: avoid collision after fix types in other method */
    public Short getShort2(CharSequence charSequence) {
        AsciiString asciiString = get0(charSequence);
        if (asciiString != null) {
            return Short.valueOf(CharSequenceValueConverter.INSTANCE.convertToShort2((CharSequence) asciiString));
        }
        return null;
    }

    /* JADX INFO: renamed from: getShortAndRemove, reason: avoid collision after fix types in other method */
    public Short getShortAndRemove2(CharSequence charSequence) {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: getTimeMillis, reason: avoid collision after fix types in other method */
    public Long getTimeMillis2(CharSequence charSequence) {
        AsciiString asciiString = get0(charSequence);
        if (asciiString != null) {
            return Long.valueOf(CharSequenceValueConverter.INSTANCE.convertToTimeMillis2((CharSequence) asciiString));
        }
        return null;
    }

    /* JADX INFO: renamed from: getTimeMillisAndRemove, reason: avoid collision after fix types in other method */
    public Long getTimeMillisAndRemove2(CharSequence charSequence) {
        throw new UnsupportedOperationException("read only");
    }

    @Override // io.netty.handler.codec.Headers
    public boolean isEmpty() {
        return this.pseudoHeaders.length == 0 && this.otherHeaders.length == 0;
    }

    @Override // io.netty.handler.codec.http2.Http2Headers, io.netty.handler.codec.Headers, java.lang.Iterable
    public Iterator<Map$Entry<CharSequence, CharSequence>> iterator() {
        return new ReadOnlyHttp2Headers$ReadOnlyIterator(this, null);
    }

    @Override // io.netty.handler.codec.http2.Http2Headers
    public CharSequence method() {
        return get2((CharSequence) Http2Headers$PseudoHeaderName.METHOD.value());
    }

    @Override // io.netty.handler.codec.Headers
    public Set<CharSequence> names() {
        if (isEmpty()) {
            return Collections.EMPTY_SET;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(size());
        int length = this.pseudoHeaders.length - 1;
        for (int i = 0; i < length; i += 2) {
            linkedHashSet.add(this.pseudoHeaders[i]);
        }
        int length2 = this.otherHeaders.length - 1;
        for (int i2 = 0; i2 < length2; i2 += 2) {
            linkedHashSet.add(this.otherHeaders[i2]);
        }
        return linkedHashSet;
    }

    @Override // io.netty.handler.codec.http2.Http2Headers
    public CharSequence path() {
        return get2((CharSequence) Http2Headers$PseudoHeaderName.PATH.value());
    }

    /* JADX INFO: renamed from: remove, reason: avoid collision after fix types in other method */
    public boolean remove2(CharSequence charSequence) {
        throw new UnsupportedOperationException("read only");
    }

    @Override // io.netty.handler.codec.http2.Http2Headers
    public CharSequence scheme() {
        return get2((CharSequence) Http2Headers$PseudoHeaderName.SCHEME.value());
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers set(CharSequence charSequence, CharSequence charSequence2) {
        return set2(charSequence, charSequence2);
    }

    @Override // io.netty.handler.codec.Headers
    /* JADX INFO: renamed from: setAll, reason: avoid collision after fix types in other method */
    public Http2Headers setAll2(Headers<? extends CharSequence, ? extends CharSequence, ?> headers) {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: setBoolean, reason: avoid collision after fix types in other method */
    public Http2Headers setBoolean2(CharSequence charSequence, boolean z) {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: setByte, reason: avoid collision after fix types in other method */
    public Http2Headers setByte2(CharSequence charSequence, byte b) {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: setChar, reason: avoid collision after fix types in other method */
    public Http2Headers setChar2(CharSequence charSequence, char c) {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: setDouble, reason: avoid collision after fix types in other method */
    public Http2Headers setDouble2(CharSequence charSequence, double d) {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: setFloat, reason: avoid collision after fix types in other method */
    public Http2Headers setFloat2(CharSequence charSequence, float f) {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: setInt, reason: avoid collision after fix types in other method */
    public Http2Headers setInt2(CharSequence charSequence, int i) {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: setLong, reason: avoid collision after fix types in other method */
    public Http2Headers setLong2(CharSequence charSequence, long j) {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: setObject, reason: avoid collision after fix types in other method */
    public Http2Headers setObject2(CharSequence charSequence, Object obj) {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: setShort, reason: avoid collision after fix types in other method */
    public Http2Headers setShort2(CharSequence charSequence, short s) {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: setTimeMillis, reason: avoid collision after fix types in other method */
    public Http2Headers setTimeMillis2(CharSequence charSequence, long j) {
        throw new UnsupportedOperationException("read only");
    }

    @Override // io.netty.handler.codec.Headers
    public int size() {
        return (this.pseudoHeaders.length + this.otherHeaders.length) >>> 1;
    }

    @Override // io.netty.handler.codec.http2.Http2Headers
    public CharSequence status() {
        return get2((CharSequence) Http2Headers$PseudoHeaderName.STATUS.value());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(ReadOnlyHttp2Headers.class.getSimpleName());
        sb.append('[');
        String str = "";
        for (Map$Entry<CharSequence, CharSequence> map$Entry : this) {
            sb.append(str);
            sb.append(map$Entry.getKey());
            sb.append(": ");
            sb.append(map$Entry.getValue());
            str = ", ";
        }
        sb.append(']');
        return sb.toString();
    }

    @Override // io.netty.handler.codec.http2.Http2Headers
    public Iterator<CharSequence> valueIterator(CharSequence charSequence) {
        return new ReadOnlyHttp2Headers$ReadOnlyValueIterator(this, charSequence);
    }

    /* JADX INFO: renamed from: containsFloat, reason: avoid collision after fix types in other method */
    public boolean containsFloat2(CharSequence charSequence, float f) {
        return false;
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers addBoolean(CharSequence charSequence, boolean z) {
        return addBoolean2(charSequence, z);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers addByte(CharSequence charSequence, byte b) {
        return addByte2(charSequence, b);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers addChar(CharSequence charSequence, char c) {
        return addChar2(charSequence, c);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers addDouble(CharSequence charSequence, double d) {
        return addDouble2(charSequence, d);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers addFloat(CharSequence charSequence, float f) {
        return addFloat2(charSequence, f);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers addInt(CharSequence charSequence, int i) {
        return addInt2(charSequence, i);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers addLong(CharSequence charSequence, long j) {
        return addLong2(charSequence, j);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers addObject(CharSequence charSequence, Object obj) {
        return addObject2(charSequence, obj);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers addShort(CharSequence charSequence, short s) {
        return addShort2(charSequence, s);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers addTimeMillis(CharSequence charSequence, long j) {
        return addTimeMillis2(charSequence, j);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers clear() {
        return clear();
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ List<CharSequence> getAllAndRemove(CharSequence charSequence) {
        return getAllAndRemove2(charSequence);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ boolean getBooleanAndRemove(CharSequence charSequence, boolean z) {
        return getBooleanAndRemove2(charSequence, z);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Byte getByteAndRemove(CharSequence charSequence) {
        return getByteAndRemove2(charSequence);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Character getCharAndRemove(CharSequence charSequence) {
        return getCharAndRemove2(charSequence);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Double getDoubleAndRemove(CharSequence charSequence) {
        return getDoubleAndRemove2(charSequence);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Float getFloatAndRemove(CharSequence charSequence) {
        return getFloatAndRemove2(charSequence);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Integer getIntAndRemove(CharSequence charSequence) {
        return getIntAndRemove2(charSequence);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Long getLongAndRemove(CharSequence charSequence) {
        return getLongAndRemove2(charSequence);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ short getShortAndRemove(CharSequence charSequence, short s) {
        return getShortAndRemove2(charSequence, s);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Long getTimeMillisAndRemove(CharSequence charSequence) {
        return getTimeMillisAndRemove2(charSequence);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ boolean remove(CharSequence charSequence) {
        return remove2(charSequence);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers setAll(Headers<? extends CharSequence, ? extends CharSequence, ?> headers) {
        return setAll2(headers);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers setBoolean(CharSequence charSequence, boolean z) {
        return setBoolean2(charSequence, z);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers setByte(CharSequence charSequence, byte b) {
        return setByte2(charSequence, b);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers setChar(CharSequence charSequence, char c) {
        return setChar2(charSequence, c);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers setDouble(CharSequence charSequence, double d) {
        return setDouble2(charSequence, d);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers setFloat(CharSequence charSequence, float f) {
        return setFloat2(charSequence, f);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers setInt(CharSequence charSequence, int i) {
        return setInt2(charSequence, i);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers setLong(CharSequence charSequence, long j) {
        return setLong2(charSequence, j);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers setObject(CharSequence charSequence, Object obj) {
        return setObject2(charSequence, obj);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers setShort(CharSequence charSequence, short s) {
        return setShort2(charSequence, s);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers setTimeMillis(CharSequence charSequence, long j) {
        return setTimeMillis2(charSequence, j);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers add(CharSequence charSequence, Iterable<? extends CharSequence> iterable) {
        return add2(charSequence, iterable);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers addObject(CharSequence charSequence, Object[] objArr) {
        return addObject2(charSequence, objArr);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ boolean containsBoolean(CharSequence charSequence, boolean z) {
        return containsBoolean2(charSequence, z);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ boolean containsByte(CharSequence charSequence, byte b) {
        return containsByte2(charSequence, b);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ boolean containsChar(CharSequence charSequence, char c) {
        return containsChar2(charSequence, c);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ boolean containsDouble(CharSequence charSequence, double d) {
        return containsDouble2(charSequence, d);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ boolean containsInt(CharSequence charSequence, int i) {
        return containsInt2(charSequence, i);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ boolean containsLong(CharSequence charSequence, long j) {
        return containsLong2(charSequence, j);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ boolean containsShort(CharSequence charSequence, short s) {
        return containsShort2(charSequence, s);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ boolean containsTimeMillis(CharSequence charSequence, long j) {
        return containsTimeMillis2(charSequence, j);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ CharSequence get(CharSequence charSequence) {
        return get2(charSequence);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ CharSequence getAndRemove(CharSequence charSequence) {
        return getAndRemove2(charSequence);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Boolean getBooleanAndRemove(CharSequence charSequence) {
        return getBooleanAndRemove2(charSequence);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ byte getByteAndRemove(CharSequence charSequence, byte b) {
        return getByteAndRemove2(charSequence, b);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ char getCharAndRemove(CharSequence charSequence, char c) {
        return getCharAndRemove2(charSequence, c);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ double getDoubleAndRemove(CharSequence charSequence, double d) {
        return getDoubleAndRemove2(charSequence, d);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ float getFloatAndRemove(CharSequence charSequence, float f) {
        return getFloatAndRemove2(charSequence, f);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ int getIntAndRemove(CharSequence charSequence, int i) {
        return getIntAndRemove2(charSequence, i);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ long getLongAndRemove(CharSequence charSequence, long j) {
        return getLongAndRemove2(charSequence, j);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Short getShortAndRemove(CharSequence charSequence) {
        return getShortAndRemove2(charSequence);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ long getTimeMillisAndRemove(CharSequence charSequence, long j) {
        return getTimeMillisAndRemove2(charSequence, j);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers set(CharSequence charSequence, Iterable<? extends CharSequence> iterable) {
        return set2(charSequence, iterable);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers setObject(CharSequence charSequence, Object[] objArr) {
        return setObject2(charSequence, objArr);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers add(Headers<? extends CharSequence, ? extends CharSequence, ?> headers) {
        return add2(headers);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers addObject(CharSequence charSequence, Iterable iterable) {
        return addObject2(charSequence, (Iterable<?>) iterable);
    }

    /* JADX INFO: renamed from: get, reason: avoid collision after fix types in other method */
    public CharSequence get2(CharSequence charSequence) {
        return get0(charSequence);
    }

    /* JADX INFO: renamed from: getAndRemove, reason: avoid collision after fix types in other method */
    public CharSequence getAndRemove2(CharSequence charSequence) {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: getBooleanAndRemove, reason: avoid collision after fix types in other method */
    public boolean getBooleanAndRemove2(CharSequence charSequence, boolean z) {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: getByteAndRemove, reason: avoid collision after fix types in other method */
    public byte getByteAndRemove2(CharSequence charSequence, byte b) {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: getCharAndRemove, reason: avoid collision after fix types in other method */
    public char getCharAndRemove2(CharSequence charSequence, char c) {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: getDoubleAndRemove, reason: avoid collision after fix types in other method */
    public double getDoubleAndRemove2(CharSequence charSequence, double d) {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: getFloatAndRemove, reason: avoid collision after fix types in other method */
    public float getFloatAndRemove2(CharSequence charSequence, float f) {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: getIntAndRemove, reason: avoid collision after fix types in other method */
    public int getIntAndRemove2(CharSequence charSequence, int i) {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: getLongAndRemove, reason: avoid collision after fix types in other method */
    public long getLongAndRemove2(CharSequence charSequence, long j) {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: getShortAndRemove, reason: avoid collision after fix types in other method */
    public short getShortAndRemove2(CharSequence charSequence, short s) {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: getTimeMillisAndRemove, reason: avoid collision after fix types in other method */
    public long getTimeMillisAndRemove2(CharSequence charSequence, long j) {
        throw new UnsupportedOperationException("read only");
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers set(Headers<? extends CharSequence, ? extends CharSequence, ?> headers) {
        return set2(headers);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers setObject(CharSequence charSequence, Iterable iterable) {
        return setObject2(charSequence, (Iterable<?>) iterable);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers add(CharSequence charSequence, CharSequence[] charSequenceArr) {
        return add2(charSequence, charSequenceArr);
    }

    /* JADX INFO: renamed from: addObject, reason: avoid collision after fix types in other method */
    public Http2Headers addObject2(CharSequence charSequence, Iterable<?> iterable) {
        throw new UnsupportedOperationException("read only");
    }

    @Override // io.netty.handler.codec.http2.Http2Headers
    public Http2Headers authority(CharSequence charSequence) {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: get, reason: avoid collision after fix types in other method */
    public CharSequence get2(CharSequence charSequence, CharSequence charSequence2) {
        CharSequence charSequence3 = get2(charSequence);
        return charSequence3 != null ? charSequence3 : charSequence2;
    }

    /* JADX INFO: renamed from: getAndRemove, reason: avoid collision after fix types in other method */
    public CharSequence getAndRemove2(CharSequence charSequence, CharSequence charSequence2) {
        throw new UnsupportedOperationException("read only");
    }

    @Override // io.netty.handler.codec.http2.Http2Headers
    public Http2Headers method(CharSequence charSequence) {
        throw new UnsupportedOperationException("read only");
    }

    @Override // io.netty.handler.codec.http2.Http2Headers
    public Http2Headers path(CharSequence charSequence) {
        throw new UnsupportedOperationException("read only");
    }

    @Override // io.netty.handler.codec.http2.Http2Headers
    public Http2Headers scheme(CharSequence charSequence) {
        throw new UnsupportedOperationException("read only");
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers set(CharSequence charSequence, CharSequence[] charSequenceArr) {
        return set2(charSequence, charSequenceArr);
    }

    /* JADX INFO: renamed from: setObject, reason: avoid collision after fix types in other method */
    public Http2Headers setObject2(CharSequence charSequence, Iterable<?> iterable) {
        throw new UnsupportedOperationException("read only");
    }

    @Override // io.netty.handler.codec.http2.Http2Headers
    public Http2Headers status(CharSequence charSequence) {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: add, reason: avoid collision after fix types in other method */
    public Http2Headers add2(CharSequence charSequence, CharSequence charSequence2) {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: addObject, reason: avoid collision after fix types in other method */
    public Http2Headers addObject2(CharSequence charSequence, Object... objArr) {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: set, reason: avoid collision after fix types in other method */
    public Http2Headers set2(CharSequence charSequence, CharSequence charSequence2) {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: setObject, reason: avoid collision after fix types in other method */
    public Http2Headers setObject2(CharSequence charSequence, Object... objArr) {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: add, reason: avoid collision after fix types in other method */
    public Http2Headers add2(CharSequence charSequence, Iterable<? extends CharSequence> iterable) {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: set, reason: avoid collision after fix types in other method */
    public Http2Headers set2(CharSequence charSequence, Iterable<? extends CharSequence> iterable) {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: add, reason: avoid collision after fix types in other method */
    public Http2Headers add2(CharSequence charSequence, CharSequence... charSequenceArr) {
        throw new UnsupportedOperationException("read only");
    }

    /* JADX INFO: renamed from: set, reason: avoid collision after fix types in other method */
    public Http2Headers set2(CharSequence charSequence, CharSequence... charSequenceArr) {
        throw new UnsupportedOperationException("read only");
    }

    @Override // io.netty.handler.codec.Headers
    /* JADX INFO: renamed from: add, reason: avoid collision after fix types in other method */
    public Http2Headers add2(Headers<? extends CharSequence, ? extends CharSequence, ?> headers) {
        throw new UnsupportedOperationException("read only");
    }

    @Override // io.netty.handler.codec.Headers
    /* JADX INFO: renamed from: set, reason: avoid collision after fix types in other method */
    public Http2Headers set2(Headers<? extends CharSequence, ? extends CharSequence, ?> headers) {
        throw new UnsupportedOperationException("read only");
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ boolean getBoolean(CharSequence charSequence, boolean z) {
        return getBoolean2(charSequence, z);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Byte getByte(CharSequence charSequence) {
        return getByte2(charSequence);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Character getChar(CharSequence charSequence) {
        return getChar2(charSequence);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Double getDouble(CharSequence charSequence) {
        return getDouble2(charSequence);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Float getFloat(CharSequence charSequence) {
        return getFloat2(charSequence);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Integer getInt(CharSequence charSequence) {
        return getInt2(charSequence);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Long getLong(CharSequence charSequence) {
        return getLong2(charSequence);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ short getShort(CharSequence charSequence, short s) {
        return getShort2(charSequence, s);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Long getTimeMillis(CharSequence charSequence) {
        return getTimeMillis2(charSequence);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ boolean containsObject(CharSequence charSequence, Object obj) {
        return containsObject2(charSequence, obj);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Boolean getBoolean(CharSequence charSequence) {
        return getBoolean2(charSequence);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ byte getByte(CharSequence charSequence, byte b) {
        return getByte2(charSequence, b);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ char getChar(CharSequence charSequence, char c) {
        return getChar2(charSequence, c);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ double getDouble(CharSequence charSequence, double d) {
        return getDouble2(charSequence, d);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ float getFloat(CharSequence charSequence, float f) {
        return getFloat2(charSequence, f);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ int getInt(CharSequence charSequence, int i) {
        return getInt2(charSequence, i);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ long getLong(CharSequence charSequence, long j) {
        return getLong2(charSequence, j);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Short getShort(CharSequence charSequence) {
        return getShort2(charSequence);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ long getTimeMillis(CharSequence charSequence, long j) {
        return getTimeMillis2(charSequence, j);
    }

    /* JADX INFO: renamed from: getBoolean, reason: avoid collision after fix types in other method */
    public boolean getBoolean2(CharSequence charSequence, boolean z) {
        Boolean boolean2 = getBoolean2(charSequence);
        return boolean2 != null ? boolean2.booleanValue() : z;
    }

    /* JADX INFO: renamed from: getByte, reason: avoid collision after fix types in other method */
    public byte getByte2(CharSequence charSequence, byte b) {
        Byte byte2 = getByte2(charSequence);
        return byte2 != null ? byte2.byteValue() : b;
    }

    /* JADX INFO: renamed from: getChar, reason: avoid collision after fix types in other method */
    public char getChar2(CharSequence charSequence, char c) {
        Character char2 = getChar2(charSequence);
        return char2 != null ? char2.charValue() : c;
    }

    /* JADX INFO: renamed from: getDouble, reason: avoid collision after fix types in other method */
    public double getDouble2(CharSequence charSequence, double d) {
        Double double2 = getDouble2(charSequence);
        return double2 != null ? double2.doubleValue() : d;
    }

    /* JADX INFO: renamed from: getFloat, reason: avoid collision after fix types in other method */
    public float getFloat2(CharSequence charSequence, float f) {
        Float float2 = getFloat2(charSequence);
        return float2 != null ? float2.floatValue() : f;
    }

    /* JADX INFO: renamed from: getInt, reason: avoid collision after fix types in other method */
    public int getInt2(CharSequence charSequence, int i) {
        Integer int2 = getInt2(charSequence);
        return int2 != null ? int2.intValue() : i;
    }

    /* JADX INFO: renamed from: getLong, reason: avoid collision after fix types in other method */
    public long getLong2(CharSequence charSequence, long j) {
        Long long2 = getLong2(charSequence);
        return long2 != null ? long2.longValue() : j;
    }

    /* JADX INFO: renamed from: getShort, reason: avoid collision after fix types in other method */
    public short getShort2(CharSequence charSequence, short s) {
        Short short2 = getShort2(charSequence);
        return short2 != null ? short2.shortValue() : s;
    }

    /* JADX INFO: renamed from: getTimeMillis, reason: avoid collision after fix types in other method */
    public long getTimeMillis2(CharSequence charSequence, long j) {
        Long timeMillis2 = getTimeMillis2(charSequence);
        return timeMillis2 != null ? timeMillis2.longValue() : j;
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ boolean contains(CharSequence charSequence, CharSequence charSequence2) {
        return contains2(charSequence, charSequence2);
    }

    /* JADX INFO: renamed from: contains, reason: avoid collision after fix types in other method */
    public boolean contains2(CharSequence charSequence) {
        return get2(charSequence) != null;
    }

    /* JADX INFO: renamed from: contains, reason: avoid collision after fix types in other method */
    public boolean contains2(CharSequence charSequence, CharSequence charSequence2) {
        return contains(charSequence, charSequence2, false);
    }

    @Override // io.netty.handler.codec.http2.Http2Headers
    public boolean contains(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        int iHashCode = AsciiString.hashCode(charSequence);
        HashingStrategy<CharSequence> hashingStrategy = z ? AsciiString.CASE_INSENSITIVE_HASHER : AsciiString.CASE_SENSITIVE_HASHER;
        int iHashCode2 = hashingStrategy.hashCode(charSequence2);
        return contains(charSequence, iHashCode, charSequence2, iHashCode2, hashingStrategy, this.otherHeaders) || contains(charSequence, iHashCode, charSequence2, iHashCode2, hashingStrategy, this.pseudoHeaders);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ boolean contains(CharSequence charSequence) {
        return contains2(charSequence);
    }

    @Override // io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ List<CharSequence> getAll(CharSequence charSequence) {
        return getAll2(charSequence);
    }
}
