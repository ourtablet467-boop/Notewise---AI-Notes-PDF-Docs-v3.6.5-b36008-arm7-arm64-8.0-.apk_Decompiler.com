package g6;

import android.os.Build;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ a f20275a = new a();

    static {
        Intrinsics.checkNotNullExpressionValue(b.class.getSimpleName(), "getSimpleName(...)");
    }

    public static b a() {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 30) {
            return d.f20285b;
        }
        if (i11 >= 29) {
            return c.f20279e;
        }
        return i11 >= 28 ? c.f20278d : c.f20277c;
    }
}
