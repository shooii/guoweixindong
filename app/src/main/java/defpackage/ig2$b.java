package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public enum ig2$b {
    FieldBased(1),
    IgnoreNoneSerializable(2),
    ErrorOnNoneSerializable(4),
    BeanToArray(8),
    WriteNulls(16),
    WriteMapNullValue(16),
    BrowserCompatible(32),
    NullAsDefaultValue(64),
    WriteBooleanAsNumber(128),
    WriteNonStringValueAsString(256),
    WriteClassName(512),
    NotWriteRootClassName(PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID),
    NotWriteHashMapArrayListClassName(PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH),
    NotWriteDefaultValue(PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM),
    WriteEnumsUsingName(PlaybackStateCompat.ACTION_PLAY_FROM_URI),
    WriteEnumUsingToString(PlaybackStateCompat.ACTION_PREPARE),
    IgnoreErrorGetter(PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID),
    PrettyFormat(PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH),
    ReferenceDetection(PlaybackStateCompat.ACTION_PREPARE_FROM_URI),
    WriteNameAsSymbol(PlaybackStateCompat.ACTION_SET_REPEAT_MODE),
    WriteBigDecimalAsPlain(PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED),
    UseSingleQuotes(PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED),
    MapSortField(PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE),
    WriteNullListAsEmpty(PlaybackStateCompat.ACTION_SET_PLAYBACK_SPEED),
    WriteNullStringAsEmpty(8388608),
    WriteNullNumberAsZero(16777216),
    WriteNullBooleanAsFalse(33554432),
    NotWriteEmptyArray(67108864),
    WriteNonStringKeyAsString(134217728),
    WritePairAsJavaBean(268435456),
    OptimizedForAscii(536870912),
    EscapeNoneAscii(1073741824),
    WriteByteArrayAsBase64(2147483648L),
    IgnoreNonFieldGetter(4294967296L),
    LargeObject(8589934592L),
    WriteLongAsString(17179869184L),
    BrowserSecure(34359738368L),
    WriteEnumUsingOrdinal(68719476736L),
    WriteThrowableClassName(137438953472L),
    UnquoteFieldName(274877906944L),
    NotWriteSetClassName(549755813888L),
    NotWriteNumberClassName(1099511627776L);

    public final long mask;

    ig2$b(long j) {
        this.mask = j;
    }
}
