package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public enum xf2$d {
    FieldBased(1),
    IgnoreNoneSerializable(2),
    ErrorOnNoneSerializable(4),
    SupportArrayToBean(8),
    InitStringFieldAsEmpty(16),
    SupportAutoType(32),
    SupportSmartMatch(64),
    UseNativeObject(128),
    SupportClassForName(256),
    IgnoreSetNullValue(512),
    UseDefaultConstructorAsPossible(PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID),
    UseBigDecimalForFloats(PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH),
    UseBigDecimalForDoubles(PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM),
    ErrorOnEnumNotMatch(PlaybackStateCompat.ACTION_PLAY_FROM_URI),
    TrimString(PlaybackStateCompat.ACTION_PREPARE),
    ErrorOnNotSupportAutoType(PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID),
    DuplicateKeyValueAsArray(PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH),
    AllowUnQuotedFieldNames(PlaybackStateCompat.ACTION_PREPARE_FROM_URI),
    NonStringKeyAsString(PlaybackStateCompat.ACTION_SET_REPEAT_MODE),
    Base64StringAsByteArray(PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED),
    IgnoreCheckClose(PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED),
    ErrorOnNullForPrimitives(PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE),
    NullOnError(PlaybackStateCompat.ACTION_SET_PLAYBACK_SPEED),
    IgnoreAutoTypeNotMatch(8388608),
    NonZeroNumberCastToBooleanAsTrue(16777216);

    public final long mask;

    xf2$d(long j) {
        this.mask = j;
    }

    public static long of(xf2$d[] xf2_dArr) {
        long j = 0;
        if (xf2_dArr == null) {
            return 0L;
        }
        for (xf2$d xf2_d : xf2_dArr) {
            j |= xf2_d.mask;
        }
        return j;
    }
}
