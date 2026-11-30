package android.support.v4.media.session;

import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class PlaybackStateCompat$CustomAction$Builder {
    private final String mAction;
    private Bundle mExtras;
    private final int mIcon;
    private final CharSequence mName;

    public PlaybackStateCompat$CustomAction$Builder(String str, CharSequence charSequence, int i) {
        if (TextUtils.isEmpty(str)) {
            xm5.a("You must specify an action to build a CustomAction");
            throw null;
        }
        if (TextUtils.isEmpty(charSequence)) {
            xm5.a("You must specify a name to build a CustomAction");
            throw null;
        }
        if (i == 0) {
            xm5.a("You must specify an icon resource id to build a CustomAction");
            throw null;
        }
        this.mAction = str;
        this.mName = charSequence;
        this.mIcon = i;
    }

    public PlaybackStateCompat$CustomAction build() {
        return new PlaybackStateCompat$CustomAction(this.mAction, this.mName, this.mIcon, this.mExtras);
    }

    public PlaybackStateCompat$CustomAction$Builder setExtras(Bundle bundle) {
        this.mExtras = bundle;
        return this;
    }
}
