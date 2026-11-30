package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class LLMFactory {
    public static LLM imageGeneration(int i, int i2, LLMConfig lLMConfig) {
        if (lLMConfig == null) {
            lLMConfig = LLMConfig.builder();
        }
        lLMConfig.param("width", i);
        lLMConfig.param("height", i2);
        return new LLM(d.IMAGE_GENERATION, lLMConfig, null);
    }

    public static LLM imageUnderstanding(LLMConfig lLMConfig, Memory memory) {
        return new LLM(d.IMAGE_UNDERSTANDING, lLMConfig, memory);
    }

    public static LLM textGeneration(LLMConfig lLMConfig, Memory memory) {
        return new LLM(d.TEXT_GENERATION, lLMConfig, memory);
    }

    public static LLM imageUnderstanding(LLMConfig lLMConfig) {
        return imageUnderstanding(lLMConfig, null);
    }

    public static LLM textGeneration(LLMConfig lLMConfig) {
        return textGeneration(lLMConfig, null);
    }

    public static LLM imageUnderstanding() {
        return imageUnderstanding(null, null);
    }

    public static LLM textGeneration() {
        return textGeneration(null, null);
    }

    public static LLM imageUnderstanding(Memory memory) {
        return imageUnderstanding(null, memory);
    }

    public static LLM textGeneration(Memory memory) {
        return textGeneration(null, memory);
    }

    public static LLM imageGeneration(int i, int i2) {
        return imageGeneration(i, i2, null);
    }

    public static LLM imageGeneration() {
        return imageGeneration(512, 512, null);
    }

    public static LLM imageGeneration(LLMConfig lLMConfig) {
        return imageGeneration(512, 512, lLMConfig);
    }
}
