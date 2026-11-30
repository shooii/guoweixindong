package android.support.v4.media;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class MediaDescriptionCompat$Builder {
    private CharSequence mDescription;
    private Bundle mExtras;
    private Bitmap mIcon;
    private Uri mIconUri;
    private String mMediaId;
    private Uri mMediaUri;
    private CharSequence mSubtitle;
    private CharSequence mTitle;

    public MediaDescriptionCompat build() {
        return new MediaDescriptionCompat(this.mMediaId, this.mTitle, this.mSubtitle, this.mDescription, this.mIcon, this.mIconUri, this.mExtras, this.mMediaUri);
    }

    public MediaDescriptionCompat$Builder setDescription(CharSequence charSequence) {
        this.mDescription = charSequence;
        return this;
    }

    public MediaDescriptionCompat$Builder setExtras(Bundle bundle) {
        this.mExtras = bundle;
        return this;
    }

    public MediaDescriptionCompat$Builder setIconBitmap(Bitmap bitmap) {
        this.mIcon = bitmap;
        return this;
    }

    public MediaDescriptionCompat$Builder setIconUri(Uri uri) {
        this.mIconUri = uri;
        return this;
    }

    public MediaDescriptionCompat$Builder setMediaId(String str) {
        this.mMediaId = str;
        return this;
    }

    public MediaDescriptionCompat$Builder setMediaUri(Uri uri) {
        this.mMediaUri = uri;
        return this;
    }

    public MediaDescriptionCompat$Builder setSubtitle(CharSequence charSequence) {
        this.mSubtitle = charSequence;
        return this;
    }

    public MediaDescriptionCompat$Builder setTitle(CharSequence charSequence) {
        this.mTitle = charSequence;
        return this;
    }
}
