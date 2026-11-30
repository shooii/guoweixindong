package com.google.gson.internal.sql;

import com.google.gson.internal.bind.DefaultDateTypeAdapter$DateType;
import java.sql.Timestamp;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class SqlTypesSupport$2 extends DefaultDateTypeAdapter$DateType<Timestamp> {
    public SqlTypesSupport$2(Class cls) {
        super(cls);
    }

    @Override // com.google.gson.internal.bind.DefaultDateTypeAdapter$DateType
    public Timestamp deserialize(Date date) {
        return new Timestamp(date.getTime());
    }

    @Override // com.google.gson.internal.bind.DefaultDateTypeAdapter$DateType
    public /* bridge */ /* synthetic */ Date deserialize(Date date) {
        return deserialize(date);
    }
}
