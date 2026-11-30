package android.support.v4.media;

import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.media.MediaDescription$Builder;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable$Creator;
import android.support.v4.media.session.MediaSessionCompat;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final long BT_FOLDER_TYPE_ALBUMS = 2;
    public static final long BT_FOLDER_TYPE_ARTISTS = 3;
    public static final long BT_FOLDER_TYPE_GENRES = 4;
    public static final long BT_FOLDER_TYPE_MIXED = 0;
    public static final long BT_FOLDER_TYPE_PLAYLISTS = 5;
    public static final long BT_FOLDER_TYPE_TITLES = 1;
    public static final long BT_FOLDER_TYPE_YEARS = 6;
    public static final Parcelable$Creator<MediaDescriptionCompat> CREATOR = new MediaDescriptionCompat$1();
    public static final String DESCRIPTION_KEY_MEDIA_URI = "android.support.v4.media.description.MEDIA_URI";
    public static final String DESCRIPTION_KEY_NULL_BUNDLE_FLAG = "android.support.v4.media.description.NULL_BUNDLE_FLAG";
    public static final String EXTRA_BT_FOLDER_TYPE = "android.media.extra.BT_FOLDER_TYPE";
    public static final String EXTRA_DOWNLOAD_STATUS = "android.media.extra.DOWNLOAD_STATUS";
    public static final long STATUS_DOWNLOADED = 2;
    public static final long STATUS_DOWNLOADING = 1;
    public static final long STATUS_NOT_DOWNLOADED = 0;
    private static final String TAG = "MediaDescriptionCompat";
    private final CharSequence mDescription;
    private MediaDescription mDescriptionFwk;
    private final Bundle mExtras;
    private final Bitmap mIcon;
    private final Uri mIconUri;
    private final String mMediaId;
    private final Uri mMediaUri;
    private final CharSequence mSubtitle;
    private final CharSequence mTitle;

    public MediaDescriptionCompat(Parcel parcel) {
        this.mMediaId = parcel.readString();
        Parcelable$Creator parcelable$Creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.mTitle = (CharSequence) parcelable$Creator.createFromParcel(parcel);
        this.mSubtitle = (CharSequence) parcelable$Creator.createFromParcel(parcel);
        this.mDescription = (CharSequence) parcelable$Creator.createFromParcel(parcel);
        ClassLoader classLoader = MediaDescriptionCompat.class.getClassLoader();
        this.mIcon = (Bitmap) parcel.readParcelable(classLoader);
        this.mIconUri = (Uri) parcel.readParcelable(classLoader);
        this.mExtras = parcel.readBundle(classLoader);
        this.mMediaUri = (Uri) parcel.readParcelable(classLoader);
    }

    public static MediaDescriptionCompat fromMediaDescription(Object obj) {
        Bundle bundle = null;
        if (obj == null) {
            return null;
        }
        MediaDescriptionCompat$Builder mediaDescriptionCompat$Builder = new MediaDescriptionCompat$Builder();
        MediaDescription mediaDescription = (MediaDescription) obj;
        mediaDescriptionCompat$Builder.setMediaId(MediaDescriptionCompat$Api21Impl.getMediaId(mediaDescription));
        mediaDescriptionCompat$Builder.setTitle(MediaDescriptionCompat$Api21Impl.getTitle(mediaDescription));
        mediaDescriptionCompat$Builder.setSubtitle(MediaDescriptionCompat$Api21Impl.getSubtitle(mediaDescription));
        mediaDescriptionCompat$Builder.setDescription(MediaDescriptionCompat$Api21Impl.getDescription(mediaDescription));
        mediaDescriptionCompat$Builder.setIconBitmap(MediaDescriptionCompat$Api21Impl.getIconBitmap(mediaDescription));
        mediaDescriptionCompat$Builder.setIconUri(MediaDescriptionCompat$Api21Impl.getIconUri(mediaDescription));
        Bundle extras = MediaDescriptionCompat$Api21Impl.getExtras(mediaDescription);
        if (extras != null) {
            extras = MediaSessionCompat.unparcelWithClassLoader(extras);
        }
        Uri uri = extras != null ? (Uri) extras.getParcelable(DESCRIPTION_KEY_MEDIA_URI) : null;
        if (uri == null) {
            bundle = extras;
        } else if (!extras.containsKey(DESCRIPTION_KEY_NULL_BUNDLE_FLAG) || extras.size() != 2) {
            extras.remove(DESCRIPTION_KEY_MEDIA_URI);
            extras.remove(DESCRIPTION_KEY_NULL_BUNDLE_FLAG);
            bundle = extras;
        }
        mediaDescriptionCompat$Builder.setExtras(bundle);
        if (uri != null) {
            mediaDescriptionCompat$Builder.setMediaUri(uri);
        } else {
            mediaDescriptionCompat$Builder.setMediaUri(MediaDescriptionCompat$Api23Impl.getMediaUri(mediaDescription));
        }
        MediaDescriptionCompat mediaDescriptionCompatBuild = mediaDescriptionCompat$Builder.build();
        mediaDescriptionCompatBuild.mDescriptionFwk = mediaDescription;
        return mediaDescriptionCompatBuild;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CharSequence getDescription() {
        return this.mDescription;
    }

    public Bundle getExtras() {
        return this.mExtras;
    }

    public Bitmap getIconBitmap() {
        return this.mIcon;
    }

    public Uri getIconUri() {
        return this.mIconUri;
    }

    public Object getMediaDescription() {
        MediaDescription mediaDescription = this.mDescriptionFwk;
        if (mediaDescription != null) {
            return mediaDescription;
        }
        MediaDescription$Builder mediaDescription$BuilderCreateBuilder = MediaDescriptionCompat$Api21Impl.createBuilder();
        MediaDescriptionCompat$Api21Impl.setMediaId(mediaDescription$BuilderCreateBuilder, this.mMediaId);
        MediaDescriptionCompat$Api21Impl.setTitle(mediaDescription$BuilderCreateBuilder, this.mTitle);
        MediaDescriptionCompat$Api21Impl.setSubtitle(mediaDescription$BuilderCreateBuilder, this.mSubtitle);
        MediaDescriptionCompat$Api21Impl.setDescription(mediaDescription$BuilderCreateBuilder, this.mDescription);
        MediaDescriptionCompat$Api21Impl.setIconBitmap(mediaDescription$BuilderCreateBuilder, this.mIcon);
        MediaDescriptionCompat$Api21Impl.setIconUri(mediaDescription$BuilderCreateBuilder, this.mIconUri);
        MediaDescriptionCompat$Api21Impl.setExtras(mediaDescription$BuilderCreateBuilder, this.mExtras);
        MediaDescriptionCompat$Api23Impl.setMediaUri(mediaDescription$BuilderCreateBuilder, this.mMediaUri);
        MediaDescription mediaDescriptionBuild = MediaDescriptionCompat$Api21Impl.build(mediaDescription$BuilderCreateBuilder);
        this.mDescriptionFwk = mediaDescriptionBuild;
        return mediaDescriptionBuild;
    }

    public String getMediaId() {
        return this.mMediaId;
    }

    public Uri getMediaUri() {
        return this.mMediaUri;
    }

    public CharSequence getSubtitle() {
        return this.mSubtitle;
    }

    public CharSequence getTitle() {
        return this.mTitle;
    }

    public String toString() {
        return ((Object) this.mTitle) + ", " + ((Object) this.mSubtitle) + ", " + ((Object) this.mDescription);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ((MediaDescription) getMediaDescription()).writeToParcel(parcel, i);
    }

    public MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.mMediaId = str;
        this.mTitle = charSequence;
        this.mSubtitle = charSequence2;
        this.mDescription = charSequence3;
        this.mIcon = bitmap;
        this.mIconUri = uri;
        this.mExtras = bundle;
        this.mMediaUri = uri2;
    }
}
