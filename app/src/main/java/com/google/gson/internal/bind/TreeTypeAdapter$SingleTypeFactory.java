package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonSerializer;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class TreeTypeAdapter$SingleTypeFactory implements TypeAdapterFactory {
    private final JsonDeserializer<?> deserializer;
    private final TypeToken<?> exactType;
    private final Class<?> hierarchyType;
    private final boolean matchRawType;
    private final JsonSerializer<?> serializer;

    public TreeTypeAdapter$SingleTypeFactory(Object obj, TypeToken<?> typeToken, boolean z, Class<?> cls) {
        JsonSerializer<?> jsonSerializer = obj instanceof JsonSerializer ? (JsonSerializer) obj : null;
        this.serializer = jsonSerializer;
        JsonDeserializer<?> jsonDeserializer = obj instanceof JsonDeserializer ? (JsonDeserializer) obj : null;
        this.deserializer = jsonDeserializer;
        if (jsonSerializer == null && jsonDeserializer == null) {
            Objects.requireNonNull(obj);
            s84.a("Type adapter ", obj.getClass().getName(), " must implement JsonSerializer or JsonDeserializer");
            throw null;
        }
        this.exactType = typeToken;
        this.matchRawType = z;
        this.hierarchyType = cls;
    }

    @Override // com.google.gson.TypeAdapterFactory
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
        boolean zIsAssignableFrom;
        TypeToken<?> typeToken2 = this.exactType;
        if (typeToken2 != null) {
            zIsAssignableFrom = typeToken2.equals(typeToken) || (this.matchRawType && this.exactType.getType() == typeToken.getRawType());
        } else {
            zIsAssignableFrom = this.hierarchyType.isAssignableFrom(typeToken.getRawType());
        }
        if (zIsAssignableFrom) {
            return new TreeTypeAdapter(this.serializer, this.deserializer, gson, typeToken, this);
        }
        return null;
    }
}
