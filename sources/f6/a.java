package f6;

import android.graphics.Rect;
import com.huawei.hms.network.embedded.c4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e6.a f18996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f18997b;

    public a(e6.a _bounds, float f10) {
        Intrinsics.checkNotNullParameter(_bounds, "_bounds");
        this.f18996a = _bounds;
        this.f18997b = f10;
    }

    public final Rect a() {
        e6.a aVar = this.f18996a;
        aVar.getClass();
        return new Rect(aVar.f17798a, aVar.f17799b, aVar.f17800c, aVar.f17801d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(a.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.window.layout.WindowMetrics");
        a aVar = (a) obj;
        if (Intrinsics.areEqual(this.f18996a, aVar.f18996a) && this.f18997b == aVar.f18997b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f18997b) + (this.f18996a.hashCode() * 31);
    }

    public final String toString() {
        return "WindowMetrics(_bounds=" + this.f18996a + ", density=" + this.f18997b + c4.f11940l;
    }
}
