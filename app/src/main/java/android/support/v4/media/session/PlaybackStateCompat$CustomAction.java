package android.support.v4.media.session;

import android.media.session.PlaybackState$CustomAction;
import android.media.session.PlaybackState$CustomAction$Builder;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable$Creator;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class PlaybackStateCompat$CustomAction implements Parcelable {
    public static final Parcelable$Creator<PlaybackStateCompat$CustomAction> CREATOR = new PlaybackStateCompat$CustomAction$1();
    private final String mAction;
    private PlaybackState$CustomAction mCustomActionFwk;
    private final Bundle mExtras;
    private final int mIcon;
    private final CharSequence mName;

    public PlaybackStateCompat$CustomAction(Parcel parcel) {
        this.mAction = parcel.readString();
        this.mName = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.mIcon = parcel.readInt();
        this.mExtras = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
    }

    public static PlaybackStateCompat$CustomAction fromCustomAction(Object obj) {
        if (obj == null) {
            return null;
        }
        PlaybackState$CustomAction playbackState$CustomAction = (PlaybackState$CustomAction) obj;
        Bundle extras = PlaybackStateCompat$Api21Impl.getExtras(playbackState$CustomAction);
        MediaSessionCompat.ensureClassLoader(extras);
        PlaybackStateCompat$CustomAction playbackStateCompat$CustomAction = new PlaybackStateCompat$CustomAction(PlaybackStateCompat$Api21Impl.getAction(playbackState$CustomAction), PlaybackStateCompat$Api21Impl.getName(playbackState$CustomAction), PlaybackStateCompat$Api21Impl.getIcon(playbackState$CustomAction), extras);
        playbackStateCompat$CustomAction.mCustomActionFwk = playbackState$CustomAction;
        return playbackStateCompat$CustomAction;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAction() {
        return this.mAction;
    }

    public Object getCustomAction() {
        PlaybackState$CustomAction playbackState$CustomAction = this.mCustomActionFwk;
        if (playbackState$CustomAction != null) {
            return playbackState$CustomAction;
        }
        PlaybackState$CustomAction$Builder playbackState$CustomAction$BuilderCreateCustomActionBuilder = PlaybackStateCompat$Api21Impl.createCustomActionBuilder(this.mAction, this.mName, this.mIcon);
        PlaybackStateCompat$Api21Impl.setExtras(playbackState$CustomAction$BuilderCreateCustomActionBuilder, this.mExtras);
        return PlaybackStateCompat$Api21Impl.build(playbackState$CustomAction$BuilderCreateCustomActionBuilder);
    }

    public Bundle getExtras() {
        return this.mExtras;
    }

    public int getIcon() {
        return this.mIcon;
    }

    public CharSequence getName() {
        return this.mName;
    }

    public String toString() {
        return "Action:mName='" + ((Object) this.mName) + ", mIcon=" + this.mIcon + ", mExtras=" + this.mExtras;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mAction);
        TextUtils.writeToParcel(this.mName, parcel, i);
        parcel.writeInt(this.mIcon);
        parcel.writeBundle(this.mExtras);
    }

    public PlaybackStateCompat$CustomAction(String str, CharSequence charSequence, int i, Bundle bundle) {
        this.mAction = str;
        this.mName = charSequence;
        this.mIcon = i;
        this.mExtras = bundle;
    }
}
