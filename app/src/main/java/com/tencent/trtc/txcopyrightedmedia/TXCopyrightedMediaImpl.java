package com.tencent.trtc.txcopyrightedmedia;

import android.content.Context;
import com.tencent.liteav.base.annotations.JNINamespace;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@JNINamespace("liteav::extensions")
public class TXCopyrightedMediaImpl extends TXCopyrightedMedia {
    private long mNativeTXCopyrightedMediaImpl = 0;

    public static /* synthetic */ long access$000(TXCopyrightedMediaImpl tXCopyrightedMediaImpl) {
        return tXCopyrightedMediaImpl.mNativeTXCopyrightedMediaImpl;
    }

    public static /* synthetic */ long access$100(long j, TXCopyrightedMediaImpl$TXSongScoreImpl tXCopyrightedMediaImpl$TXSongScoreImpl, String str, int i, int i2, String str2, String str3, String str4) {
        return nativeCreateSongScore(j, tXCopyrightedMediaImpl$TXSongScoreImpl, str, i, i2, str2, str3, str4);
    }

    public static /* synthetic */ void access$200(long j, Object obj) {
        nativeSetSongScoreCallback(j, obj);
    }

    public static /* synthetic */ void access$300(long j) {
        nativePrepare(j);
    }

    public static /* synthetic */ void access$400(long j) {
        nativeFinish(j);
    }

    public static /* synthetic */ void access$500(long j) {
        nativeDestroySongScore(j);
    }

    public static /* synthetic */ void access$600(long j, byte[] bArr, int i, float f) {
        nativeProcess(j, bArr, i, f);
    }

    public static /* synthetic */ void access$700(long j, int i) {
        nativeSetKeyShift(j, i);
    }

    public static /* synthetic */ int access$800(long j) {
        return nativeCalculateTotalScore(j);
    }

    public static /* synthetic */ TXCopyrightedMedia$TXSongScoreNoteItem[] access$900(long j) {
        return nativeGetAllGrove(j);
    }

    public static Object createClimaxTimeRange(int i, int i2) {
        TXCopyrightedMedia$TXClimaxTimeRange tXCopyrightedMedia$TXClimaxTimeRange = new TXCopyrightedMedia$TXClimaxTimeRange();
        tXCopyrightedMedia$TXClimaxTimeRange.startTime = i;
        tXCopyrightedMedia$TXClimaxTimeRange.endTime = i2;
        return tXCopyrightedMedia$TXClimaxTimeRange;
    }

    public static Object createSongScoreNoteItem(int i, int i2, int i3, int i4) {
        TXCopyrightedMedia$TXSongScoreNoteItem tXCopyrightedMedia$TXSongScoreNoteItem = new TXCopyrightedMedia$TXSongScoreNoteItem();
        tXCopyrightedMedia$TXSongScoreNoteItem.startTime = i;
        tXCopyrightedMedia$TXSongScoreNoteItem.duration = i2;
        tXCopyrightedMedia$TXSongScoreNoteItem.noteHeight = i3;
        tXCopyrightedMedia$TXSongScoreNoteItem.endTime = i4;
        return tXCopyrightedMedia$TXSongScoreNoteItem;
    }

    private static native int nativeCalculateTotalScore(long j);

    private static native void nativeCancelPreloadMusic(long j, String str, String str2);

    private static native void nativeClearMusicCache(long j);

    private static native void nativeClearMusicCacheByMusicId(long j, String str, String str2);

    private static native long nativeCreateCopyRightedMedia(TXCopyrightedMediaImpl tXCopyrightedMediaImpl);

    private static native long nativeCreateSongScore(long j, TXCopyrightedMediaImpl$TXSongScoreImpl tXCopyrightedMediaImpl$TXSongScoreImpl, String str, int i, int i2, String str2, String str3, String str4);

    private static native void nativeDestroyCopyRightedMedia(TXCopyrightedMediaImpl tXCopyrightedMediaImpl, long j);

