package io.netty.handler.codec.http2;

import defpackage.b;
import io.netty.util.collection.CharObjectHashMap;
import io.netty.util.internal.ObjectUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Http2Settings extends CharObjectHashMap<Long> {
    private static final int DEFAULT_CAPACITY = 13;
    private static final Long FALSE = 0L;
    private static final Long TRUE = 1L;

    public Http2Settings() {
        this(13);
    }

    public static Http2Settings defaultSettings() {
        return new Http2Settings().maxHeaderListSize(Http2CodecUtil.DEFAULT_HEADER_LIST_SIZE);
    }

    private static void verifyStandardSetting(int i, Long l) {
        ObjectUtil.checkNotNull(l, "value");
        switch (i) {
            case 1:
                if (l.longValue() < 0 || l.longValue() > 4294967295L) {
                    b.a("Setting HEADER_TABLE_SIZE is invalid: ", l);
                }
                break;
            case 2:
                if (l.longValue() != 0 && l.longValue() != 1) {
                    b.a("Setting ENABLE_PUSH is invalid: ", l);
                    break;
                }
                break;
            case 3:
                if (l.longValue() < 0 || l.longValue() > 4294967295L) {
                    b.a("Setting MAX_CONCURRENT_STREAMS is invalid: ", l);
                }
                break;
            case 4:
                if (l.longValue() < 0 || l.longValue() > 2147483647L) {
                    b.a("Setting INITIAL_WINDOW_SIZE is invalid: ", l);
                }
                break;
            case 5:
                if (!Http2CodecUtil.isMaxFrameSizeValid(l.intValue())) {
                    b.a("Setting MAX_FRAME_SIZE is invalid: ", l);
                    break;
                }
                break;
            case 6:
                if (l.longValue() < 0 || l.longValue() > 4294967295L) {
                    b.a("Setting MAX_HEADER_LIST_SIZE is invalid: ", l);
                }
                break;
        }
    }

    public Http2Settings copyFrom(Http2Settings http2Settings) {
        clear();
        putAll(http2Settings);
        return this;
    }

    public Integer getIntValue(char c) {
        Long l = get(c);
        if (l == null) {
            return null;
        }
        return Integer.valueOf(l.intValue());
    }

    public Http2Settings headerTableSize(long j) {
        put((char) 1, Long.valueOf(j));
        return this;
    }

    public Http2Settings initialWindowSize(int i) {
        put((char) 4, Long.valueOf(i));
        return this;
    }

    @Override // io.netty.util.collection.CharObjectHashMap
    public String keyToString(char c) {
        switch (c) {
            case 1:
                return "HEADER_TABLE_SIZE";
            case 2:
                return "ENABLE_PUSH";
            case 3:
                return "MAX_CONCURRENT_STREAMS";
            case 4:
                return "INITIAL_WINDOW_SIZE";
            case 5:
                return "MAX_FRAME_SIZE";
            case 6:
                return "MAX_HEADER_LIST_SIZE";
            default:
                return super.keyToString(c);
        }
    }

    public Http2Settings maxConcurrentStreams(long j) {
        put((char) 3, Long.valueOf(j));
        return this;
    }

    public Http2Settings maxFrameSize(int i) {
        put((char) 5, Long.valueOf(i));
        return this;
    }

    public Http2Settings maxHeaderListSize(long j) {
        put((char) 6, Long.valueOf(j));
        return this;
    }

    public Boolean pushEnabled() {
        Long l = get((char) 2);
        if (l == null) {
            return null;
        }
        return Boolean.valueOf(TRUE.equals(l));
    }

    public Long put(char c, Long l) {
        verifyStandardSetting(c, l);
        return (Long) super.put(c, l);
    }

    public Http2Settings(int i, float f) {
        super(i, f);
    }

    public Http2Settings(int i) {
        super(i);
    }

    public Long headerTableSize() {
        return get((char) 1);
    }

    public Long maxConcurrentStreams() {
        return get((char) 3);
    }

    public Long maxHeaderListSize() {
        return get((char) 6);
    }

    public Integer initialWindowSize() {
        return getIntValue((char) 4);
    }

    public Integer maxFrameSize() {
        return getIntValue((char) 5);
    }

    @Override // io.netty.util.collection.CharObjectHashMap, io.netty.util.collection.CharObjectMap
    public /* bridge */ /* synthetic */ Object put(char c, Object obj) {
        return put(c, (Long) obj);
    }

    public Http2Settings pushEnabled(boolean z) {
        put((char) 2, z ? TRUE : FALSE);
        return this;
    }
}
