package rm;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f38319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f38320b;

    public i(int i11, long j11) {
        this.f38319a = i11;
        this.f38320b = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (this.f38319a == iVar.f38319a && this.f38320b == iVar.f38320b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f38320b) + (Integer.hashCode(this.f38319a) * 31);
    }

    public final String toString() {
        return "FileSliceInfo(slicingCount=" + this.f38319a + ", bytesPerFileSlice=" + this.f38320b + ")";
    }
}
