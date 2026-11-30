package io.netty.handler.codec.http2;

import io.netty.util.AsciiString;
import io.netty.util.internal.PlatformDependent;
import java.util.Arrays;
import java.util.List;
import okhttp3.internal.http2.Header;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
final class HpackStaticTable {
    private static final HpackStaticTable$HeaderIndex[] HEADERS_WITH_NON_EMPTY_VALUES;
    private static final int HEADERS_WITH_NON_EMPTY_VALUES_TABLE_SHIFT;
    private static final int HEADERS_WITH_NON_EMPTY_VALUES_TABLE_SIZE = 64;
    private static final HpackStaticTable$HeaderNameIndex[] HEADER_NAMES;
    private static final int HEADER_NAMES_TABLE_SHIFT;
    private static final int HEADER_NAMES_TABLE_SIZE = 512;
    static final int NOT_FOUND = -1;
    private static final List<HpackHeaderField> STATIC_TABLE;
    static final int length;

    static {
        List<HpackHeaderField> listAsList = Arrays.asList(newEmptyHeaderField(Header.TARGET_AUTHORITY_UTF8), newHeaderField(Header.TARGET_METHOD_UTF8, "GET"), newHeaderField(Header.TARGET_METHOD_UTF8, "POST"), newHeaderField(Header.TARGET_PATH_UTF8, "/"), newHeaderField(Header.TARGET_PATH_UTF8, "/index.html"), newHeaderField(Header.TARGET_SCHEME_UTF8, "http"), newHeaderField(Header.TARGET_SCHEME_UTF8, "https"), newHeaderField(Header.RESPONSE_STATUS_UTF8, "200"), newHeaderField(Header.RESPONSE_STATUS_UTF8, "204"), newHeaderField(Header.RESPONSE_STATUS_UTF8, "206"), newHeaderField(Header.RESPONSE_STATUS_UTF8, "304"), newHeaderField(Header.RESPONSE_STATUS_UTF8, "400"), newHeaderField(Header.RESPONSE_STATUS_UTF8, "404"), newHeaderField(Header.RESPONSE_STATUS_UTF8, "500"), newEmptyHeaderField("accept-charset"), newHeaderField("accept-encoding", "gzip, deflate"), newEmptyHeaderField("accept-language"), newEmptyHeaderField("accept-ranges"), newEmptyHeaderField("accept"), newEmptyHeaderField("access-control-allow-origin"), newEmptyHeaderField("age"), newEmptyHeaderField("allow"), newEmptyHeaderField("authorization"), newEmptyHeaderField("cache-control"), newEmptyHeaderField("content-disposition"), newEmptyHeaderField("content-encoding"), newEmptyHeaderField("content-language"), newEmptyHeaderField("content-length"), newEmptyHeaderField("content-location"), newEmptyHeaderField("content-range"), newEmptyHeaderField("content-type"), newEmptyHeaderField("cookie"), newEmptyHeaderField("date"), newEmptyHeaderField("etag"), newEmptyHeaderField("expect"), newEmptyHeaderField("expires"), newEmptyHeaderField("from"), newEmptyHeaderField("host"), newEmptyHeaderField("if-match"), newEmptyHeaderField("if-modified-since"), newEmptyHeaderField("if-none-match"), newEmptyHeaderField("if-range"), newEmptyHeaderField("if-unmodified-since"), newEmptyHeaderField("last-modified"), newEmptyHeaderField("link"), newEmptyHeaderField("location"), newEmptyHeaderField("max-forwards"), newEmptyHeaderField("proxy-authenticate"), newEmptyHeaderField("proxy-authorization"), newEmptyHeaderField("range"), newEmptyHeaderField("referer"), newEmptyHeaderField("refresh"), newEmptyHeaderField("retry-after"), newEmptyHeaderField("server"), newEmptyHeaderField("set-cookie"), newEmptyHeaderField("strict-transport-security"), newEmptyHeaderField("transfer-encoding"), newEmptyHeaderField("user-agent"), newEmptyHeaderField("vary"), newEmptyHeaderField("via"), newEmptyHeaderField("www-authenticate"));
        STATIC_TABLE = listAsList;
        HEADER_NAMES_TABLE_SHIFT = PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? 22 : 18;
        HEADER_NAMES = new HpackStaticTable$HeaderNameIndex[HEADER_NAMES_TABLE_SIZE];
        int size = listAsList.size();
        while (true) {
            boolean z = false;
            if (size <= 0) {
                HEADERS_WITH_NON_EMPTY_VALUES_TABLE_SHIFT = PlatformDependent.BIG_ENDIAN_NATIVE_ORDER ? 0 : 6;
                HEADERS_WITH_NON_EMPTY_VALUES = new HpackStaticTable$HeaderIndex[64];
                for (int size2 = STATIC_TABLE.size(); size2 > 0; size2--) {
                    HpackHeaderField entry = getEntry(size2);
                    if (entry.value.length() > 0) {
                        int iHeaderBucket = headerBucket(entry.value);
                        HpackStaticTable$HeaderIndex[] hpackStaticTable$HeaderIndexArr = HEADERS_WITH_NON_EMPTY_VALUES;
                        HpackStaticTable$HeaderIndex hpackStaticTable$HeaderIndex = hpackStaticTable$HeaderIndexArr[iHeaderBucket];
                        if (hpackStaticTable$HeaderIndex != null) {
                            StringBuilder sb = new StringBuilder("Hash bucket collision between ");
                            sb.append((Object) hpackStaticTable$HeaderIndex.value);
                            CharSequence charSequence = entry.value;
                            sb.append(" and ");
                            sb.append((Object) charSequence);
                            throw new IllegalStateException(sb.toString());
                        }
                        hpackStaticTable$HeaderIndexArr[iHeaderBucket] = new HpackStaticTable$HeaderIndex(entry.name, entry.value, size2);
                    }
                }
                length = STATIC_TABLE.size();
                return;
            }
            HpackHeaderField entry2 = getEntry(size);
            int iHeaderNameBucket = headerNameBucket(entry2.name);
            HpackStaticTable$HeaderNameIndex[] hpackStaticTable$HeaderNameIndexArr = HEADER_NAMES;
            HpackStaticTable$HeaderNameIndex hpackStaticTable$HeaderNameIndex = hpackStaticTable$HeaderNameIndexArr[iHeaderNameBucket];
            if (hpackStaticTable$HeaderNameIndex != null && !HpackUtil.equalsVariableTime(hpackStaticTable$HeaderNameIndex.name, entry2.name)) {
                StringBuilder sb2 = new StringBuilder("Hash bucket collision between ");
                sb2.append((Object) hpackStaticTable$HeaderNameIndex.name);
                CharSequence charSequence2 = entry2.name;
                sb2.append(" and ");
                sb2.append((Object) charSequence2);
                throw new IllegalStateException(sb2.toString());
            }
            CharSequence charSequence3 = entry2.name;
            if (entry2.value.length() == 0) {
                z = true;
            }
            hpackStaticTable$HeaderNameIndexArr[iHeaderNameBucket] = new HpackStaticTable$HeaderNameIndex(charSequence3, size, z);
            size--;
        }
    }

