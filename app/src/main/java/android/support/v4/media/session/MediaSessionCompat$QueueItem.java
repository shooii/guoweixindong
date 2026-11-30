package android.support.v4.media.session;

import android.media.MediaDescription;
import android.media.session.MediaSession$QueueItem;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable$Creator;
import android.support.v4.media.MediaDescriptionCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class MediaSessionCompat$QueueItem implements Parcelable {
    public static final Parcelable$Creator<MediaSessionCompat$QueueItem> CREATOR = new MediaSessionCompat$QueueItem$1();
    public static final int UNKNOWN_ID = -1;
    private final MediaDescriptionCompat mDescription;
    private final long mId;
    private MediaSession$QueueItem mItemFwk;

    private MediaSessionCompat$QueueItem(MediaSession$QueueItem mediaSession$QueueItem, MediaDescriptionCompat mediaDescriptionCompat, long j) {
        if (mediaDescriptionCompat == null) {
            xm5.a("Description cannot be null");
            throw null;
        }
        if (j == -1) {
            xm5.a("Id cannot be QueueItem.UNKNOWN_ID");
            throw null;
        }
        this.mDescription = mediaDescriptionCompat;
        this.mId = j;
        this.mItemFwk = mediaSession$QueueItem;
    }

    public static MediaSessionCompat$QueueItem fromQueueItem(Object obj) {
        if (obj == null) {
            return null;
        }
        MediaSession$QueueItem mediaSession$QueueItem = (MediaSession$QueueItem) obj;
        return new MediaSessionCompat$QueueItem(mediaSession$QueueItem, MediaDescriptionCompat.fromMediaDescription(MediaSessionCompat$QueueItem$Api21Impl.getDescription(mediaSession$QueueItem)), MediaSessionCompat$QueueItem$Api21Impl.getQueueId(mediaSession$QueueItem));
    }

    public static List<MediaSessionCompat$QueueItem> fromQueueItemList(List<?> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<?> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(fromQueueItem(it.next()));
        }
        return arrayList;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MediaDescriptionCompat getDescription() {
        return this.mDescription;
    }

    public long getQueueId() {
        return this.mId;
    }

    public Object getQueueItem() {
        MediaSession$QueueItem mediaSession$QueueItem = this.mItemFwk;
        if (mediaSession$QueueItem != null) {
            return mediaSession$QueueItem;
        }
        MediaSession$QueueItem mediaSession$QueueItemCreateQueueItem = MediaSessionCompat$QueueItem$Api21Impl.createQueueItem((MediaDescription) this.mDescription.getMediaDescription(), this.mId);
        this.mItemFwk = mediaSession$QueueItemCreateQueueItem;
        return mediaSession$QueueItemCreateQueueItem;
    }

    public String toString() {
        return "MediaSession.QueueItem {Description=" + this.mDescription + ", Id=" + this.mId + " }";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        this.mDescription.writeToParcel(parcel, i);
        parcel.writeLong(this.mId);
    }

    public MediaSessionCompat$QueueItem(MediaDescriptionCompat mediaDescriptionCompat, long j) {
        this(null, mediaDescriptionCompat, j);
    }

    public MediaSessionCompat$QueueItem(Parcel parcel) {
        this.mDescription = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
        this.mId = parcel.readLong();
    }
}
