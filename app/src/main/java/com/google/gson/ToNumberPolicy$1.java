package com.google.gson;

import com.google.gson.stream.JsonReader;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final enum ToNumberPolicy$1 extends ToNumberPolicy {
    public ToNumberPolicy$1(String str, int i) {
        super(str, i, null);
    }

    @Override // com.google.gson.ToNumberStrategy
    public Double readNumber(JsonReader jsonReader) throws IOException {
        return Double.valueOf(jsonReader.nextDouble());
    }

    @Override // com.google.gson.ToNumberStrategy
    public /* bridge */ /* synthetic */ Number readNumber(JsonReader jsonReader) throws IOException {
        return readNumber(jsonReader);
    }
}