    private HpackStaticTable() {
    }

    private static int bucket(CharSequence charSequence, int i, int i2) {
        return (AsciiString.hashCode(charSequence) >> i) & i2;
    }

    private static HpackStaticTable$HeaderNameIndex getEntry(CharSequence charSequence) {
        HpackStaticTable$HeaderNameIndex hpackStaticTable$HeaderNameIndex = HEADER_NAMES[headerNameBucket(charSequence)];
        if (hpackStaticTable$HeaderNameIndex != null && HpackUtil.equalsVariableTime(hpackStaticTable$HeaderNameIndex.name, charSequence)) {
            return hpackStaticTable$HeaderNameIndex;
        }
        return null;
    }

    public static int getIndex(CharSequence charSequence) {
        HpackStaticTable$HeaderNameIndex entry = getEntry(charSequence);
        if (entry == null) {
            return -1;
        }
        return entry.index;
    }

    public static int getIndexInsensitive(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence2.length() == 0) {
            HpackStaticTable$HeaderNameIndex entry = getEntry(charSequence);
            if (entry == null || !entry.emptyValue) {
                return -1;
            }
            return entry.index;
        }
        HpackStaticTable$HeaderIndex hpackStaticTable$HeaderIndex = HEADERS_WITH_NON_EMPTY_VALUES[headerBucket(charSequence2)];
        if (hpackStaticTable$HeaderIndex != null && HpackUtil.equalsVariableTime(hpackStaticTable$HeaderIndex.name, charSequence) && HpackUtil.equalsVariableTime(hpackStaticTable$HeaderIndex.value, charSequence2)) {
            return hpackStaticTable$HeaderIndex.index;
        }
        return -1;
    }

    private static int headerBucket(CharSequence charSequence) {
        return bucket(charSequence, HEADERS_WITH_NON_EMPTY_VALUES_TABLE_SHIFT, 63);
    }

    private static int headerNameBucket(CharSequence charSequence) {
        return bucket(charSequence, HEADER_NAMES_TABLE_SHIFT, 511);
    }

    private static HpackHeaderField newEmptyHeaderField(String str) {
        return new HpackHeaderField(AsciiString.cached(str), AsciiString.EMPTY_STRING);
    }

    private static HpackHeaderField newHeaderField(String str, String str2) {
        return new HpackHeaderField(AsciiString.cached(str), AsciiString.cached(str2));
    }

    public static HpackHeaderField getEntry(int i) {
        return STATIC_TABLE.get(i - 1);
    }
}
