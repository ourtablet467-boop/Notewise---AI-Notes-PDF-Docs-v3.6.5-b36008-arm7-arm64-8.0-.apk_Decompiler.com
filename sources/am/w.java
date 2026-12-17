package am;

import android.view.View;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a0 f489d;

    public w(View anchor, q align) {
        a0 type = a0.f396b;
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        p40.s subAnchors = p40.s.f34277b;
        Intrinsics.checkNotNullParameter(subAnchors, "subAnchors");
        Intrinsics.checkNotNullParameter(align, "align");
        Intrinsics.checkNotNullParameter(type, "type");
        this.f486a = anchor;
        this.f487b = subAnchors;
        this.f488c = align;
        this.f489d = type;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof w) {
            w wVar = (w) obj;
            if (Intrinsics.areEqual(this.f486a, wVar.f486a) && Intrinsics.areEqual(this.f487b, wVar.f487b) && this.f488c == wVar.f488c && this.f489d == wVar.f489d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(0) + n2.q.b(0, (this.f489d.hashCode() + n2.q.b(0, n2.q.b(0, (this.f488c.hashCode() + ((this.f487b.hashCode() + (this.f486a.hashCode() * 31)) * 31)) * 31, 31), 31)) * 31, 31);
    }

    public final String toString() {
        return "BalloonPlacement(anchor=" + this.f486a + ", subAnchors=" + this.f487b + ", align=" + this.f488c + ", xOff=0, yOff=0, type=" + this.f489d + ", width=0, height=0)";
    }
}
