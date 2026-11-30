package com.k2fsa.sherpa.onnx;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class KeywordSpotterKt {
    public static final String getKeywordsFile(int i) {
        if (i != 0) {
            return i != 1 ? "" : "sherpa-onnx-kws-zipformer-gigaspeech-3.3M-2024-01-01/keywords.txt";
        }
        return "sherpa-onnx-kws-zipformer-wenetspeech-3.3M-2024-01-01/keywords.txt";
    }

    public static final OnlineModelConfig getKwsModelConfig(int i) {
        if (i == 0) {
            return new OnlineModelConfig(new OnlineTransducerModelConfig("sherpa-onnx-kws-zipformer-wenetspeech-3.3M-2024-01-01/encoder-epoch-12-avg-2-chunk-16-left-64.onnx", "sherpa-onnx-kws-zipformer-wenetspeech-3.3M-2024-01-01/decoder-epoch-12-avg-2-chunk-16-left-64.onnx", "sherpa-onnx-kws-zipformer-wenetspeech-3.3M-2024-01-01/joiner-epoch-12-avg-2-chunk-16-left-64.onnx", null, 8, null), null, null, null, null, "sherpa-onnx-kws-zipformer-wenetspeech-3.3M-2024-01-01/tokens.txt", 0, false, null, "zipformer2", null, null, 3550, null);
        }
        if (i != 1) {
            return null;
        }
        return new OnlineModelConfig(new OnlineTransducerModelConfig("sherpa-onnx-kws-zipformer-gigaspeech-3.3M-2024-01-01/encoder-epoch-12-avg-2-chunk-16-left-64.onnx", "sherpa-onnx-kws-zipformer-gigaspeech-3.3M-2024-01-01/decoder-epoch-12-avg-2-chunk-16-left-64.onnx", "sherpa-onnx-kws-zipformer-gigaspeech-3.3M-2024-01-01/joiner-epoch-12-avg-2-chunk-16-left-64.onnx", null, 8, null), null, null, null, null, "sherpa-onnx-kws-zipformer-gigaspeech-3.3M-2024-01-01/tokens.txt", 0, false, null, "zipformer2", null, null, 3550, null);
    }
}
