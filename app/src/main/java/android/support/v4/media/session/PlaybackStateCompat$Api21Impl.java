package android.support.v4.media.session;

import android.media.session.PlaybackState;
import android.media.session.PlaybackState$Builder;
import android.media.session.PlaybackState$CustomAction;
import android.media.session.PlaybackState$CustomAction$Builder;
import android.os.Bundle;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class PlaybackStateCompat$Api21Impl {
    private PlaybackStateCompat$Api21Impl() {
    }

    public static void addCustomAction(PlaybackState$Builder playbackState$Builder, PlaybackState$CustomAction playbackState$CustomAction) {
        playbackState$Builder.addCustomAction(playbackState$CustomAction);
    }

    public static PlaybackState build(PlaybackState$Builder playbackState$Builder) {
        return playbackState$Builder.build();
    }

    public static PlaybackState$Builder createBuilder() {
        return new PlaybackState$Builder();
    }

    public static PlaybackState$CustomAction$Builder createCustomActionBuilder(String str, CharSequence charSequence, int i) {
        return new PlaybackState$CustomAction$Builder(str, charSequence, i);
    }

    public static String getAction(PlaybackState$CustomAction playbackState$CustomAction) {
        return playbackState$CustomAction.getAction();
    }

    public static long getActions(PlaybackState playbackState) {
        return playbackState.getActions();
    }

    public static long getActiveQueueItemId(PlaybackState playbackState) {
        return playbackState.getActiveQueueItemId();
    }

    public static long getBufferedPosition(PlaybackState playbackState) {
        return playbackState.getBufferedPosition();
    }

    public static List<PlaybackState$CustomAction> getCustomActions(PlaybackState playbackState) {
        return playbackState.getCustomActions();
    }

    public static CharSequence getErrorMessage(PlaybackState playbackState) {
        return playbackState.getErrorMessage();
    }

    public static Bundle getExtras(PlaybackState$CustomAction playbackState$CustomAction) {
        return playbackState$CustomAction.getExtras();
    }

    public static int getIcon(PlaybackState$CustomAction playbackState$CustomAction) {
        return playbackState$CustomAction.getIcon();
    }

    public static long getLastPositionUpdateTime(PlaybackState playbackState) {
        return playbackState.getLastPositionUpdateTime();
    }

    public static CharSequence getName(PlaybackState$CustomAction playbackState$CustomAction) {
        return playbackState$CustomAction.getName();
    }

    public static float getPlaybackSpeed(PlaybackState playbackState) {
        return playbackState.getPlaybackSpeed();
    }

    public static long getPosition(PlaybackState playbackState) {
        return playbackState.getPosition();
    }

    public static int getState(PlaybackState playbackState) {
        return playbackState.getState();
    }

    public static void setActions(PlaybackState$Builder playbackState$Builder, long j) {
        playbackState$Builder.setActions(j);
    }

    public static void setActiveQueueItemId(PlaybackState$Builder playbackState$Builder, long j) {
        playbackState$Builder.setActiveQueueItemId(j);
    }

    public static void setBufferedPosition(PlaybackState$Builder playbackState$Builder, long j) {
        playbackState$Builder.setBufferedPosition(j);
    }

    public static void setErrorMessage(PlaybackState$Builder playbackState$Builder, CharSequence charSequence) {
        playbackState$Builder.setErrorMessage(charSequence);
    }

    public static void setExtras(PlaybackState$CustomAction$Builder playbackState$CustomAction$Builder, Bundle bundle) {
        playbackState$CustomAction$Builder.setExtras(bundle);
    }

    public static void setState(PlaybackState$Builder playbackState$Builder, int i, long j, float f, long j2) {
        playbackState$Builder.setState(i, j, f, j2);
    }

    public static PlaybackState$CustomAction build(PlaybackState$CustomAction$Builder playbackState$CustomAction$Builder) {
        return playbackState$CustomAction$Builder.build();
    }
}
