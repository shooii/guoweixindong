package com.iflytek.sparkchain.utils;

import android.content.Context;
import android.media.AudioManager$OnAudioFocusChangeListener;
import android.os.Build$VERSION;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class FuncAdapter {
    public static int SDK_GINGERBREAD = 9;
    public static int SDK_ICECREM = 14;

    public static void CloseHardWareAccelerate(View view) {
        if (Build$VERSION.SDK_INT >= SDK_ICECREM) {
            FuncAdapterSdk10.CloseHardWareAccelerate(view);
        }
    }

    public static boolean Lock(Context context, Boolean bool, AudioManager$OnAudioFocusChangeListener audioManager$OnAudioFocusChangeListener) {
        if (!bool.booleanValue() || Build$VERSION.SDK_INT < SDK_GINGERBREAD) {
            return false;
        }
        FuncAdapterSdk10.Lock(context, audioManager$OnAudioFocusChangeListener);
        return false;
    }

    public static boolean UnLock(Context context, Boolean bool, AudioManager$OnAudioFocusChangeListener audioManager$OnAudioFocusChangeListener) {
        if (!bool.booleanValue() || Build$VERSION.SDK_INT < SDK_GINGERBREAD) {
            return false;
        }
        return FuncAdapterSdk10.UnLock(context, audioManager$OnAudioFocusChangeListener);
    }
}