    private static native void nativeDestroySongScore(long j);

    private static native void nativeFinish(long j);

    private static native String nativeGenMusicURI(long j, String str, int i, String str2);

    private static native TXCopyrightedMedia$TXSongScoreNoteItem[] nativeGetAllGrove(long j);

    private static native TXCopyrightedMedia$TXClimaxTimeRange nativeGetClimaxSegmentTimeRange(long j, String str, int i, String str2);

    private static native boolean nativeIsMusicPreloaded(long j, String str, String str2);

    private static native void nativePreloadClimaxSegment(long j, String str, String str2, String str3);

    private static native void nativePreloadMusic(long j, String str, String str2, String str3);

    private static native void nativePreloadPitchAndLyricFile(long j, String str, String str2, String str3);

    private static native void nativePreloadYSDMusic(long j, String str, String str2);

    private static native void nativePrepare(long j);

    private static native void nativeProcess(long j, byte[] bArr, int i, float f);

    private static native void nativeSetKeyShift(long j, int i);

    private static native void nativeSetLicense(long j, Context context, String str, String str2);

    private static native void nativeSetMusicCacheMaxCount(long j, int i);

    private static native void nativeSetMusicPreloadCallback(long j, Object obj);

    private static native void nativeSetSongScoreCallback(long j, Object obj);

    private static native void nativeSetYSDAuthParams(long j, String str, String str2, String str3, String str4, String str5, boolean z);

    @Override // com.tencent.trtc.txcopyrightedmedia.TXCopyrightedMedia
    public void cancelPreloadMusic(String str, String str2) {
        nativeCancelPreloadMusic(this.mNativeTXCopyrightedMediaImpl, str, str2);
    }

    @Override // com.tencent.trtc.txcopyrightedmedia.TXCopyrightedMedia
    public void clearMusicCache() {
        nativeClearMusicCache(this.mNativeTXCopyrightedMediaImpl);
    }

    @Override // com.tencent.trtc.txcopyrightedmedia.TXCopyrightedMedia
    public TXCopyrightedMedia$ITXSongScore createSongScore(String str, int i, int i2, String str2, String str3, String str4) {
        return new TXCopyrightedMediaImpl$TXSongScoreImpl(this, str, i, i2, str2, str3, str4);
    }

    @Override // com.tencent.trtc.txcopyrightedmedia.TXCopyrightedMedia
    public void destroy() {
        long j = this.mNativeTXCopyrightedMediaImpl;
        if (j != 0) {
            nativeDestroyCopyRightedMedia(this, j);
            this.mNativeTXCopyrightedMediaImpl = 0L;
        }
    }

    @Override // com.tencent.trtc.txcopyrightedmedia.TXCopyrightedMedia
    public String genMusicURI(String str, int i, String str2) {
        return nativeGenMusicURI(this.mNativeTXCopyrightedMediaImpl, str, i, str2);
    }

    @Override // com.tencent.trtc.txcopyrightedmedia.TXCopyrightedMedia
    public TXCopyrightedMedia$TXClimaxTimeRange getClimaxSegmentTimeRange(String str, int i, String str2) {
        return nativeGetClimaxSegmentTimeRange(this.mNativeTXCopyrightedMediaImpl, str, i, str2);
    }

    @Override // com.tencent.trtc.txcopyrightedmedia.TXCopyrightedMedia
    public void init() {
        if (this.mNativeTXCopyrightedMediaImpl == 0) {
            this.mNativeTXCopyrightedMediaImpl = nativeCreateCopyRightedMedia(this);
        }
    }

    @Override // com.tencent.trtc.txcopyrightedmedia.TXCopyrightedMedia
    public boolean isMusicPreloaded(String str, String str2) {
        return nativeIsMusicPreloaded(this.mNativeTXCopyrightedMediaImpl, str, str2);
    }

