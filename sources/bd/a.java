package bd;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f2664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f2665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f2666c;

    public a(long[] jArr, long[] jArr2, long[] jArr3) {
        this.f2664a = jArr;
        this.f2665b = jArr2;
        this.f2666c = jArr3;
    }

    public void a(long[] jArr, long[] jArr2) {
        System.arraycopy(jArr2, 0, jArr, 0, 10);
    }
}
