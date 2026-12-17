package oz;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public enum g {
    GLES20(131072),
    GLES30(196608),
    GLES31(196609),
    GLES32(196610);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33675b;

    g(int i11) {
        this.f33675b = i11;
    }

    @Override // java.lang.Enum
    public final String toString() {
        int i11 = this.f33675b;
        return String.format("OpenGL ES %d.%d", Integer.valueOf((i11 >> 16) & 65535), Integer.valueOf(i11 & 65535));
    }
}
