package com.google.gson.internal.bind;

import com.google.gson.JsonIOException;
import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.reflect.ReflectionHelper;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ReflectiveTypeAdapterFactory$2 extends ReflectiveTypeAdapterFactory$BoundField {
    final /* synthetic */ ReflectiveTypeAdapterFactory this$0;
    final /* synthetic */ Method val$accessor;
    final /* synthetic */ boolean val$blockInaccessible;
    final /* synthetic */ boolean val$isPrimitive;
    final /* synthetic */ boolean val$isStaticFinalField;
    final /* synthetic */ TypeAdapter val$typeAdapter;
    final /* synthetic */ TypeAdapter val$writeTypeAdapter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReflectiveTypeAdapterFactory$2(ReflectiveTypeAdapterFactory reflectiveTypeAdapterFactory, String str, Field field, boolean z, Method method, TypeAdapter typeAdapter, TypeAdapter typeAdapter2, boolean z2, boolean z3) {
        super(str, field);
        this.this$0 = reflectiveTypeAdapterFactory;
        this.val$blockInaccessible = z;
        this.val$accessor = method;
        this.val$writeTypeAdapter = typeAdapter;
        this.val$typeAdapter = typeAdapter2;
        this.val$isPrimitive = z2;
        this.val$isStaticFinalField = z3;
    }

    @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$BoundField
    public void readIntoArray(JsonReader jsonReader, int i, Object[] objArr) throws JsonParseException, IOException {
        Object obj = this.val$typeAdapter.read(jsonReader);
        if (obj != null || !this.val$isPrimitive) {
            objArr[i] = obj;
            return;
        }
        throw new JsonParseException("null is not allowed as value for record component '" + this.fieldName + "' of primitive type; at path " + jsonReader.getPath());
    }

    @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$BoundField
    public void readIntoField(JsonReader jsonReader, Object obj) throws IllegalAccessException, IOException {
        Object obj2 = this.val$typeAdapter.read(jsonReader);
        if (obj2 == null && this.val$isPrimitive) {
            return;
        }
        if (this.val$blockInaccessible) {
            ReflectiveTypeAdapterFactory.access$000(obj, this.field);
        } else if (this.val$isStaticFinalField) {
            throw new JsonIOException("Cannot set value of 'static final' " + ReflectionHelper.getAccessibleObjectDescription(this.field, false));
        }
        this.field.set(obj, obj2);
    }

    @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$BoundField
    public void write(JsonWriter jsonWriter, Object obj) throws IllegalAccessException, IOException {
        Object objInvoke;
        if (this.val$blockInaccessible) {
            Method method = this.val$accessor;
            if (method == null) {
                ReflectiveTypeAdapterFactory.access$000(obj, this.field);
            } else {
                ReflectiveTypeAdapterFactory.access$000(obj, method);
            }
        }
        Method method2 = this.val$accessor;
        if (method2 != null) {
            try {
                objInvoke = method2.invoke(obj, null);
            } catch (InvocationTargetException e) {
                throw new JsonIOException("Accessor " + ReflectionHelper.getAccessibleObjectDescription(this.val$accessor, false) + " threw exception", e.getCause());
            }
        } else {
            objInvoke = this.field.get(obj);
        }
        if (objInvoke == obj) {
            return;
        }
        jsonWriter.name(this.serializedName);
        this.val$writeTypeAdapter.write(jsonWriter, objInvoke);
    }
}
