package com.google.gson.internal.bind;

import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class DefaultDateTypeAdapter$DateType$1 extends DefaultDateTypeAdapter$DateType<Date> {
    public DefaultDateTypeAdapter$DateType$1(Class cls) {
        super(cls);
    }

    @Override // com.google.gson.internal.bind.DefaultDateTypeAdapter$DateType
    public Date deserialize(Date date) {
        return date;
    }
}
