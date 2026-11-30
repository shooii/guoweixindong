package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.ToNumberStrategy;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ObjectTypeAdapter$1 implements TypeAdapterFactory {
    final /* synthetic */ ToNumberStrategy val$toNumberStrategy;

    public ObjectTypeAdapter$1(ToNumberStrategy toNumberStrategy) {
        this.val$toNumberStrategy = toNumberStrategy;
    }

    @Override // com.google.gson.TypeAdapterFactory
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
        if (typeToken.getRawType() == Object.class) {
            return new ObjectTypeAdapter(gson, this.val$toNumberStrategy, null);
        }
        return null;
    }
}
