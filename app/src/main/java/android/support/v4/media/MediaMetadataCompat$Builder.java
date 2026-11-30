package android.support.v4.media;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat;
import defpackage.nd;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class MediaMetadataCompat$Builder {
    private final Bundle mBundle;

    public MediaMetadataCompat$Builder(MediaMetadataCompat mediaMetadataCompat, int i) {
        this(mediaMetadataCompat);
        for (String str : this.mBundle.keySet()) {
            Object obj = this.mBundle.get(str);
            if (obj instanceof Bitmap) {
                Bitmap bitmap = (Bitmap) obj;
                if (bitmap.getHeight() > i || bitmap.getWidth() > i) {
                    putBitmap(str, scaleBitmap(bitmap, i));
                }
            }
        }
    }

    private Bitmap scaleBitmap(Bitmap bitmap, int i) {
        float f = i;
        float fMin = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
        return Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * fMin), (int) (bitmap.getHeight() * fMin), true);
    }

    public MediaMetadataCompat build() {
        return new MediaMetadataCompat(this.mBundle);
    }

    public MediaMetadataCompat$Builder putBitmap(String str, Bitmap bitmap) {
        nd ndVar = MediaMetadataCompat.METADATA_KEYS_TYPE;
        if (!ndVar.containsKey(str) || ((Integer) ndVar.get(str)).intValue() == 2) {
            this.mBundle.putParcelable(str, bitmap);
            return this;
        }
        tk5.a("The ", str, " key cannot be used to put a Bitmap");
        return null;
    }

    public MediaMetadataCompat$Builder putLong(String str, long j) {
        nd ndVar = MediaMetadataCompat.METADATA_KEYS_TYPE;
        if (!ndVar.containsKey(str) || ((Integer) ndVar.get(str)).intValue() == 0) {
            this.mBundle.putLong(str, j);
            return this;
        }
        tk5.a("The ", str, " key cannot be used to put a long");
        return null;
    }

    public MediaMetadataCompat$Builder putRating(String str, RatingCompat ratingCompat) {
        nd ndVar = MediaMetadataCompat.METADATA_KEYS_TYPE;
        if (!ndVar.containsKey(str) || ((Integer) ndVar.get(str)).intValue() == 3) {
            this.mBundle.putParcelable(str, (Parcelable) ratingCompat.getRating());
            return this;
        }
        tk5.a("The ", str, " key cannot be used to put a Rating");
        return null;
    }

    public MediaMetadataCompat$Builder putString(String str, String str2) {
        nd ndVar = MediaMetadataCompat.METADATA_KEYS_TYPE;
        if (!ndVar.containsKey(str) || ((Integer) ndVar.get(str)).intValue() == 1) {
            this.mBundle.putCharSequence(str, str2);
            return this;
        }
        tk5.a("The ", str, " key cannot be used to put a String");
        return null;
    }

    public MediaMetadataCompat$Builder putText(String str, CharSequence charSequence) {
        nd ndVar = MediaMetadataCompat.METADATA_KEYS_TYPE;
        if (!ndVar.containsKey(str) || ((Integer) ndVar.get(str)).intValue() == 1) {
            this.mBundle.putCharSequence(str, charSequence);
            return this;
        }
        tk5.a("The ", str, " key cannot be used to put a CharSequence");
        return null;
    }

    public MediaMetadataCompat$Builder(MediaMetadataCompat mediaMetadataCompat) {
        Bundle bundle = new Bundle(mediaMetadataCompat.mBundle);
        this.mBundle = bundle;
        MediaSessionCompat.ensureClassLoader(bundle);
    }

    public MediaMetadataCompat$Builder() {
        this.mBundle = new Bundle();
    }
}
