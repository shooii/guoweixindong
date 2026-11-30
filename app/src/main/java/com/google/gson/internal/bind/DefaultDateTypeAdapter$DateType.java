package com.google.gson.internal.bind;

import com.google.gson.TypeAdapterFactory;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class DefaultDateTypeAdapter$DateType<T extends Date> {
    public static final DefaultDateTypeAdapter$DateType<Date> DATE = new DefaultDateTypeAdapter$DateType$1(Date.class);
    private final Class<T> dateClass;

    public DefaultDateTypeAdapter$DateType(Class<T> cls) {
        this.dateClass = cls;
    }

    private TypeAdapterFactory createFactory(DefaultDateTypeAdapter<T> defaultDateTypeAdapter) {
        return TypeAdapters.newFactory(this.dateClass, defaultDateTypeAdapter);
    }

    public final TypeAdapterFactory createAdapterFactory(String str) {
        return createFactory(new DefaultDateTypeAdapter<>(this, str, (DefaultDateTypeAdapter$1) null));
    }

    public abstract T deserialize(Date date);

    public final TypeAdapterFactory createAdapterFactory(int i, int i2) {
        return createFactory(new DefaultDateTypeAdapter<>(this, i, i2, null));
    }
}
