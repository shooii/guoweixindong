package com.google.gson;

import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.stream.JsonReader;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final enum ToNumberPolicy$2 extends ToNumberPolicy {
    public ToNumberPolicy$2(String str, int i) {
        super(str, i, null);
    }

    @Override // com.google.gson.ToNumberStrategy
    public Number readNumber(JsonReader jsonReader) throws IOException {
        return new LazilyParsedNumber(jsonReader.nextString());
    }
}
