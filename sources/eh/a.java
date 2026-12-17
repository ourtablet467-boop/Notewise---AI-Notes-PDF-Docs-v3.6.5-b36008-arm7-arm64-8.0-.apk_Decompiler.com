package eh;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f18087a;

    public a(b bVar) {
        this.f18087a = bVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof a) && this.f18087a.equals(((a) obj).f18087a);
    }

    public final int hashCode() {
        return (((this.f18087a.hashCode() ^ 1000003) * 1000003) ^ 10) * 1000003;
    }

    public final String toString() {
        return df.f.l("DigitalInkRecognizerOptions{model=", String.valueOf(this.f18087a), ", maxResultCount=10, executor=null}");
    }
}
