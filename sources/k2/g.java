package k2;

import android.media.AudioAttributes;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f25520b = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AudioAttributes f25521a;

    static {
        a.b0(0, 1, 2, 3, 4);
        n2.d0.F(5);
        n2.d0.F(6);
    }

    public final AudioAttributes a() {
        if (this.f25521a == null) {
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(0).setFlags(0).setUsage(1);
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 29) {
                e.o(usage);
                e.a(usage);
            }
            if (i11 >= 32) {
                f.b(usage);
                f.a(usage);
            }
            this.f25521a = usage.build();
        }
        return this.f25521a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g.class != obj.getClass()) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return -436042064;
    }
}
