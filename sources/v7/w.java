package v7;

import android.os.Build;
import android.util.Log;
import com.huawei.hms.mlkit.common.internal.client.HttpClientUtils;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f42380e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final boolean f42381f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final File f42382g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile w f42383h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f42385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f42386c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f42387d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f42384a = HttpClientUtils.TIMEOUT_SECONDS;

    static {
        int i11 = Build.VERSION.SDK_INT;
        boolean z5 = false;
        f42380e = i11 < 29;
        if (i11 >= 28) {
            z5 = true;
        }
        f42381f = z5;
        f42382g = new File("/proc/self/fd");
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static w a() {
        if (f42383h == null) {
            synchronized (w.class) {
                try {
                    if (f42383h == null) {
                        f42383h = new w();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f42383h;
    }

    public final int b() {
        if (Build.VERSION.SDK_INT == 28) {
            Iterator it = Arrays.asList("GM1900", "GM1901", "GM1903", "GM1911", "GM1915", "ONEPLUS A3000", "ONEPLUS A3010", "ONEPLUS A5010", "ONEPLUS A5000", "ONEPLUS A3003", "ONEPLUS A6000", "ONEPLUS A6003", "ONEPLUS A6010", "ONEPLUS A6013").iterator();
            while (it.hasNext()) {
                if (Build.MODEL.startsWith((String) it.next())) {
                    return 500;
                }
            }
        }
        return this.f42384a;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x008d  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final boolean c(int i11, int i12, boolean z5, boolean z11) {
        boolean z12;
        if (!z5) {
            Log.isLoggable("HardwareConfig", 2);
            return false;
        }
        if (!f42381f) {
            Log.isLoggable("HardwareConfig", 2);
            return false;
        }
        if (f42380e && !this.f42387d.get()) {
            Log.isLoggable("HardwareConfig", 2);
            return false;
        }
        if (z11) {
            Log.isLoggable("HardwareConfig", 2);
            return false;
        }
        if (i11 < 0 || i12 < 0) {
            Log.isLoggable("HardwareConfig", 2);
            return false;
        }
        synchronized (this) {
            try {
                int i13 = this.f42385b + 1;
                this.f42385b = i13;
                if (i13 >= 50) {
                    this.f42385b = 0;
                    boolean z13 = ((long) f42382g.list().length) < ((long) b());
                    this.f42386c = z13;
                    if (!z13) {
                        Log.isLoggable("Downsampler", 5);
                    }
                }
                z12 = this.f42386c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z12) {
            return true;
        }
        Log.isLoggable("HardwareConfig", 2);
        return false;
    }
}
