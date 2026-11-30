package com.tencent.liteav.videobase.videobase;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class c$4 extends HashMap<c$b, Integer> {
    public c$4() {
        put(c$b.EVT_VIDEO_DECODE_FIRST_FRAME_DECODED, 10000);
        put(c$b.EVT_VIDEO_RENDER_FIRST_FRAME_ON_VIEW, 10004);
        put(c$b.EVT_VIDEO_EVENT_REQUEST_KEY_FRAME, 10005);
        put(c$b.EVT_VIDEO_RENDER_FIRST_FRAME, 10001);
        put(c$b.EVT_VIDEO_DECODE_TYPE_CHANGE, 10002);
        put(c$b.EVT_VIDEO_RENDER_RESOLUTION_CHANGE, 10003);
        put(c$b.EVT_VIDEO_CAPTURE_FIRST_FRAME, 20000);
        put(c$b.EVT_VIDEO_CAPTURE_CAMERA_START_SUCCESS, 30001);
        put(c$b.EVT_VIDEO_CAPTURE_SCREEN_CAPTURE_START_SUCCESS, 30002);
        put(c$b.EVT_VIDEO_CAPTURE_SCREEN_CAPTURE_STOP_SUCCESS, 30003);
        put(c$b.EVT_VIDEO_CAPTURE_SCREEN_CAPTURE_INTERRUPTED, 30004);
        put(c$b.EVT_VIDEO_CAPTURE_SCREEN_CAPTURE_RESUME, 30005);
        put(c$b.EVT_VIDEO_ENCODE_START_SUCCESS, 40001);
        put(c$b.EVT_VIDEO_CAPTURE_CAMERA_STUCK, 50001);
        put(c$b.EVT_VIDEO_HARDWARE_ENCODER_STUCK, 50002);
        put(c$b.EVT_VIDEO_HARDWARE_DECODER_STUCK, 50003);
    }
}
