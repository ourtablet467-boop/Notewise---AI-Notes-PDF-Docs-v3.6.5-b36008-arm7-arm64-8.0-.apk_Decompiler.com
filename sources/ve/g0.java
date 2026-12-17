package ve;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public enum g0 {
    NO_DOCUMENT(1),
    FOUND_DOCUMENT(2),
    UNKNOWN_DOCUMENT(3),
    INVALID_DOCUMENT(4);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f43163b;

    g0(int i11) {
        this.f43163b = i11;
    }

    public static g0 a(we.k kVar) {
        if (z.d.b(kVar.f44215b, 3)) {
            return NO_DOCUMENT;
        }
        if (kVar.d()) {
            return FOUND_DOCUMENT;
        }
        if (z.d.b(kVar.f44215b, 4)) {
            return UNKNOWN_DOCUMENT;
        }
        la.y.b(!kVar.e(), "MutableDocument has an unknown type", new Object[0]);
        return INVALID_DOCUMENT;
    }
}
