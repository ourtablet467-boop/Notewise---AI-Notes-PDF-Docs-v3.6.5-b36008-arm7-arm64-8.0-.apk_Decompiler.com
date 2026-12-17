package qf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public enum a implements pe.b {
    /* JADX INFO: Fake field, exist only in values array */
    UNKNOWN_EVENT(0),
    MESSAGE_DELIVERED(1),
    /* JADX INFO: Fake field, exist only in values array */
    MESSAGE_OPEN(2);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36763b;

    a(int i11) {
        this.f36763b = i11;
    }

    @Override // pe.b
    public final int getNumber() {
        return this.f36763b;
    }
}
