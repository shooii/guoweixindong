package android.support.v4.media;

import android.content.ComponentName;
import android.content.Context;
import android.media.browse.MediaBrowser;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Messenger;
import android.os.Process;
import android.os.RemoteException;
import android.support.v4.media.session.IMediaSession;
import android.support.v4.media.session.IMediaSession$Stub;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.text.TextUtils;
import android.util.Log;
import defpackage.hu;
import defpackage.kt1;
import defpackage.nd;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class MediaBrowserCompat$MediaBrowserImplApi21 implements MediaBrowserCompat$MediaBrowserImpl, MediaBrowserCompat$MediaBrowserServiceCallbackImpl, MediaBrowserCompat$ConnectionCallback$ConnectionCallbackInternal {
    protected final MediaBrowser mBrowserFwk;
    protected Messenger mCallbacksMessenger;
    final Context mContext;
    private MediaSessionCompat$Token mMediaSessionToken;
    private Bundle mNotifyChildrenChangedOptions;
    protected final Bundle mRootHints;
    protected MediaBrowserCompat$ServiceBinderWrapper mServiceBinderWrapper;
    protected int mServiceVersion;
    protected final MediaBrowserCompat$CallbackHandler mHandler = new MediaBrowserCompat$CallbackHandler(this);
    private final nd mSubscriptions = new nd();

    public MediaBrowserCompat$MediaBrowserImplApi21(Context context, ComponentName componentName, MediaBrowserCompat$ConnectionCallback mediaBrowserCompat$ConnectionCallback, Bundle bundle) {
        this.mContext = context;
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        this.mRootHints = bundle2;
        bundle2.putInt("extra_client_version", 1);
        bundle2.putInt("extra_calling_pid", Process.myPid());
        mediaBrowserCompat$ConnectionCallback.setInternalConnectionCallback(this);
        this.mBrowserFwk = new MediaBrowser(context, componentName, mediaBrowserCompat$ConnectionCallback.mConnectionCallbackFwk, bundle2);
    }

    @Override // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
    public void connect() {
        this.mBrowserFwk.connect();
    }

    @Override // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
    public void disconnect() {
        Messenger messenger;
        MediaBrowserCompat$ServiceBinderWrapper mediaBrowserCompat$ServiceBinderWrapper = this.mServiceBinderWrapper;
        if (mediaBrowserCompat$ServiceBinderWrapper != null && (messenger = this.mCallbacksMessenger) != null) {
            try {
                mediaBrowserCompat$ServiceBinderWrapper.unregisterCallbackMessenger(messenger);
            } catch (RemoteException unused) {
            }
        }
        this.mBrowserFwk.disconnect();
    }

    @Override // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
    public Bundle getExtras() {
        return this.mBrowserFwk.getExtras();
    }

    @Override // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
    public void getItem(String str, MediaBrowserCompat$ItemCallback mediaBrowserCompat$ItemCallback) {
        if (TextUtils.isEmpty(str)) {
            xm5.a("mediaId is empty");
            return;
        }
        if (mediaBrowserCompat$ItemCallback == null) {
            xm5.a("cb is null");
            return;
        }
        if (!this.mBrowserFwk.isConnected()) {
            this.mHandler.post(new MediaBrowserCompat$MediaBrowserImplApi21$1(this, mediaBrowserCompat$ItemCallback, str));
            return;
        }
        if (this.mServiceBinderWrapper == null) {
            this.mHandler.post(new MediaBrowserCompat$MediaBrowserImplApi21$2(this, mediaBrowserCompat$ItemCallback, str));
            return;
        }
        try {
            this.mServiceBinderWrapper.getMediaItem(str, new MediaBrowserCompat$ItemReceiver(str, mediaBrowserCompat$ItemCallback, this.mHandler), this.mCallbacksMessenger);
        } catch (RemoteException unused) {
            this.mHandler.post(new MediaBrowserCompat$MediaBrowserImplApi21$3(this, mediaBrowserCompat$ItemCallback, str));
        }
    }

    @Override // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
    public Bundle getNotifyChildrenChangedOptions() {
        return this.mNotifyChildrenChangedOptions;
    }

    @Override // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
    public String getRoot() {
        return this.mBrowserFwk.getRoot();
    }

    @Override // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
    public ComponentName getServiceComponent() {
        return this.mBrowserFwk.getServiceComponent();
    }

    @Override // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
    public MediaSessionCompat$Token getSessionToken() {
        MediaSessionCompat$Token mediaSessionCompat$Token = this.mMediaSessionToken;
        if (mediaSessionCompat$Token != null) {
            return mediaSessionCompat$Token;
        }
        MediaSessionCompat$Token mediaSessionCompat$TokenFromToken = MediaSessionCompat$Token.fromToken(this.mBrowserFwk.getSessionToken());
        this.mMediaSessionToken = mediaSessionCompat$TokenFromToken;
        return mediaSessionCompat$TokenFromToken;
    }

    @Override // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
    public boolean isConnected() {
        return this.mBrowserFwk.isConnected();
    }

    @Override // android.support.v4.media.MediaBrowserCompat$ConnectionCallback$ConnectionCallbackInternal
    public void onConnected() {
        try {
            Bundle extras = this.mBrowserFwk.getExtras();
            if (extras == null) {
                return;
            }
            this.mServiceVersion = extras.getInt("extra_service_version", 0);
            IBinder iBinderA = hu.a(extras, "extra_messenger");
            if (iBinderA != null) {
                this.mServiceBinderWrapper = new MediaBrowserCompat$ServiceBinderWrapper(iBinderA, this.mRootHints);
                Messenger messenger = new Messenger(this.mHandler);
                this.mCallbacksMessenger = messenger;
                this.mHandler.setCallbacksMessenger(messenger);
                try {
                    this.mServiceBinderWrapper.registerCallbackMessenger(this.mContext, this.mCallbacksMessenger);
                } catch (RemoteException unused) {
                }
            }
            IMediaSession iMediaSessionAsInterface = IMediaSession$Stub.asInterface(hu.a(extras, "extra_session_binder"));
            if (iMediaSessionAsInterface != null) {
                this.mMediaSessionToken = MediaSessionCompat$Token.fromToken(this.mBrowserFwk.getSessionToken(), iMediaSessionAsInterface);
            }
        } catch (IllegalStateException e) {
            Log.e("MediaBrowserCompat", "Unexpected IllegalStateException", e);
        }
    }

    @Override // android.support.v4.media.MediaBrowserCompat$ConnectionCallback$ConnectionCallbackInternal
    public void onConnectionSuspended() {
        this.mServiceBinderWrapper = null;
        this.mCallbacksMessenger = null;
        this.mMediaSessionToken = null;
        this.mHandler.setCallbacksMessenger(null);
    }

    @Override // android.support.v4.media.MediaBrowserCompat$MediaBrowserServiceCallbackImpl
    public void onLoadChildren(Messenger messenger, String str, List<MediaBrowserCompat$MediaItem> list, Bundle bundle, Bundle bundle2) {
        if (this.mCallbacksMessenger != messenger) {
            return;
        }
        MediaBrowserCompat$Subscription mediaBrowserCompat$Subscription = (MediaBrowserCompat$Subscription) this.mSubscriptions.get(str);
        if (mediaBrowserCompat$Subscription == null) {
            String str2 = MediaBrowserCompat.EXTRA_PAGE;
            return;
        }
        MediaBrowserCompat$SubscriptionCallback callback = mediaBrowserCompat$Subscription.getCallback(bundle);
        if (callback != null) {
            if (bundle == null) {
                if (list == null) {
                    callback.onError(str);
                    return;
                }
                this.mNotifyChildrenChangedOptions = bundle2;
                callback.onChildrenLoaded(str, list);
                this.mNotifyChildrenChangedOptions = null;
                return;
            }
            if (list == null) {
                callback.onError(str, bundle);
                return;
            }
            this.mNotifyChildrenChangedOptions = bundle2;
            callback.onChildrenLoaded(str, list, bundle);
            this.mNotifyChildrenChangedOptions = null;
        }
    }

    @Override // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
    public void search(String str, Bundle bundle, MediaBrowserCompat$SearchCallback mediaBrowserCompat$SearchCallback) {
        if (!isConnected()) {
            uk5.a("search() called while not connected");
            return;
        }
        if (this.mServiceBinderWrapper == null) {
            this.mHandler.post(new MediaBrowserCompat$MediaBrowserImplApi21$4(this, mediaBrowserCompat$SearchCallback, str, bundle));
            return;
        }
        try {
            this.mServiceBinderWrapper.search(str, bundle, new MediaBrowserCompat$SearchResultReceiver(str, bundle, mediaBrowserCompat$SearchCallback, this.mHandler), this.mCallbacksMessenger);
        } catch (RemoteException unused) {
            this.mHandler.post(new MediaBrowserCompat$MediaBrowserImplApi21$5(this, mediaBrowserCompat$SearchCallback, str, bundle));
        }
    }

    @Override // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
    public void sendCustomAction(String str, Bundle bundle, MediaBrowserCompat$CustomActionCallback mediaBrowserCompat$CustomActionCallback) {
        if (!isConnected()) {
            kt1.a("Cannot send a custom action (", str, ") with extras ", bundle, " because the browser is not connected to the service.");
            return;
        }
        if (this.mServiceBinderWrapper == null && mediaBrowserCompat$CustomActionCallback != null) {
            this.mHandler.post(new MediaBrowserCompat$MediaBrowserImplApi21$6(this, mediaBrowserCompat$CustomActionCallback, str, bundle));
        }
        try {
            this.mServiceBinderWrapper.sendCustomAction(str, bundle, new MediaBrowserCompat$CustomActionResultReceiver(str, bundle, mediaBrowserCompat$CustomActionCallback, this.mHandler), this.mCallbacksMessenger);
        } catch (RemoteException unused) {
            Objects.toString(bundle);
            if (mediaBrowserCompat$CustomActionCallback != null) {
                this.mHandler.post(new MediaBrowserCompat$MediaBrowserImplApi21$7(this, mediaBrowserCompat$CustomActionCallback, str, bundle));
            }
        }
    }

    @Override // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
    public void subscribe(String str, Bundle bundle, MediaBrowserCompat$SubscriptionCallback mediaBrowserCompat$SubscriptionCallback) {
        MediaBrowserCompat$Subscription mediaBrowserCompat$Subscription = (MediaBrowserCompat$Subscription) this.mSubscriptions.get(str);
        if (mediaBrowserCompat$Subscription == null) {
            mediaBrowserCompat$Subscription = new MediaBrowserCompat$Subscription();
            this.mSubscriptions.put(str, mediaBrowserCompat$Subscription);
        }
        mediaBrowserCompat$SubscriptionCallback.setSubscription(mediaBrowserCompat$Subscription);
        Bundle bundle2 = bundle == null ? null : new Bundle(bundle);
        mediaBrowserCompat$Subscription.putCallback(bundle2, mediaBrowserCompat$SubscriptionCallback);
        MediaBrowserCompat$ServiceBinderWrapper mediaBrowserCompat$ServiceBinderWrapper = this.mServiceBinderWrapper;
        if (mediaBrowserCompat$ServiceBinderWrapper == null) {
            this.mBrowserFwk.subscribe(str, mediaBrowserCompat$SubscriptionCallback.mSubscriptionCallbackFwk);
        } else {
            try {
                mediaBrowserCompat$ServiceBinderWrapper.addSubscription(str, mediaBrowserCompat$SubscriptionCallback.mToken, bundle2, this.mCallbacksMessenger);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
    public void unsubscribe(String str, MediaBrowserCompat$SubscriptionCallback mediaBrowserCompat$SubscriptionCallback) {
        MediaBrowserCompat$Subscription mediaBrowserCompat$Subscription = (MediaBrowserCompat$Subscription) this.mSubscriptions.get(str);
        if (mediaBrowserCompat$Subscription == null) {
            return;
        }
        MediaBrowserCompat$ServiceBinderWrapper mediaBrowserCompat$ServiceBinderWrapper = this.mServiceBinderWrapper;
        if (mediaBrowserCompat$ServiceBinderWrapper != null) {
            try {
                if (mediaBrowserCompat$SubscriptionCallback == null) {
                    mediaBrowserCompat$ServiceBinderWrapper.removeSubscription(str, null, this.mCallbacksMessenger);
                } else {
                    List<MediaBrowserCompat$SubscriptionCallback> callbacks = mediaBrowserCompat$Subscription.getCallbacks();
                    List<Bundle> optionsList = mediaBrowserCompat$Subscription.getOptionsList();
                    for (int size = callbacks.size() - 1; size >= 0; size--) {
                        if (callbacks.get(size) == mediaBrowserCompat$SubscriptionCallback) {
                            this.mServiceBinderWrapper.removeSubscription(str, mediaBrowserCompat$SubscriptionCallback.mToken, this.mCallbacksMessenger);
                            callbacks.remove(size);
                            optionsList.remove(size);
                        }
                    }
                }
            } catch (RemoteException unused) {
            }
        } else if (mediaBrowserCompat$SubscriptionCallback == null) {
            this.mBrowserFwk.unsubscribe(str);
        } else {
            List<MediaBrowserCompat$SubscriptionCallback> callbacks2 = mediaBrowserCompat$Subscription.getCallbacks();
            List<Bundle> optionsList2 = mediaBrowserCompat$Subscription.getOptionsList();
            for (int size2 = callbacks2.size() - 1; size2 >= 0; size2--) {
                if (callbacks2.get(size2) == mediaBrowserCompat$SubscriptionCallback) {
                    callbacks2.remove(size2);
                    optionsList2.remove(size2);
                }
            }
            if (callbacks2.size() == 0) {
                this.mBrowserFwk.unsubscribe(str);
            }
        }
        if (mediaBrowserCompat$Subscription.isEmpty() || mediaBrowserCompat$SubscriptionCallback == null) {
            this.mSubscriptions.remove(str);
        }
    }

    @Override // android.support.v4.media.MediaBrowserCompat$MediaBrowserServiceCallbackImpl
    public void onConnectionFailed(Messenger messenger) {
    }

    @Override // android.support.v4.media.MediaBrowserCompat$ConnectionCallback$ConnectionCallbackInternal
    public void onConnectionFailed() {
    }

    @Override // android.support.v4.media.MediaBrowserCompat$MediaBrowserServiceCallbackImpl
    public void onServiceConnected(Messenger messenger, String str, MediaSessionCompat$Token mediaSessionCompat$Token, Bundle bundle) {
    }
}
