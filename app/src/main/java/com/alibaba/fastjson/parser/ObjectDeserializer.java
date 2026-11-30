package com.alibaba.fastjson.parser;

import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface ObjectDeserializer {
    @Deprecated
    <T> T deserialze(DefaultJSONParser defaultJSONParser, Type type, Object obj);

    @Deprecated
    default int getFastMatchToken() {
        return 0;
    }
}
