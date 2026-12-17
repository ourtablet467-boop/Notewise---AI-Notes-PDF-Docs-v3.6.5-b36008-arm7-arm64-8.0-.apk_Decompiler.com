package e6;

import a2.b;
import android.graphics.Rect;
import kotlin.jvm.internal.Intrinsics;
import s.f;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17799b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f17800c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f17801d;

    static {
        new a(0, 0, 0, 0);
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public a(int i11, int i12, int i13, int i14) {
        this.f17798a = i11;
        this.f17799b = i12;
        this.f17800c = i13;
        this.f17801d = i14;
        if (i11 > i13) {
            throw new IllegalArgumentException(b.e(i11, "Left must be less than or equal to right, left: ", i13, ", right: ").toString());
        }
        if (i12 > i14) {
            throw new IllegalArgumentException(b.e(i12, "top must be less than or equal to bottom, top: ", i14, ", bottom: ").toString());
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(a.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.window.core.Bounds");
        a aVar = (a) obj;
        if (this.f17798a == aVar.f17798a && this.f17799b == aVar.f17799b && this.f17800c == aVar.f17800c && this.f17801d == aVar.f17801d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.f17798a * 31) + this.f17799b) * 31) + this.f17800c) * 31) + this.f17801d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        f.v(a.class, sb2, " { [");
        sb2.append(this.f17798a);
        sb2.append(',');
        sb2.append(this.f17799b);
        sb2.append(',');
        sb2.append(this.f17800c);
        sb2.append(',');
        return b.g(this.f17801d, "] }", sb2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(Rect rect) {
        this(rect.left, rect.top, rect.right, rect.bottom);
        Intrinsics.checkNotNullParameter(rect, "rect");
    }
}
