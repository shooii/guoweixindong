package com.google.gson.internal.bind;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.JsonReaderInternalAccess;
import com.google.gson.internal.ObjectConstructor;
import com.google.gson.internal.Streams;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import defpackage.mj5;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class MapTypeAdapterFactory$Adapter<K, V> extends TypeAdapter<Map<K, V>> {
    private final ObjectConstructor<? extends Map<K, V>> constructor;
    private final TypeAdapter<K> keyTypeAdapter;
    final /* synthetic */ MapTypeAdapterFactory this$0;
    private final TypeAdapter<V> valueTypeAdapter;

    public MapTypeAdapterFactory$Adapter(MapTypeAdapterFactory mapTypeAdapterFactory, TypeAdapter<K> typeAdapter, TypeAdapter<V> typeAdapter2, ObjectConstructor<? extends Map<K, V>> objectConstructor) {
        this.this$0 = mapTypeAdapterFactory;
        this.keyTypeAdapter = typeAdapter;
        this.valueTypeAdapter = typeAdapter2;
        this.constructor = objectConstructor;
    }

    private String keyToString(JsonElement jsonElement) {
        if (!jsonElement.isJsonPrimitive()) {
            if (jsonElement.isJsonNull()) {
                return "null";
            }
            mj5.a();
            return null;
        }
        JsonPrimitive asJsonPrimitive = jsonElement.getAsJsonPrimitive();
        if (asJsonPrimitive.isNumber()) {
            return String.valueOf(asJsonPrimitive.getAsNumber());
        }
        if (asJsonPrimitive.isBoolean()) {
            return Boolean.toString(asJsonPrimitive.getAsBoolean());
        }
        if (asJsonPrimitive.isString()) {
            return asJsonPrimitive.getAsString();
        }
        mj5.a();
        return null;
    }

    @Override // com.google.gson.TypeAdapter
    public Map<K, V> read(JsonReader jsonReader) throws IOException {
        JsonToken jsonTokenPeek = jsonReader.peek();
        if (jsonTokenPeek == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        Map<K, V> mapConstruct = this.constructor.construct();
        if (jsonTokenPeek != JsonToken.BEGIN_ARRAY) {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                JsonReaderInternalAccess.INSTANCE.promoteNameToValue(jsonReader);
                K k = this.keyTypeAdapter.read(jsonReader);
                if (mapConstruct.put(k, this.valueTypeAdapter.read(jsonReader)) != null) {
                    throw new JsonSyntaxException("duplicate key: " + k);
                }
            }
            jsonReader.endObject();
            return mapConstruct;
        }
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            jsonReader.beginArray();
            K k2 = this.keyTypeAdapter.read(jsonReader);
            if (mapConstruct.put(k2, this.valueTypeAdapter.read(jsonReader)) != null) {
                throw new JsonSyntaxException("duplicate key: " + k2);
            }
            jsonReader.endArray();
        }
        jsonReader.endArray();
        return mapConstruct;
    }

    public void write(JsonWriter jsonWriter, Map<K, V> map) throws IOException {
        if (map == null) {
            jsonWriter.nullValue();
            return;
        }
        if (!this.this$0.complexMapKeySerialization) {
            jsonWriter.beginObject();
            for (Map$Entry<K, V> map$Entry : map.entrySet()) {
                jsonWriter.name(String.valueOf(map$Entry.getKey()));
                this.valueTypeAdapter.write(jsonWriter, map$Entry.getValue());
            }
            jsonWriter.endObject();
            return;
        }
        ArrayList arrayList = new ArrayList(map.size());
        ArrayList arrayList2 = new ArrayList(map.size());
        int i = 0;
        boolean z = false;
        for (Map$Entry<K, V> map$Entry2 : map.entrySet()) {
            JsonElement jsonTree = this.keyTypeAdapter.toJsonTree(map$Entry2.getKey());
            arrayList.add(jsonTree);
            arrayList2.add(map$Entry2.getValue());
            z |= jsonTree.isJsonArray() || jsonTree.isJsonObject();
        }
        if (!z) {
            jsonWriter.beginObject();
            int size = arrayList.size();
            while (i < size) {
                jsonWriter.name(keyToString((JsonElement) arrayList.get(i)));
                this.valueTypeAdapter.write(jsonWriter, (V) arrayList2.get(i));
                i++;
            }
            jsonWriter.endObject();
            return;
        }
        jsonWriter.beginArray();
        int size2 = arrayList.size();
        while (i < size2) {
            jsonWriter.beginArray();
            Streams.write((JsonElement) arrayList.get(i), jsonWriter);
            this.valueTypeAdapter.write(jsonWriter, (V) arrayList2.get(i));
            jsonWriter.endArray();
            i++;
        }
        jsonWriter.endArray();
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ Object read(JsonReader jsonReader) throws IOException {
        return read(jsonReader);
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(JsonWriter jsonWriter, Object obj) throws IOException {
        write(jsonWriter, (Map) obj);
    }
}
