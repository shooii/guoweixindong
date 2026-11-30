package android.support.v4.media;

import android.media.Rating;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class RatingCompat$Api19Impl {
    private RatingCompat$Api19Impl() {
    }

    public static float getPercentRating(Rating rating) {
        return rating.getPercentRating();
    }

    public static int getRatingStyle(Rating rating) {
        return rating.getRatingStyle();
    }

    public static float getStarRating(Rating rating) {
        return rating.getStarRating();
    }

    public static boolean hasHeart(Rating rating) {
        return rating.hasHeart();
    }

    public static boolean isRated(Rating rating) {
        return rating.isRated();
    }

    public static boolean isThumbUp(Rating rating) {
        return rating.isThumbUp();
    }

    public static Rating newHeartRating(boolean z) {
        return Rating.newHeartRating(z);
    }

    public static Rating newPercentageRating(float f) {
        return Rating.newPercentageRating(f);
    }

    public static Rating newStarRating(int i, float f) {
        return Rating.newStarRating(i, f);
    }

    public static Rating newThumbRating(boolean z) {
        return Rating.newThumbRating(z);
    }

    public static Rating newUnratedRating(int i) {
        return Rating.newUnratedRating(i);
    }
}