    public void onPreloadComplete(String str, String str2, int i, String str3, Object obj) {
        ((TXCopyrightedMedia$ITXMusicPreloadCallback) obj).onPreloadComplete(str, str2, i, str3);
    }

    public void onPreloadProgress(String str, String str2, float f, Object obj) {
        ((TXCopyrightedMedia$ITXMusicPreloadCallback) obj).onPreloadProgress(str, str2, f);
    }

    public void onPreloadStart(String str, String str2, Object obj) {
        ((TXCopyrightedMedia$ITXMusicPreloadCallback) obj).onPreloadStart(str, str2);
    }

    @Override // com.tencent.trtc.txcopyrightedmedia.TXCopyrightedMedia
    public void preloadClimaxSegment(String str, String str2, String str3) {
        nativePreloadClimaxSegment(this.mNativeTXCopyrightedMediaImpl, str, str2, str3);
    }

    @Override // com.tencent.trtc.txcopyrightedmedia.TXCopyrightedMedia
    public void preloadMusic(String str, String str2) {
        nativePreloadYSDMusic(this.mNativeTXCopyrightedMediaImpl, str, str2);
    }

    @Override // com.tencent.trtc.txcopyrightedmedia.TXCopyrightedMedia
    public void preloadPitchAndLyricFile(String str, String str2, String str3) {
        nativePreloadPitchAndLyricFile(this.mNativeTXCopyrightedMediaImpl, str, str2, str3);
    }

    @Override // com.tencent.trtc.txcopyrightedmedia.TXCopyrightedMedia
    public void setLicense(Context context, String str, String str2) {
        nativeSetLicense(this.mNativeTXCopyrightedMediaImpl, context, str, str2);
    }

    @Override // com.tencent.trtc.txcopyrightedmedia.TXCopyrightedMedia
    public void setMusicCacheMaxCount(int i) {
        nativeSetMusicCacheMaxCount(this.mNativeTXCopyrightedMediaImpl, i);
    }

    @Override // com.tencent.trtc.txcopyrightedmedia.TXCopyrightedMedia
    public void setMusicPreloadCallback(TXCopyrightedMedia$ITXMusicPreloadCallback tXCopyrightedMedia$ITXMusicPreloadCallback) {
        nativeSetMusicPreloadCallback(this.mNativeTXCopyrightedMediaImpl, tXCopyrightedMedia$ITXMusicPreloadCallback);
    }

    @Override // com.tencent.trtc.txcopyrightedmedia.TXCopyrightedMedia
    public void setYSDAuthParams(TXCopyrightedMedia$TXCopyrightedMediaYSDAuthParams tXCopyrightedMedia$TXCopyrightedMediaYSDAuthParams) {
        nativeSetYSDAuthParams(this.mNativeTXCopyrightedMediaImpl, tXCopyrightedMedia$TXCopyrightedMediaYSDAuthParams.appId, tXCopyrightedMedia$TXCopyrightedMediaYSDAuthParams.appKey, tXCopyrightedMedia$TXCopyrightedMediaYSDAuthParams.deviceId, tXCopyrightedMedia$TXCopyrightedMediaYSDAuthParams.userId, tXCopyrightedMedia$TXCopyrightedMediaYSDAuthParams.userToken, tXCopyrightedMedia$TXCopyrightedMediaYSDAuthParams.isChargedOnce);
    }

    @Override // com.tencent.trtc.txcopyrightedmedia.TXCopyrightedMedia
    public void clearMusicCache(String str, String str2) {
        nativeClearMusicCacheByMusicId(this.mNativeTXCopyrightedMediaImpl, str, str2);
    }

    @Override // com.tencent.trtc.txcopyrightedmedia.TXCopyrightedMedia
    public void preloadMusic(String str, String str2, String str3) {
        nativePreloadMusic(this.mNativeTXCopyrightedMediaImpl, str, str2, str3);
    }
}
