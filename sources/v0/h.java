package v0;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.view.InputDevice;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f41830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f41831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public VelocityTracker f41832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f41833d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f41834e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f41835f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f41836g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f41837h = {Integer.MAX_VALUE, 0};

    public h(Context context, i iVar) {
        this.f41830a = context;
        this.f41831b = iVar;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0087  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:83:0x017f  */
    public final void a(MotionEvent motionEvent, int i11) {
        int i12;
        int i13;
        int scaledMinimumFlingVelocity;
        int scaledMaximumFlingVelocity;
        boolean z5;
        float f10;
        float yVelocity;
        long j11;
        float fSqrt;
        float f11;
        int source = motionEvent.getSource();
        int deviceId = motionEvent.getDeviceId();
        int i14 = this.f41835f;
        int[] iArr = this.f41837h;
        if (i14 == source && this.f41836g == deviceId && this.f41834e == i11) {
            z5 = false;
            i12 = 1;
            i13 = 0;
        } else {
            Context context = this.f41830a;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            int deviceId2 = motionEvent.getDeviceId();
            int source2 = motionEvent.getSource();
            i12 = 1;
            int i15 = Build.VERSION.SDK_INT;
            i13 = 0;
            if (i15 >= 34) {
                scaledMinimumFlingVelocity = e.a.g(viewConfiguration, deviceId2, i11, source2);
            } else {
                InputDevice device = InputDevice.getDevice(deviceId2);
                if (device == null || device.getMotionRange(i11, source2) == null) {
                    scaledMinimumFlingVelocity = Integer.MAX_VALUE;
                } else {
                    Resources resources = context.getResources();
                    int identifier = (source2 == 4194304 && i11 == 26) ? resources.getIdentifier("config_viewMinRotaryEncoderFlingVelocity", "dimen", "android") : -1;
                    Objects.requireNonNull(viewConfiguration);
                    if (identifier == -1) {
                        scaledMinimumFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
                    } else if (identifier == 0 || (scaledMinimumFlingVelocity = resources.getDimensionPixelSize(identifier)) < 0) {
                        scaledMinimumFlingVelocity = Integer.MAX_VALUE;
                    }
                }
            }
            iArr[0] = scaledMinimumFlingVelocity;
            int deviceId3 = motionEvent.getDeviceId();
            int source3 = motionEvent.getSource();
            if (i15 >= 34) {
                scaledMaximumFlingVelocity = e.a.f(viewConfiguration, deviceId3, i11, source3);
            } else {
                InputDevice device2 = InputDevice.getDevice(deviceId3);
                if (device2 == null || device2.getMotionRange(i11, source3) == null) {
                    scaledMaximumFlingVelocity = Integer.MIN_VALUE;
                } else {
                    Resources resources2 = context.getResources();
                    int identifier2 = (source3 == 4194304 && i11 == 26) ? resources2.getIdentifier("config_viewMaxRotaryEncoderFlingVelocity", "dimen", "android") : -1;
                    Objects.requireNonNull(viewConfiguration);
                    if (identifier2 == -1) {
                        scaledMaximumFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
                    } else if (identifier2 == 0 || (scaledMaximumFlingVelocity = resources2.getDimensionPixelSize(identifier2)) < 0) {
                        scaledMaximumFlingVelocity = Integer.MIN_VALUE;
                    }
                }
            }
            iArr[1] = scaledMaximumFlingVelocity;
            this.f41835f = source;
            this.f41836g = deviceId;
            this.f41834e = i11;
            z5 = true;
        }
        if (iArr[i13] == Integer.MAX_VALUE) {
            VelocityTracker velocityTracker = this.f41832c;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f41832c = null;
                return;
            }
            return;
        }
        if (this.f41832c == null) {
            this.f41832c = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker2 = this.f41832c;
        Map map = a0.f41790a;
        velocityTracker2.addMovement(motionEvent);
        float f12 = 0.0f;
        int i16 = 20;
        if (Build.VERSION.SDK_INT < 34 && motionEvent.getSource() == 4194304) {
            Map map2 = a0.f41790a;
            if (!map2.containsKey(velocityTracker2)) {
                map2.put(velocityTracker2, new b0());
            }
            b0 b0Var = (b0) map2.get(velocityTracker2);
            long[] jArr = b0Var.f41798b;
            long eventTime = motionEvent.getEventTime();
            if (b0Var.f41800d != 0 && eventTime - jArr[b0Var.f41801e] > 40) {
                b0Var.f41800d = i13;
                b0Var.f41799c = 0.0f;
            }
            int i17 = (b0Var.f41801e + 1) % 20;
            b0Var.f41801e = i17;
            int i18 = b0Var.f41800d;
            if (i18 != 20) {
                b0Var.f41800d = i18 + 1;
            }
            b0Var.f41797a[i17] = motionEvent.getAxisValue(26);
            jArr[b0Var.f41801e] = eventTime;
        }
        velocityTracker2.computeCurrentVelocity(1000, Float.MAX_VALUE);
        b0 b0Var2 = (b0) a0.f41790a.get(velocityTracker2);
        if (b0Var2 != null) {
            float[] fArr = b0Var2.f41797a;
            long[] jArr2 = b0Var2.f41798b;
            int i19 = b0Var2.f41800d;
            if (i19 < 2) {
                fSqrt = 0.0f;
                f10 = 0.0f;
            } else {
                int i21 = b0Var2.f41801e;
                int i22 = ((i21 + 20) - (i19 - 1)) % 20;
                long j12 = jArr2[i21];
                while (true) {
                    j11 = jArr2[i22];
                    if (j12 - j11 <= 100) {
                        break;
                    }
                    b0Var2.f41800d--;
                    i22 = (i22 + 1) % 20;
                }
                int i23 = b0Var2.f41800d;
                if (i23 < 2) {
                    fSqrt = 0.0f;
                    f10 = 0.0f;
                } else if (i23 == 2) {
                    int i24 = (i22 + 1) % 20;
                    long j13 = jArr2[i24];
                    if (j11 == j13) {
                        fSqrt = 0.0f;
                        f10 = 0.0f;
                    } else {
                        fSqrt = fArr[i24] / (j13 - j11);
                        f10 = 0.0f;
                    }
                } else {
                    float fAbs = 0.0f;
                    int i25 = 0;
                    int i26 = 0;
                    while (true) {
                        if (i25 >= b0Var2.f41800d - 1) {
                            break;
                        }
                        int i27 = i25 + i22;
                        long j14 = jArr2[i27 % 20];
                        int i28 = (i27 + 1) % i16;
                        if (jArr2[i28] == j14) {
                            f11 = f12;
                        } else {
                            i26++;
                            f11 = f12;
                            float fSqrt2 = (fAbs < f12 ? -1.0f : 1.0f) * ((float) Math.sqrt(Math.abs(fAbs) * 2.0f));
                            float f13 = fArr[i28] / (jArr2[i28] - j14);
                            fAbs += Math.abs(f13) * (f13 - fSqrt2);
                            if (i26 == i12) {
                                fAbs *= 0.5f;
                            }
                        }
                        i25++;
                        f12 = f11;
                        i16 = 20;
                        i12 = 1;
                    }
                    f10 = f12;
                    fSqrt = (fAbs < f10 ? -1.0f : 1.0f) * ((float) Math.sqrt(Math.abs(fAbs) * 2.0f));
                }
            }
            float f14 = fSqrt * 1000;
            b0Var2.f41799c = f14;
            if (f14 < (-Math.abs(Float.MAX_VALUE))) {
                b0Var2.f41799c = -Math.abs(Float.MAX_VALUE);
            } else if (b0Var2.f41799c > Math.abs(Float.MAX_VALUE)) {
                b0Var2.f41799c = Math.abs(Float.MAX_VALUE);
            }
        } else {
            f10 = 0.0f;
        }
        if (Build.VERSION.SDK_INT >= 34) {
            yVelocity = e.a.c(velocityTracker2, i11);
        } else if (i11 == 0) {
            yVelocity = velocityTracker2.getXVelocity();
        } else if (i11 == 1) {
            yVelocity = velocityTracker2.getYVelocity();
        } else {
            b0 b0Var3 = (b0) a0.f41790a.get(velocityTracker2);
            yVelocity = (b0Var3 == null || i11 != 26) ? f10 : b0Var3.f41799c;
        }
        i iVar = this.f41831b;
        float fT = iVar.t() * yVelocity;
        float fSignum = Math.signum(fT);
        if (z5 || (fSignum != Math.signum(this.f41833d) && fSignum != f10)) {
            iVar.u();
        }
        if (Math.abs(fT) < iArr[0]) {
            return;
        }
        int i29 = iArr[1];
        float fMax = Math.max(-i29, Math.min(fT, i29));
        this.f41833d = iVar.j(fMax) ? fMax : f10;
    }
}
