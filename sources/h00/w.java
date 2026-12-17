package h00;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f21462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f00.b f21463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f00.y f21464c;

    public final boolean equals(Object obj) {
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return this.f21462a.equals(wVar.f21462a) && this.f21463b.equals(wVar.f21463b) && tc.b.r(null, null) && tc.b.r(this.f21464c, wVar.f21464c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f21462a, this.f21463b, null, this.f21464c});
    }
}
