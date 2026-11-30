package com.amap.api.maps2d.model;

import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable$Creator;
import com.amap.api.mapcore2d.cm;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class TextOptionsCreator implements Parcelable$Creator<TextOptions> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable$Creator
    public TextOptions createFromParcel(Parcel parcel) {
        TextOptions textOptions = new TextOptions();
        Bundle bundle = parcel.readBundle();
        textOptions.position(new LatLng(bundle.getDouble("lat"), bundle.getDouble("lng")));
        textOptions.text(parcel.readString());
        textOptions.typeface(Typeface.defaultFromStyle(parcel.readInt()));
        textOptions.rotate(parcel.readFloat());
        textOptions.align(parcel.readInt(), parcel.readInt());
        textOptions.backgroundColor(parcel.readInt());
        textOptions.fontColor(parcel.readInt());
        textOptions.fontSize(parcel.readInt());
        textOptions.zIndex(parcel.readInt());
        textOptions.visible(parcel.readByte() == 1);
        try {
            Parcelable parcelable = parcel.readBundle().getParcelable("obj");
            if (parcelable == null) {
                return textOptions;
            }
            textOptions.setObject(parcelable);
            return textOptions;
        } catch (Throwable th) {
            cm.a(th, "TextOptionsCreator", "createFromParcel");
            return textOptions;
        }
    }

    @Override // android.os.Parcelable$Creator
    public /* bridge */ /* synthetic */ TextOptions[] newArray(int i) {
        return newArray(i);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable$Creator
    public TextOptions[] newArray(int i) {
        return new TextOptions[i];
    }

    @Override // android.os.Parcelable$Creator
    public /* bridge */ /* synthetic */ TextOptions createFromParcel(Parcel parcel) {
        return createFromParcel(parcel);
    }
}
