package pa;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public enum vb implements d0 {
    /* JADX INFO: Fake field, exist only in values array */
    TYPE_UNKNOWN(0),
    TYPE_THIN(1),
    TYPE_THICK(2),
    /* JADX INFO: Fake field, exist only in values array */
    TYPE_GMV(3);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35049b;

    vb(int i11) {
        this.f35049b = i11;
    }

    @Override // pa.d0
    public final int zza() {
        return this.f35049b;
    }
}
