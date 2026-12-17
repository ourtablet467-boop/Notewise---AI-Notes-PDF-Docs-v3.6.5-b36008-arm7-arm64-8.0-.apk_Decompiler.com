package pa;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public enum ye implements d0 {
    TYPE_UNKNOWN(0),
    LATIN(1),
    LATIN_AND_CHINESE(2),
    LATIN_AND_DEVANAGARI(3),
    LATIN_AND_JAPANESE(4),
    LATIN_AND_KOREAN(5),
    CREDIT_CARD(6),
    DOCUMENT(7),
    PIXEL_AI(8);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35268b;

    ye(int i11) {
        this.f35268b = i11;
    }

    @Override // pa.d0
    public final int zza() {
        return this.f35268b;
    }
}
