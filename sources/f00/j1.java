package f00;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public enum j1 {
    OK(0),
    CANCELLED(1),
    UNKNOWN(2),
    INVALID_ARGUMENT(3),
    DEADLINE_EXCEEDED(4),
    NOT_FOUND(5),
    ALREADY_EXISTS(6),
    PERMISSION_DENIED(7),
    RESOURCE_EXHAUSTED(8),
    FAILED_PRECONDITION(9),
    ABORTED(10),
    OUT_OF_RANGE(11),
    UNIMPLEMENTED(12),
    INTERNAL(13),
    UNAVAILABLE(14),
    DATA_LOSS(15),
    UNAUTHENTICATED(16);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f18809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f18810c;

    j1(int i11) {
        this.f18809b = i11;
        this.f18810c = Integer.toString(i11).getBytes(tc.j.f40214a);
    }

    public final k1 a() {
        return (k1) k1.f18813d.get(this.f18809b);
    }
}
