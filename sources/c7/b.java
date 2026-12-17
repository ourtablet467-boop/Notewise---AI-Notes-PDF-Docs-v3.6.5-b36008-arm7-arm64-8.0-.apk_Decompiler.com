package c7;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public enum b {
    JSON(".json"),
    ZIP(".zip"),
    GZIP(".gz");


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4148b;

    b(String str) {
        this.f4148b = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f4148b;
    }
}
