package com.google.gson.internal.bind;

import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import defpackage.w45;
import java.io.IOException;
import java.util.BitSet;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TypeAdapters$2 extends TypeAdapter<BitSet> {
    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: read, reason: avoid collision after fix types in other method */
    public BitSet read2(JsonReader jsonReader) throws IOException {
        BitSet bitSet = new BitSet();
        jsonReader.beginArray();
        JsonToken jsonTokenPeek = jsonReader.peek();
        int i = 0;
        while (jsonTokenPeek != JsonToken.END_ARRAY) {
            int i2 = TypeAdapters$33.$SwitchMap$com$google$gson$stream$JsonToken[jsonTokenPeek.ordinal()];
            boolean zNextBoolean = true;
            if (i2 == 1 || i2 == 2) {
                int iNextInt = jsonReader.nextInt();
                if (iNextInt == 0) {
                    zNextBoolean = false;
                } else if (iNextInt != 1) {
                    w45.a("Invalid bitset value ", iNextInt, ", expected 0 or 1; at path ", jsonReader.getPreviousPath());
                    return null;
                }
            } else {
                if (i2 != 3) {
                    StringBuilder sb = new StringBuilder("Invalid bitset value type: ");
                    sb.append(jsonTokenPeek);
                    String path = jsonReader.getPath();
                    sb.append("; at path ");
                    sb.append(path);
                    throw new JsonSyntaxException(sb.toString());
                }
                zNextBoolean = jsonReader.nextBoolean();
            }
            if (zNextBoolean) {
                bitSet.set(i);
            }
            i++;
            jsonTokenPeek = jsonReader.peek();
        }
        jsonReader.endArray();
        return bitSet;
    }

    /* JADX INFO: renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(JsonWriter jsonWriter, BitSet bitSet) throws IOException {
        jsonWriter.beginArray();
        int length = bitSet.length();
        for (int i = 0; i < length; i++) {
            jsonWriter.value(bitSet.get(i) ? 1L : 0L);
        }
        jsonWriter.endArray();
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(JsonWriter jsonWriter, BitSet bitSet) throws IOException {
        write2(jsonWriter, bitSet);
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ BitSet read(JsonReader jsonReader) throws IOException {
        return read2(jsonReader);
    }
}
