package com.vivo.penengine.impl;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class VivoStylusManagerImpl implements VivoStylusGestureManagerImpl.OnGestureCallback {
    private static final String TAG = "VivoStylusManagerImpl";
    private static volatile VivoStylusManagerImpl instance;
    private final Context mContext;
    private boolean mIsInitialized;

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public enum STYLUS_WRITING_VIBRATE_TYPE {
        OFF,
        TYPE_1,
        TYPE_2;

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object obj) {
            return compareTo((Enum) obj);
        }
    }

    private VivoStylusManagerImpl(Context context) {
        this.mContext = context.getApplicationContext();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static VivoStylusManagerImpl getInstance(Context context) {
        if (instance == null) {
            synchronized (VivoStylusManagerImpl.class) {
                try {
                    if (instance == null) {
                        instance = new VivoStylusManagerImpl(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return instance;
    }

    public void destroy() {
        EngineLog.d(TAG, "destroy: init=" + this.mIsInitialized);
        if (this.mIsInitialized) {
            VivoStylusGestureManagerImpl.getInstance(this.mContext).unregisterGestureCallback(this);
            this.mIsInitialized = false;
        }
    }

    public void enableWritingVibrate(boolean z5) {
        if (this.mIsInitialized) {
            VivoStylusGestureManagerImpl.getInstance(this.mContext).writingVibrate(z5, STYLUS_WRITING_VIBRATE_TYPE.TYPE_2.ordinal());
        }
    }

    public void init() {
        VivoStylusGestureManagerImpl.getInstance(this.mContext).registerGestureCallback(this);
        this.mIsInitialized = true;
        EngineLog.d(TAG, "init");
    }

    @Override // com.vivo.penengine.impl.VivoStylusGestureManagerImpl.OnGestureCallback
    public boolean onGesture(int i11) {
        return false;
    }
}
