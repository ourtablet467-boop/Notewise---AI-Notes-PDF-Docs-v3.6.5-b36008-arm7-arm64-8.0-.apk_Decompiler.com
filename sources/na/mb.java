package na;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public enum mb implements h {
    MODE_UNKNOWN(0),
    MODE_AUTO(1),
    MODE_MANUAL(2);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f30431b;

    mb(int i11) {
        this.f30431b = i11;
    }

    @Override // na.h
    public final int zza() {
        return this.f30431b;
    }
}
