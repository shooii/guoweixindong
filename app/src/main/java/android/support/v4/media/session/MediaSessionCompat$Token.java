package android.support.v4.media.session;

import android.media.session.MediaSession$Token;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable$Creator;
import defpackage.e95;
import defpackage.hu;
import defpackage.mp3;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class MediaSessionCompat$Token implements Parcelable {
    public static final Parcelable$Creator<MediaSessionCompat$Token> CREATOR = new MediaSessionCompat$Token$1();
    private IMediaSession mExtraBinder;
    private final Object mInner;
    private final Object mLock;
    private e95 mSession2Token;

    public MediaSessionCompat$Token(Object obj, IMediaSession iMediaSession, e95 e95Var) {
        this.mLock = new Object();
        this.mInner = obj;
        this.mExtraBinder = iMediaSession;
        this.mSession2Token = e95Var;
    }

    public static MediaSessionCompat$Token fromBundle(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        bundle.setClassLoader(MediaSessionCompat$Token.class.getClassLoader());
        IMediaSession iMediaSessionAsInterface = IMediaSession$Stub.asInterface(hu.a(bundle, MediaSessionCompat.KEY_EXTRA_BINDER));
        e95 e95VarB = mp3.b(bundle, MediaSessionCompat.KEY_SESSION2_TOKEN);
        MediaSessionCompat$Token mediaSessionCompat$Token = (MediaSessionCompat$Token) bundle.getParcelable(MediaSessionCompat.KEY_TOKEN);
        if (mediaSessionCompat$Token == null) {
            return null;
        }
        return new MediaSessionCompat$Token(mediaSessionCompat$Token.mInner, iMediaSessionAsInterface, e95VarB);
    }

    public static MediaSessionCompat$Token fromToken(Object obj, IMediaSession iMediaSession) {
        if (obj != null) {
            if (obj instanceof MediaSession$Token) {
                return new MediaSessionCompat$Token(obj, iMediaSession);
            }
            xm5.a("token is not a valid MediaSession.Token object");
        }
        return null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaSessionCompat$Token)) {
            return false;
        }
        Object obj2 = this.mInner;
        Object obj3 = ((MediaSessionCompat$Token) obj).mInner;
        if (obj2 == null) {
            return obj3 == null;
        }
        if (obj3 == null) {
            return false;
        }
        return obj2.equals(obj3);
    }

    public IMediaSession getExtraBinder() {
        IMediaSession iMediaSession;
        synchronized (this.mLock) {
            iMediaSession = this.mExtraBinder;
        }
        return iMediaSession;
    }

    public e95 getSession2Token() {
        e95 e95Var;
        synchronized (this.mLock) {
            e95Var = this.mSession2Token;
        }
        return e95Var;
    }

    public Object getToken() {
        return this.mInner;
    }

    public int hashCode() {
        Object obj = this.mInner;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public void setExtraBinder(IMediaSession iMediaSession) {
        synchronized (this.mLock) {
            this.mExtraBinder = iMediaSession;
        }
    }

    public void setSession2Token(e95 e95Var) {
        synchronized (this.mLock) {
            this.mSession2Token = e95Var;
        }
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelable(MediaSessionCompat.KEY_TOKEN, this);
        synchronized (this.mLock) {
            try {
                IMediaSession iMediaSession = this.mExtraBinder;
                if (iMediaSession != null) {
                    hu.b(bundle, MediaSessionCompat.KEY_EXTRA_BINDER, iMediaSession.asBinder());
                }
                e95 e95Var = this.mSession2Token;
                if (e95Var != null) {
                    mp3.c(bundle, MediaSessionCompat.KEY_SESSION2_TOKEN, e95Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bundle;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable((Parcelable) this.mInner, i);
    }

    public MediaSessionCompat$Token(Object obj, IMediaSession iMediaSession) {
        this(obj, iMediaSession, null);
    }

    public MediaSessionCompat$Token(Object obj) {
        this(obj, null, null);
    }

    public static MediaSessionCompat$Token fromToken(Object obj) {
        return fromToken(obj, null);
    }
}
