package va;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public enum p1 {
    UNINITIALIZED("uninitialized"),
    POLICY("eu_consent_policy"),
    DENIED("denied"),
    GRANTED("granted");


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f42784b;

    p1(String str) {
        this.f42784b = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f42784b;
    }
}
