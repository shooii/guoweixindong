package com.huawei.hms.common.internal.safeparcel;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class SafeParcelReader$ParseException extends RuntimeException {
    public SafeParcelReader$ParseException(String str, Parcel parcel) {
        StringBuffer stringBuffer = new StringBuffer(String.valueOf(str).length() + 41);
        stringBuffer.append(str);
        stringBuffer.append(" Parcel: pos=");
        stringBuffer.append(parcel.dataPosition());
        stringBuffer.append(" size=");
        stringBuffer.append(parcel.dataSize());
        super(stringBuffer.toString());
    }
}
