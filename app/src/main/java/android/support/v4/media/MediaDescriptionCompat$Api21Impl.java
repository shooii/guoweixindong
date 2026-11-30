package android.support.v4.media;

import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.media.MediaDescription$Builder;
import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class MediaDescriptionCompat$Api21Impl {
    private MediaDescriptionCompat$Api21Impl() {
    }

    public static MediaDescription build(MediaDescription$Builder mediaDescription$Builder) {
        return mediaDescription$Builder.build();
    }

    public static MediaDescription$Builder createBuilder() {
        return new MediaDescription$Builder();
    }

    public static CharSequence getDescription(MediaDescription mediaDescription) {
        return mediaDescription.getDescription();
    }

    public static Bundle getExtras(MediaDescription mediaDescription) {
        return mediaDescription.getExtras();
    }

    public static Bitmap getIconBitmap(MediaDescription mediaDescription) {
        return mediaDescription.getIconBitmap();
    }

    public static Uri getIconUri(MediaDescription mediaDescription) {
        return mediaDescription.getIconUri();
    }

    public static String getMediaId(MediaDescription mediaDescription) {
        return mediaDescription.getMediaId();
    }

    public static CharSequence getSubtitle(MediaDescription mediaDescription) {
        return mediaDescription.getSubtitle();
    }

    public static CharSequence getTitle(MediaDescription mediaDescription) {
        return mediaDescription.getTitle();
    }

    public static void setDescription(MediaDescription$Builder mediaDescription$Builder, CharSequence charSequence) {
        mediaDescription$Builder.setDescription(charSequence);
    }

    public static void setExtras(MediaDescription$Builder mediaDescription$Builder, Bundle bundle) {
        mediaDescription$Builder.setExtras(bundle);
    }

    public static void setIconBitmap(MediaDescription$Builder mediaDescription$Builder, Bitmap bitmap) {
        mediaDescription$Builder.setIconBitmap(bitmap);
    }

    public static void setIconUri(MediaDescription$Builder mediaDescription$Builder, Uri uri) {
        mediaDescription$Builder.setIconUri(uri);
    }

    public static void setMediaId(MediaDescription$Builder mediaDescription$Builder, String str) {
        mediaDescription$Builder.setMediaId(str);
    }

    public static void setSubtitle(MediaDescription$Builder mediaDescription$Builder, CharSequence charSequence) {
        mediaDescription$Builder.setSubtitle(charSequence);
    }

    public static void setTitle(MediaDescription$Builder mediaDescription$Builder, CharSequence charSequence) {
        mediaDescription$Builder.setTitle(charSequence);
    }
}
