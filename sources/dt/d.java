package dt;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final double f17047a = Math.sqrt(2.0d);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f17048b = 0;

    public static float a(es.c cVar) {
        float fM = cVar.m();
        float fN = cVar.n();
        if (fM <= 0.0f || fN <= 0.0f) {
            return 1.0f;
        }
        double dLog = Math.log(fM);
        double d11 = f17047a;
        return (float) Math.pow(d11, (int) Math.ceil(dLog / Math.log(d11)));
    }
}
