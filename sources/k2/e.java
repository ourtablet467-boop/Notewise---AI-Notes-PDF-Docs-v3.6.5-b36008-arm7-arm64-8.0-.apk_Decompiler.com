package k2;

import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.graphics.BlendMode;
import android.graphics.Insets;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.ColorStateListDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.media.MediaCodecInfo;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.util.Log;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil$DecoderQueryException;
import androidx.work.impl.foreground.SystemForegroundService;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.util.Arrays;
import java.util.List;
import na.ze;
import oa.rc;
import uc.e5;
import uc.w3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public static void a(AudioAttributes.Builder builder) {
        builder.setHapticChannelsMuted(true);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0086  */
    public static int b(MediaCodecInfo.VideoCapabilities videoCapabilities, int i11, int i12, double d11) {
        boolean z5;
        int i13;
        List<MediaCodecInfo.VideoCapabilities.PerformancePoint> supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints();
        if (supportedPerformancePoints != null && !supportedPerformancePoints.isEmpty()) {
            MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint = new MediaCodecInfo.VideoCapabilities.PerformancePoint(i11, i12, (int) d11);
            int i14 = 0;
            while (true) {
                z5 = true;
                if (i14 >= supportedPerformancePoints.size()) {
                    i13 = 1;
                    break;
                }
                if (y2.i.c(supportedPerformancePoints.get(i14)).covers(performancePoint)) {
                    i13 = 2;
                    break;
                }
                i14++;
            }
            if (i13 == 1 && rc.f32339a == null) {
                int i15 = Build.VERSION.SDK_INT;
                if (i15 < 37) {
                    int iE = e(true);
                    if (i15 >= 35) {
                        if (iE == 1) {
                        }
                    } else if (e(false) != 2 || iE == 1) {
                    }
                    rc.f32339a = Boolean.valueOf(z5);
                    if (z5) {
                    }
                }
                z5 = false;
                rc.f32339a = Boolean.valueOf(z5);
                if (z5) {
                }
            }
            return i13;
        }
        return 0;
    }

    public static Drawable c(Drawable drawable, Drawable drawable2, int i11, int i12) {
        if (drawable == null) {
            return drawable2;
        }
        if (drawable2 == null) {
            return drawable;
        }
        if (i11 == -1 && (i11 = drawable2.getIntrinsicWidth()) == -1) {
            i11 = drawable.getIntrinsicWidth();
        }
        if (i12 == -1 && (i12 = drawable2.getIntrinsicHeight()) == -1) {
            i12 = drawable.getIntrinsicHeight();
        }
        if (i11 > drawable.getIntrinsicWidth() || i12 > drawable.getIntrinsicHeight()) {
            float f10 = i11 / i12;
            if (f10 >= drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight()) {
                int intrinsicWidth = drawable.getIntrinsicWidth();
                i12 = (int) (intrinsicWidth / f10);
                i11 = intrinsicWidth;
            } else {
                i12 = drawable.getIntrinsicHeight();
                i11 = (int) (f10 * i12);
            }
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{drawable, drawable2});
        layerDrawable.setLayerSize(1, i11, i12);
        layerDrawable.setLayerGravity(1, 17);
        return layerDrawable;
    }

    public static Drawable d(Drawable drawable, ColorStateList colorStateList, PorterDuff.Mode mode) {
        Drawable drawableMutate = drawable;
        if (drawableMutate == null) {
            return null;
        }
        if (colorStateList != null) {
            drawableMutate = drawableMutate.mutate();
            if (mode != null) {
                drawableMutate.setTintMode(mode);
            }
        }
        return drawableMutate;
    }

    public static int e(boolean z5) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        List<MediaCodecInfo.VideoCapabilities.PerformancePoint> supportedPerformancePoints;
        try {
            s sVar = new s();
            sVar.f25591n = i0.o("video/avc");
            t tVar = new t(sVar);
            String str = tVar.f25634o;
            if (str != null) {
                List listE = y2.s.e(str, z5, false);
                String strC = y2.s.c(tVar);
                List listE2 = strC == null ? w3.f41348e : y2.s.e(strC, z5, false);
                uc.c1 c1VarK = uc.f1.k();
                c1VarK.f(listE);
                c1VarK.f(listE2);
                uc.f1 f1VarG = c1VarK.g();
                for (int i11 = 0; i11 < f1VarG.size(); i11++) {
                    if (((y2.n) f1VarG.get(i11)).f45878d != null && (videoCapabilities = ((y2.n) f1VarG.get(i11)).f45878d.getVideoCapabilities()) != null && (supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints()) != null && !supportedPerformancePoints.isEmpty()) {
                        MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint = new MediaCodecInfo.VideoCapabilities.PerformancePoint(1280, 720, 60);
                        for (int i12 = 0; i12 < supportedPerformancePoints.size(); i12++) {
                            if (y2.i.c(supportedPerformancePoints.get(i12)).covers(performancePoint)) {
                                return 2;
                            }
                        }
                        return 1;
                    }
                }
            }
        } catch (MediaCodecUtil$DecoderQueryException unused) {
        }
        return 0;
    }

    public static int[] f(int[] iArr) {
        for (int i11 = 0; i11 < iArr.length; i11++) {
            int i12 = iArr[i11];
            if (i12 == 16842912) {
                return iArr;
            }
            if (i12 == 0) {
                int[] iArr2 = (int[]) iArr.clone();
                iArr2[i11] = 16842912;
                return iArr2;
            }
        }
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length + 1);
        iArrCopyOf[iArr.length] = 16842912;
        return iArrCopyOf;
    }

    public static ColorStateList g(Drawable drawable) {
        if (drawable instanceof ColorDrawable) {
            return ColorStateList.valueOf(((ColorDrawable) drawable).getColor());
        }
        if (Build.VERSION.SDK_INT < 29 || !(drawable instanceof ColorStateListDrawable)) {
            return null;
        }
        return ((ColorStateListDrawable) drawable).getColorStateList();
    }

    public static uc.f1 h(g gVar) {
        uc.c1 c1VarK = uc.f1.k();
        e5 e5VarG = t2.b.f39524h.keySet().iterator();
        while (true) {
            while (true) {
                if (!e5VarG.hasNext()) {
                    c1VarK.d(2);
                    return c1VarK.g();
                }
                Integer num = (Integer) e5VarG.next();
                int iIntValue = num.intValue();
                if (Build.VERSION.SDK_INT >= n2.d0.p(iIntValue)) {
                    if (AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(iIntValue).setSampleRate(48000).build(), gVar.a())) {
                        c1VarK.d(num);
                    }
                }
            }
        }
    }

    public static int i(int i11, int i12, g gVar) {
        for (int i13 = 10; i13 > 0; i13--) {
            int iQ = n2.d0.q(i13);
            if (iQ != 0 && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i11).setSampleRate(i12).setChannelMask(iQ).build(), gVar.a())) {
                return i13;
            }
        }
        return 0;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void j(Context context) {
        boolean z5;
        ApplicationInfo applicationInfo;
        Bundle bundle;
        if (ze.a(context).getBoolean("proxy_notification_initialized", false)) {
            return;
        }
        try {
            Context applicationContext = context.getApplicationContext();
            PackageManager packageManager = applicationContext.getPackageManager();
            z5 = (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(applicationContext.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_notification_delegation_enabled")) ? true : applicationInfo.metaData.getBoolean("firebase_messaging_notification_delegation_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
        }
        if (Build.VERSION.SDK_INT < 29) {
            Tasks.forResult(null);
            return;
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        try {
            if (Binder.getCallingUid() == context.getApplicationInfo().uid) {
                SharedPreferences.Editor editorEdit = ze.a(context).edit();
                editorEdit.putBoolean("proxy_notification_initialized", true);
                editorEdit.apply();
                NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
                if (z5) {
                    notificationManager.setNotificationDelegate("com.google.android.gms");
                } else if ("com.google.android.gms".equals(notificationManager.getNotificationDelegate())) {
                    notificationManager.setNotificationDelegate(null);
                }
                taskCompletionSource.trySetResult(null);
                taskCompletionSource.getTask();
            }
            context.getPackageName();
            taskCompletionSource.trySetResult(null);
            taskCompletionSource.getTask();
        } catch (Throwable th2) {
            taskCompletionSource.trySetResult(null);
            throw th2;
        }
    }

    public static boolean k() {
        return Trace.isEnabled();
    }

    public static boolean l(Context context) {
        if (Build.VERSION.SDK_INT < 29) {
            Log.isLoggable("FirebaseMessaging", 3);
            return false;
        }
        if (Binder.getCallingUid() != context.getApplicationInfo().uid) {
            context.getPackageName();
            return false;
        }
        if (!"com.google.android.gms".equals(((NotificationManager) context.getSystemService(NotificationManager.class)).getNotificationDelegate())) {
            return false;
        }
        Log.isLoggable("FirebaseMessaging", 3);
        return true;
    }

    public static Object m(int i11) {
        switch (z.d.e(i11)) {
            case 0:
                return BlendMode.CLEAR;
            case 1:
                return BlendMode.SRC;
            case 2:
                return BlendMode.DST;
            case 3:
                return BlendMode.SRC_OVER;
            case 4:
                return BlendMode.DST_OVER;
            case 5:
                return BlendMode.SRC_IN;
            case 6:
                return BlendMode.DST_IN;
            case 7:
                return BlendMode.SRC_OUT;
            case 8:
                return BlendMode.DST_OUT;
            case 9:
                return BlendMode.SRC_ATOP;
            case 10:
                return BlendMode.DST_ATOP;
            case 11:
                return BlendMode.XOR;
            case 12:
                return BlendMode.PLUS;
            case 13:
                return BlendMode.MODULATE;
            case 14:
                return BlendMode.SCREEN;
            case 15:
                return BlendMode.OVERLAY;
            case 16:
                return BlendMode.DARKEN;
            case 17:
                return BlendMode.LIGHTEN;
            case 18:
                return BlendMode.COLOR_DODGE;
            case 19:
                return BlendMode.COLOR_BURN;
            case 20:
                return BlendMode.HARD_LIGHT;
            case 21:
                return BlendMode.SOFT_LIGHT;
            case 22:
                return BlendMode.DIFFERENCE;
            case 23:
                return BlendMode.EXCLUSION;
            case 24:
                return BlendMode.MULTIPLY;
            case 25:
                return BlendMode.HUE;
            case 26:
                return BlendMode.SATURATION;
            case 27:
                return BlendMode.COLOR;
            case 28:
                return BlendMode.LUMINOSITY;
            default:
                return null;
        }
    }

    public static Insets n(int i11, int i12, int i13, int i14) {
        return Insets.of(i11, i12, i13, i14);
    }

    public static void o(AudioAttributes.Builder builder) {
        builder.setAllowedCapturePolicy(1);
    }

    public static void p(Paint paint, Object obj) {
        paint.setBlendMode((BlendMode) obj);
    }

    public static void q(Outline outline, Path path) {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 30) {
            pb.b.a(outline, path);
        } else if (i11 >= 29) {
            try {
                pb.a.a(outline, path);
            } catch (IllegalArgumentException unused) {
            }
        } else {
            if (path.isConvex()) {
                pb.a.a(outline, path);
            }
        }
    }

    public static void r(SystemForegroundService systemForegroundService, int i11, Notification notification, int i12) {
        systemForegroundService.startForeground(i11, notification, i12);
    }

    public static void s(SystemForegroundService systemForegroundService, int i11, Notification notification, int i12) {
        try {
            systemForegroundService.startForeground(i11, notification, i12);
        } catch (ForegroundServiceStartNotAllowedException unused) {
            h6.z zVarA = h6.z.a();
            int i13 = SystemForegroundService.f1327f;
            zVarA.getClass();
        } catch (SecurityException unused2) {
            h6.z zVarA2 = h6.z.a();
            int i14 = SystemForegroundService.f1327f;
            zVarA2.getClass();
        }
    }
}
