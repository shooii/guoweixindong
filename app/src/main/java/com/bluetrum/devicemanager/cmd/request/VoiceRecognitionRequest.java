package com.bluetrum.devicemanager.cmd.request;

import com.bluetrum.devicemanager.cmd.Command;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class VoiceRecognitionRequest extends BooleanRequest {
    public VoiceRecognitionRequest(boolean z) {
        super(Command.COMMAND_VOICE_RECOGNITION, z);
    }
}
