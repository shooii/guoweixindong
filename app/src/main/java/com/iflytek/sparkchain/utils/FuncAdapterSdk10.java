package com.iflytek.sparkchain.utils;

import android.content.Context;
import android.media.AudioManager;
import android.media.AudioManager$OnAudioFocusChangeListener;
import android.view.View;
import com.iflytek.sparkchain.utils.log.LogUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class FuncAdapterSdk10 {
    private static int avoidValue;

    public static void CloseHardWareAccelerate(View view) {
        view.setLayerType(1, null);
    }

    public static boolean Lock(Context context, AudioManager$OnAudioFocusChangeListener audioManager$OnAudioFocusChangeListener) {
        try {
            LogUtil.d("start request music_stream focus");
            ((AudioManager) context.getSystemService("audio")).requestAudioFocus(audioManager$OnAudioFocusChangeListener, 3, 2);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean UnLock(Context context, AudioManager$OnAudioFocusChangeListener audioManager$OnAudioFocusChangeListener) {
        try {
            LogUtil.d("start abandon audio focus");
            ((AudioManager) context.getSystemService("audio")).abandonAudioFocus(audioManager$OnAudioFocusChangeListener);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public void avoidSystemError(int i) {
        LogUtil.d("avoidSystemError");
        avoidValue = i;
    }
}
