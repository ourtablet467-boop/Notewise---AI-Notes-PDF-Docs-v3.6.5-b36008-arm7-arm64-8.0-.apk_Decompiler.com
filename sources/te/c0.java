package te;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f40271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final we.i f40272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final we.i f40273c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f40274d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f40275e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ie.d f40276f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f40277g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f40278h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f40279i;

    public c0(v vVar, we.i iVar, we.i iVar2, ArrayList arrayList, boolean z5, ie.d dVar, boolean z11, boolean z12, boolean z13) {
        this.f40271a = vVar;
        this.f40272b = iVar;
        this.f40273c = iVar2;
        this.f40274d = arrayList;
        this.f40275e = z5;
        this.f40276f = dVar;
        this.f40277g = z11;
        this.f40278h = z12;
        this.f40279i = z13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c0) {
            c0 c0Var = (c0) obj;
            if (this.f40275e == c0Var.f40275e && this.f40277g == c0Var.f40277g && this.f40278h == c0Var.f40278h && this.f40271a.equals(c0Var.f40271a) && this.f40276f.equals(c0Var.f40276f) && this.f40272b.equals(c0Var.f40272b) && this.f40273c.equals(c0Var.f40273c) && this.f40279i == c0Var.f40279i) {
                return this.f40274d.equals(c0Var.f40274d);
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((this.f40276f.f23347b.hashCode() + ((this.f40274d.hashCode() + ((this.f40273c.hashCode() + ((this.f40272b.hashCode() + (this.f40271a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31) + (this.f40275e ? 1 : 0)) * 31) + (this.f40277g ? 1 : 0)) * 31) + (this.f40278h ? 1 : 0)) * 31) + (this.f40279i ? 1 : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ViewSnapshot(");
        sb2.append(this.f40271a);
        sb2.append(", ");
        sb2.append(this.f40272b);
        sb2.append(", ");
        sb2.append(this.f40273c);
        sb2.append(", ");
        sb2.append(this.f40274d);
        sb2.append(", isFromCache=");
        sb2.append(this.f40275e);
        sb2.append(", mutatedKeys=");
        sb2.append(this.f40276f.f23347b.size());
        sb2.append(", didSyncStateChange=");
        sb2.append(this.f40277g);
        sb2.append(", excludesMetadataChanges=");
        sb2.append(this.f40278h);
        sb2.append(", hasCachedResults=");
        return df.f.n(sb2, this.f40279i, ")");
    }
}
