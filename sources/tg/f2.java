package tg;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public enum f2 implements com.google.protobuf.s0 {
    NO_CHANGE(0),
    f40395d(1),
    REMOVE(2),
    f40397f(3),
    RESET(4),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f40401b;

    f2(int i11) {
        this.f40401b = i11;
    }

    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f40401b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
