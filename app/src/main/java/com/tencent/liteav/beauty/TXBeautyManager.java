package com.tencent.liteav.beauty;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public interface TXBeautyManager {
    public static final int TXBeautyStyleNature = 1;
    public static final int TXBeautyStylePitu = 2;
    public static final int TXBeautyStyleSmooth = 0;

    void enableSharpnessEnhancement(boolean z);

    void setBeautyLevel(float f);

    void setBeautyStyle(int i);

    int setChinLevel(float f);

    int setEyeAngleLevel(float f);

    int setEyeDistanceLevel(float f);

    int setEyeLightenLevel(float f);

    int setEyeScaleLevel(float f);

    int setFaceBeautyLevel(float f);

    int setFaceNarrowLevel(float f);

    int setFaceShortLevel(float f);

    int setFaceSlimLevel(float f);

    int setFaceVLevel(float f);

    void setFilter(Bitmap bitmap);

    void setFilterStrength(float f);

    int setForeheadLevel(float f);

    int setGreenScreenFile(String str);

    int setLipsThicknessLevel(float f);

    void setMotionMute(boolean z);

    void setMotionTmpl(String str);

    int setMouthShapeLevel(float f);

    int setNosePositionLevel(float f);

    int setNoseSlimLevel(float f);

    int setNoseWingLevel(float f);

    int setPounchRemoveLevel(float f);

    void setRuddyLevel(float f);

    int setSmileLinesRemoveLevel(float f);

    int setToothWhitenLevel(float f);

    void setWhitenessLevel(float f);

    int setWrinkleRemoveLevel(float f);
}
