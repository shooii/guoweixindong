package net.bitdynamic.bitdynamicapp.model;

import defpackage.*;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DialogueModel implements Serializable {
    private String message;
    private boolean recognizing;
    private int side;
    private int time;
    private String translation;
    private DialogueModel$DialogueType type;

    public DialogueModel(String str, int i) {
        this.recognizing = false;
        this.message = str;
        this.side = i;
        this.type = DialogueModel$DialogueType.FACE_TO_FACE;
    }

    public String getMessage() {
        return this.message;
    }

    public int getSide() {
        return this.side;
    }

    public int getTime() {
        return this.time;
    }

    public String getTranslation() {
        return this.translation;
    }

    public DialogueModel$DialogueType getType() {
        return this.type;
    }

    public boolean isRecognizing() {
        return this.recognizing;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setRecognizing(boolean z) {
        this.recognizing = z;
    }

    public void setSide(int i) {
        this.side = i;
    }

    public void setTime(int i) {
        this.time = i;
    }

    public void setTranslation(String str) {
        this.translation = str;
    }

    public void setType(DialogueModel$DialogueType dialogueModel.DialogueType) {
        this.type = dialogueModel.DialogueType;
    }

    public DialogueModel(String str, DialogueModel$DialogueType dialogueModel.DialogueType) {
        this.recognizing = false;
        this.message = str;
        this.type = dialogueModel.DialogueType;
    }

    public DialogueModel(String str, int i, DialogueModel$DialogueType dialogueModel.DialogueType) {
        this.recognizing = false;
        this.message = str;
        this.side = i;
        this.type = dialogueModel.DialogueType;
    }

    public DialogueModel(int i, String str) {
        this.recognizing = false;
        this.time = i;
        this.message = str;
        this.type = DialogueModel$DialogueType.INTERPRETATION;
    }
}
