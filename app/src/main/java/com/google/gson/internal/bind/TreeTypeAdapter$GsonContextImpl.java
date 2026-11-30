package com.google.gson.internal.bind;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class TreeTypeAdapter$GsonContextImpl implements JsonSerializationContext, JsonDeserializationContext {
    final /* synthetic */ TreeTypeAdapter this$0;

    private TreeTypeAdapter$GsonContextImpl(TreeTypeAdapter treeTypeAdapter) {
        this.this$0 = treeTypeAdapter;
    }

    @Override // com.google.gson.JsonDeserializationContext
    public <R> R deserialize(JsonElement jsonElement, Type type) throws JsonParseException {
        return (R) this.this$0.gson.fromJson(jsonElement, type);
    }

    @Override // com.google.gson.JsonSerializationContext
    public JsonElement serialize(Object obj) {
        return this.this$0.gson.toJsonTree(obj);
    }

    public /* synthetic */ TreeTypeAdapter$GsonContextImpl(TreeTypeAdapter treeTypeAdapter, TreeTypeAdapter$1 treeTypeAdapter$1) {
        this(treeTypeAdapter);
    }

    @Override // com.google.gson.JsonSerializationContext
    public JsonElement serialize(Object obj, Type type) {
        return this.this$0.gson.toJsonTree(obj, type);
    }
}
