package qf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public enum c implements pe.b {
    /* JADX INFO: Fake field, exist only in values array */
    UNKNOWN_OS(0),
    ANDROID(1),
    /* JADX INFO: Fake field, exist only in values array */
    IOS(2),
    /* JADX INFO: Fake field, exist only in values array */
    WEB(3);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36770b;

    c(int i11) {
        this.f36770b = i11;
    }

    @Override // pe.b
    public final int getNumber() {
        return this.f36770b;
    }
}
