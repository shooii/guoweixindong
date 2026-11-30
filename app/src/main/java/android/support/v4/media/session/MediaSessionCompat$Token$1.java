package android.support.v4.media.session;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class MediaSessionCompat$Token$1 implements Parcelable$Creator<MediaSessionCompat$Token> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable$Creator
    public MediaSessionCompat$Token createFromParcel(Parcel parcel) {
        return new MediaSessionCompat$Token(parcel.readParcelable(null));
    }

    @Override // android.os.Parcelable$Creator
    public /* bridge */ /* synthetic */ MediaSessionCompat$Token[] newArray(int i) {
        return newArray(i);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable$Creator
    public MediaSessionCompat$Token[] newArray(int i) {
        return new MediaSessionCompat$Token[i];
    }

    @Override // android.os.Parcelable$Creator
    public /* bridge */ /* synthetic */ MediaSessionCompat$Token createFromParcel(Parcel parcel) {
        return createFromParcel(parcel);
    }
}
