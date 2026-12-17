package v2;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f42054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f42055b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f42056c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f42057d;

    public b(String str, String str2, int i11, int i12) {
        this.f42054a = str;
        this.f42055b = str2;
        this.f42056c = i11;
        this.f42057d = i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f42056c == bVar.f42056c && this.f42057d == bVar.f42057d && Objects.equals(this.f42054a, bVar.f42054a) && Objects.equals(this.f42055b, bVar.f42055b);
    }

    public final int hashCode() {
        return Objects.hash(this.f42054a, this.f42055b, Integer.valueOf(this.f42056c), Integer.valueOf(this.f42057d));
    }
}
