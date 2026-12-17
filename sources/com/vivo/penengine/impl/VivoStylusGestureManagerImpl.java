package com.vivo.penengine.impl;

import a2.b;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.provider.Settings;
import com.vivo.bluetoothpen.IBluetoothPenCallback;
import com.vivo.bluetoothpen.OnPenStateListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class VivoStylusGestureManagerImpl {
    private static final int FILM_STATE_DOUBLE_CLICK = 3;
    private static final String STYLUS_HAPTIC_FEEDBACK_GESTURE_SWITCH = "vivo_stylus_haptic_feedback_gesture_switch";
    private static final int STYLUS_HAPTIC_FEEDBACK_GESTURE_SWITCH_OFF = 0;
    private static final int STYLUS_HAPTIC_FEEDBACK_GESTURE_SWITCH_ON = 1;
    private static final int STYLUS_PRIMARY_BUTTON_CLICK = 33;
    private static final int STYLUS_SECONDLY_BUTTON_CLICK = 34;
    private static final int STYLUS_WRITING_VIBRATE_INTENSITY_NORMAL = 128;
    private static final int STYLUS_WRITING_VIBRATE_INTENSITY_STRONG = 160;
    private static final int STYLUS_WRITING_VIBRATE_INTENSITY_WEAK = 96;
    private static final String STYLUS_WRITING_VIBRATE_STRENGTH_LEVEL = "vivo_stylus_haptic_feedback_write_select_level";
    private static final int STYLUS_WRITING_VIBRATE_STRENGTH_LEVEL_NORMAL = 2;
    private static final int STYLUS_WRITING_VIBRATE_STRENGTH_LEVEL_OFF = 0;
    private static final int STYLUS_WRITING_VIBRATE_STRENGTH_LEVEL_STRONG = 3;
    private static final int STYLUS_WRITING_VIBRATE_STRENGTH_LEVEL_WEAK = 1;
    private static final String STYLUS_WRITING_VIBRATE_SWITCH = "vivo_stylus_haptic_feedback_write_switch";
    private static final int STYLUS_WRITING_VIBRATE_SWITCH_OFF = 0;
    private static final int STYLUS_WRITING_VIBRATE_SWITCH_ON = 1;
    private static final String TAG = "VivoStylusGestureManagerImpl";
    private static volatile VivoStylusGestureManagerImpl instance;
    private final Context mContext;
    private boolean mHasBond;
    private IBluetoothPenCallback mIBluetoothPenCallback;
    private final List<OnGestureCallback> mGestureCallbackList = new ArrayList();
    private final Handler mMainHandler = new Handler(Looper.getMainLooper());
    private final ServiceConnection mServiceConnection = new ServiceConnection() { // from class: com.vivo.penengine.impl.VivoStylusGestureManagerImpl.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            VivoStylusGestureManagerImpl.this.mHasBond = true;
            try {
                VivoStylusGestureManagerImpl.this.mIBluetoothPenCallback = IBluetoothPenCallback.Stub.asInterface(iBinder);
                VivoStylusGestureManagerImpl.this.mIBluetoothPenCallback.registerPenStateListener(VivoStylusGestureManagerImpl.this.mPenStateListener);
                EngineLog.d(VivoStylusGestureManagerImpl.TAG, "onServiceConnected success");
            } catch (Exception e10) {
                EngineLog.e(VivoStylusGestureManagerImpl.TAG, "onServiceConnected error", e10);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            VivoStylusGestureManagerImpl.this.mIBluetoothPenCallback = null;
            VivoStylusGestureManagerImpl.this.mHasBond = false;
            EngineLog.d(VivoStylusGestureManagerImpl.TAG, "onServiceDisconnected");
            VivoStylusGestureManagerImpl.this.bindServiceIfNeed();
        }
    };
    private final OnPenStateListener mPenStateListener = new AnonymousClass2();
    private final Application.ActivityLifecycleCallbacks mActivityLifecycleCallbacks = new Application.ActivityLifecycleCallbacks() { // from class: com.vivo.penengine.impl.VivoStylusGestureManagerImpl.3
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            EngineLog.d(VivoStylusGestureManagerImpl.TAG, "pause activity->" + activity);
            try {
                if (VivoStylusGestureManagerImpl.this.mIBluetoothPenCallback != null) {
                    VivoStylusGestureManagerImpl.this.mIBluetoothPenCallback.unregisterPenStateListener(VivoStylusGestureManagerImpl.this.mPenStateListener);
                }
            } catch (Exception e10) {
                EngineLog.e(VivoStylusGestureManagerImpl.TAG, "unregisterPenStateListener error", e10);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            EngineLog.d(VivoStylusGestureManagerImpl.TAG, "resume activity->" + activity);
            try {
                if (VivoStylusGestureManagerImpl.this.mIBluetoothPenCallback != null) {
                    VivoStylusGestureManagerImpl.this.mIBluetoothPenCallback.registerPenStateListener(VivoStylusGestureManagerImpl.this.mPenStateListener);
                }
            } catch (Exception e10) {
                EngineLog.e(VivoStylusGestureManagerImpl.TAG, "registerPenStateListener error", e10);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    };
    private boolean mNeedRebind = true;

    /* JADX INFO: renamed from: com.vivo.penengine.impl.VivoStylusGestureManagerImpl$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public class AnonymousClass2 extends OnPenStateListener.Stub {
        public AnonymousClass2() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onFilmStateChange$0() {
            VivoStylusGestureManagerImpl.this.processDoubleClick();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onFilmStateChange$1() {
            VivoStylusGestureManagerImpl.this.processClick(true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onFilmStateChange$2() {
            VivoStylusGestureManagerImpl.this.processClick(false);
        }

        @Override // com.vivo.bluetoothpen.OnPenStateListener
        public void onFilmStateChange(int i11) {
            StringBuilder sbM = b.m(i11, "onFilmStateChange: state=", ", listener size=");
            sbM.append(VivoStylusGestureManagerImpl.this.mGestureCallbackList.size());
            EngineLog.d(VivoStylusGestureManagerImpl.TAG, sbM.toString());
            if (VivoStylusGestureManagerImpl.this.mGestureCallbackList.size() == 0) {
                return;
            }
            if (i11 == 3) {
                final int i12 = 0;
                VivoStylusGestureManagerImpl.this.mMainHandler.post(new Runnable(this) { // from class: com.vivo.penengine.impl.a

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ VivoStylusGestureManagerImpl.AnonymousClass2 f14912c;

                    {
                        this.f14912c = this;
                    }

                    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i12) {
                            case 0:
                                this.f14912c.lambda$onFilmStateChange$0();
                                break;
                            case 1:
                                this.f14912c.lambda$onFilmStateChange$1();
                                break;
                            default:
                                this.f14912c.lambda$onFilmStateChange$2();
                                break;
                        }
                    }
                });
            } else if (i11 == VivoStylusGestureManagerImpl.STYLUS_PRIMARY_BUTTON_CLICK) {
                final int i13 = 1;
                VivoStylusGestureManagerImpl.this.mMainHandler.post(new Runnable(this) { // from class: com.vivo.penengine.impl.a

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ VivoStylusGestureManagerImpl.AnonymousClass2 f14912c;

                    {
                        this.f14912c = this;
                    }

                    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i13) {
                            case 0:
                                this.f14912c.lambda$onFilmStateChange$0();
                                break;
                            case 1:
                                this.f14912c.lambda$onFilmStateChange$1();
                                break;
                            default:
                                this.f14912c.lambda$onFilmStateChange$2();
                                break;
                        }
                    }
                });
            } else {
                if (i11 == VivoStylusGestureManagerImpl.STYLUS_SECONDLY_BUTTON_CLICK) {
                    final int i14 = 2;
                    VivoStylusGestureManagerImpl.this.mMainHandler.post(new Runnable(this) { // from class: com.vivo.penengine.impl.a

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ VivoStylusGestureManagerImpl.AnonymousClass2 f14912c;

                        {
                            this.f14912c = this;
                        }

                        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i14) {
                                case 0:
                                    this.f14912c.lambda$onFilmStateChange$0();
                                    break;
                                case 1:
                                    this.f14912c.lambda$onFilmStateChange$1();
                                    break;
                                default:
                                    this.f14912c.lambda$onFilmStateChange$2();
                                    break;
                            }
                        }
                    });
                }
            }
        }

        @Override // com.vivo.bluetoothpen.OnPenStateListener
        public void onIMUCoordinateChange(int i11, int i12) {
        }

        @Override // com.vivo.bluetoothpen.OnPenStateListener
        public void onIMUModeChange(int i11) {
        }

        @Override // com.vivo.bluetoothpen.OnPenStateListener
        public void onMotorModeChange(int i11) {
        }

        @Override // com.vivo.bluetoothpen.OnPenStateListener
        public void onPressureLevelChange(int i11) {
        }

        @Override // com.vivo.bluetoothpen.OnPenStateListener
        public void onPressureStateChange(int i11) {
        }

        @Override // com.vivo.bluetoothpen.OnPenStateListener
        public void onShakeStateChange(int i11) {
        }

        @Override // com.vivo.bluetoothpen.OnPenStateListener
        public void onSoftwareVersionChange(String str) {
        }

        @Override // com.vivo.bluetoothpen.OnPenStateListener
        public void onWorkModeChange(int i11) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public interface OnGestureCallback {
        boolean onGesture(int i11);
    }

    private VivoStylusGestureManagerImpl(Context context) {
        this.mContext = context.getApplicationContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bindServiceIfNeed() {
        EngineLog.d(TAG, "bindServiceIfNeed: mNeedRebind=" + this.mNeedRebind + ", mHasBond=" + this.mHasBond);
        if (this.mNeedRebind) {
            if (this.mHasBond) {
                return;
            }
            EngineLog.d(TAG, "bindServiceIfNeed");
            try {
                Intent intent = new Intent();
                intent.setPackage("com.vivo.penwrite");
                intent.setAction("com.vivo.bluetoothpen.service.BluetoothPenService");
                this.mContext.bindService(intent, this.mServiceConnection, 1);
            } catch (Exception e10) {
                EngineLog.e(TAG, "bindServiceIfNeed error", e10);
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static VivoStylusGestureManagerImpl getInstance(Context context) {
        if (instance == null) {
            synchronized (VivoAlgorithmManagerImpl.class) {
                try {
                    if (instance == null) {
                        instance = new VivoStylusGestureManagerImpl(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return instance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processClick(boolean z5) {
        if (this.mIBluetoothPenCallback == null) {
            return;
        }
        Iterator<OnGestureCallback> it = this.mGestureCallbackList.iterator();
        while (it.hasNext()) {
            EngineLog.d(TAG, "processClick: " + it.next().onGesture(z5 ? 3 : 4));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processDoubleClick() {
        if (this.mIBluetoothPenCallback == null) {
            return;
        }
        Iterator<OnGestureCallback> it = this.mGestureCallbackList.iterator();
        boolean z5 = false;
        loop0: while (true) {
            while (it.hasNext()) {
                if (it.next().onGesture(2) && !z5) {
                    z5 = true;
                }
            }
            break loop0;
        }
        EngineLog.d(TAG, "processDoubleClick: need vibrate=" + z5);
        if (z5) {
            vibrate();
        }
    }

    private void unbindServiceIfNeed() {
        if (this.mGestureCallbackList.size() == 0) {
            EngineLog.d(TAG, "unbindServiceIfNeed");
            try {
                IBluetoothPenCallback iBluetoothPenCallback = this.mIBluetoothPenCallback;
                if (iBluetoothPenCallback != null) {
                    iBluetoothPenCallback.unregisterPenStateListener(this.mPenStateListener);
                }
            } catch (Exception e10) {
                EngineLog.e(TAG, "unregisterPenStateListener error", e10);
            }
            try {
                if (this.mHasBond) {
                    this.mContext.unbindService(this.mServiceConnection);
                }
                this.mIBluetoothPenCallback = null;
            } catch (Exception e11) {
                EngineLog.e(TAG, "unbindServiceIfNeed error", e11);
            }
            this.mHasBond = false;
            this.mNeedRebind = false;
        }
    }

    private void vibrate() {
        if (this.mIBluetoothPenCallback == null) {
            EngineLog.d(TAG, "vibrate: callback is null");
            return;
        }
        if (Settings.Global.getInt(this.mContext.getContentResolver(), STYLUS_HAPTIC_FEEDBACK_GESTURE_SWITCH, 1) == 0) {
            EngineLog.d(TAG, "vibrate: vibrate disable");
            return;
        }
        try {
            this.mIBluetoothPenCallback.vibrate(1, 50, 4);
        } catch (Exception e10) {
            EngineLog.e(TAG, "vibrate error", e10);
        }
    }

    public void registerGestureCallback(OnGestureCallback onGestureCallback) {
        if (onGestureCallback != null && !this.mGestureCallbackList.contains(onGestureCallback)) {
            this.mGestureCallbackList.add(onGestureCallback);
            EngineLog.d(TAG, "registerGestureCallback: list size=" + this.mGestureCallbackList.size());
            if (this.mGestureCallbackList.size() == 1) {
                this.mNeedRebind = true;
            }
            bindServiceIfNeed();
        }
    }

    public void registerLifecycle(Activity activity) {
        if (Build.VERSION.SDK_INT >= 29) {
            activity.registerActivityLifecycleCallbacks(this.mActivityLifecycleCallbacks);
        }
    }

    public void unregisterGestureCallback(OnGestureCallback onGestureCallback) {
        EngineLog.d(TAG, "unregisterGestureCallback: list size=" + this.mGestureCallbackList.size());
        if (onGestureCallback != null) {
            this.mGestureCallbackList.remove(onGestureCallback);
        }
        unbindServiceIfNeed();
    }

    public void unregisterLifecycle(Activity activity) {
        if (Build.VERSION.SDK_INT >= 29) {
            activity.unregisterActivityLifecycleCallbacks(this.mActivityLifecycleCallbacks);
        }
    }

    public void writingVibrate(boolean z5, int i11) {
        if (this.mIBluetoothPenCallback == null) {
            EngineLog.d(TAG, "writingVibrate: callback is null");
            return;
        }
        Context context = this.mContext;
        if (context == null) {
            EngineLog.d(TAG, "writingVibrate: mContext is null");
            return;
        }
        int i12 = 0;
        int i13 = Settings.Global.getInt(context.getContentResolver(), STYLUS_WRITING_VIBRATE_SWITCH, 0);
        EngineLog.i(TAG, "writingVibrate: switch: " + i13);
        if (i13 == 1) {
            i13 = Settings.Global.getInt(this.mContext.getContentResolver(), STYLUS_WRITING_VIBRATE_STRENGTH_LEVEL, 2);
            EngineLog.i(TAG, "writingVibrate: writingVibrateStrengthLevel: " + i13);
        } else {
            EngineLog.d(TAG, "writingVibrate: writing vibrate disable");
        }
        if (z5) {
            if (i13 == 1) {
                i12 = STYLUS_WRITING_VIBRATE_INTENSITY_WEAK;
            } else if (i13 == 2) {
                i12 = 128;
            } else if (i13 == 3) {
                i12 = STYLUS_WRITING_VIBRATE_INTENSITY_STRONG;
            }
        }
        int i14 = i12 | i11;
        try {
            this.mIBluetoothPenCallback.setWritingVibrationIntensity(i14);
            EngineLog.i(TAG, "writingVibrate intensity: " + i14);
        } catch (Exception e10) {
            EngineLog.e(TAG, "writingVibrate error", e10);
        }
    }
}
