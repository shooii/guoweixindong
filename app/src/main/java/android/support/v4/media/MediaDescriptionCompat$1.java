package android.support.v4.media;

import android.media.MediaDescription;
import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class MediaDescriptionCompat$1 implements Parcelable$Creator<MediaDescriptionCompat> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable$Creator
    public MediaDescriptionCompat createFromParcel(Parcel parcel) {
        return MediaDescriptionCompat.fromMediaDescription(MediaDescription.CREATOR.createFromParcel(parcel));
    }

    @Override // android.os.Parcelable$Creator
    public /* bridge */ /* synthetic */ MediaDescriptionCompat[] newArray(int i) {
        return newArray(i);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable$Creator
    public MediaDescriptionCompat[] newArray(int i) {
        return new MediaDescriptionCompat[i];
    }

    @Override // android.os.Parcelable$Creator
    public /* bridge */ /* synthetic */ MediaDescriptionCompat createFromParcel(Parcel parcel) {
        return createFromParcel(parcel);
    }
}
