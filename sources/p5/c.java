package p5;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public interface c extends AutoCloseable {
    boolean H0();

    void N();

    void a0(int i11, String str);

    void c(int i11, long j11);

    void d(int i11, byte[] bArr);

    default boolean d0() {
        boolean z5 = false;
        if (getLong(0) != 0) {
            z5 = true;
        }
        return z5;
    }

    void g(int i11);

    byte[] getBlob(int i11);

    int getColumnCount();

    String getColumnName(int i11);

    long getLong(int i11);

    boolean isNull(int i11);

    String p0(int i11);

    void reset();
}
