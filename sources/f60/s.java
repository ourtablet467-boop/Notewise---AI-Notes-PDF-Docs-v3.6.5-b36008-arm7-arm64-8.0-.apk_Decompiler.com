package f60;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class s extends c0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f19034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c60.f f19035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f19036d;

    public s(Object body, boolean z5, c60.f fVar) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f19034b = z5;
        this.f19035c = fVar;
        this.f19036d = body.toString();
        if (fVar != null && !fVar.isInline()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    @Override // f60.c0
    public final String a() {
        return this.f19036d;
    }

    @Override // f60.c0
    public final boolean b() {
        return this.f19034b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || s.class != obj.getClass()) {
            return false;
        }
        s sVar = (s) obj;
        return this.f19034b == sVar.f19034b && Intrinsics.areEqual(this.f19036d, sVar.f19036d);
    }

    public final int hashCode() {
        return this.f19036d.hashCode() + (Boolean.hashCode(this.f19034b) * 31);
    }

    @Override // f60.c0
    public final String toString() {
        boolean z5 = this.f19034b;
        String str = this.f19036d;
        if (!z5) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        g60.z.a(sb2, str);
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
