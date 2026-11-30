package android.support.v4.media.session;

import androidx.media.AudioAttributesCompat;
import androidx.media.AudioAttributesCompat$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class MediaControllerCompat$PlaybackInfo {
    public static final int PLAYBACK_TYPE_LOCAL = 1;
    public static final int PLAYBACK_TYPE_REMOTE = 2;
    private final AudioAttributesCompat mAudioAttrsCompat;
    private final int mCurrentVolume;
    private final int mMaxVolume;
    private final int mPlaybackType;
    private final int mVolumeControl;

    public MediaControllerCompat$PlaybackInfo(int i, int i2, int i3, int i4, int i5) {
        this(i, new AudioAttributesCompat$a().b(i2).a(), i3, i4, i5);
    }

    public AudioAttributesCompat getAudioAttributes() {
        return this.mAudioAttrsCompat;
    }

    @Deprecated
    public int getAudioStream() {
        return this.mAudioAttrsCompat.a();
    }

    public int getCurrentVolume() {
        return this.mCurrentVolume;
    }

    public int getMaxVolume() {
        return this.mMaxVolume;
    }

    public int getPlaybackType() {
        return this.mPlaybackType;
    }

    public int getVolumeControl() {
        return this.mVolumeControl;
    }

    public MediaControllerCompat$PlaybackInfo(int i, AudioAttributesCompat audioAttributesCompat, int i2, int i3, int i4) {
        this.mPlaybackType = i;
        this.mAudioAttrsCompat = audioAttributesCompat;
        this.mVolumeControl = i2;
        this.mMaxVolume = i3;
        this.mCurrentVolume = i4;
    }
}
