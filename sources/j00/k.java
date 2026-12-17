package j00;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public enum k {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2");


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f24436b;

    k(String str) {
        this.f24436b = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f24436b;
    }
}
