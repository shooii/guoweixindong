package com.k2fsa.sherpa.onnx;

import android.content.res.AssetManager;
import com.umeng.analytics.pro.bv;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class SpeakerRecognition {
    public static final SpeakerRecognition INSTANCE = new SpeakerRecognition();
    private static SpeakerEmbeddingExtractor _extractor;
    private static SpeakerEmbeddingManager _manager;

    private SpeakerRecognition() {
    }

    public static /* synthetic */ void initExtractor$default(SpeakerRecognition speakerRecognition, AssetManager assetManager, int i, Object obj) {
        if ((i & 1) != 0) {
            assetManager = null;
        }
        speakerRecognition.initExtractor(assetManager);
    }

    public final SpeakerEmbeddingExtractor getExtractor() {
        SpeakerEmbeddingExtractor speakerEmbeddingExtractor = _extractor;
        speakerEmbeddingExtractor.getClass();
        return speakerEmbeddingExtractor;
    }

    public final SpeakerEmbeddingManager getManager() {
        SpeakerEmbeddingManager speakerEmbeddingManager = _manager;
        speakerEmbeddingManager.getClass();
        return speakerEmbeddingManager;
    }

    public final SpeakerEmbeddingExtractor get_extractor() {
        return _extractor;
    }

    public final SpeakerEmbeddingManager get_manager() {
        return _manager;
    }

    public final void initExtractor(AssetManager assetManager) {
        synchronized (this) {
            if (_extractor != null) {
                return;
            }
            _extractor = new SpeakerEmbeddingExtractor(assetManager, new SpeakerEmbeddingExtractorConfig(SpeakerKt.access$getModelName$p(), 2, false, bv.w));
            SpeakerEmbeddingExtractor speakerEmbeddingExtractor = _extractor;
            speakerEmbeddingExtractor.getClass();
            _manager = new SpeakerEmbeddingManager(speakerEmbeddingExtractor.dim());
            y55 y55Var = y55.a;
        }
    }

    public final void set_extractor(SpeakerEmbeddingExtractor speakerEmbeddingExtractor) {
        _extractor = speakerEmbeddingExtractor;
    }

    public final void set_manager(SpeakerEmbeddingManager speakerEmbeddingManager) {
        _manager = speakerEmbeddingManager;
    }
}
