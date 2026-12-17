package h00;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class h3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f00.x f21093a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e3 f21095c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f21096d = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f00.l f21094b = f00.l.f18831e;

    public h3(f00.x xVar, e3 e3Var) {
        this.f21093a = xVar;
        this.f21095c = e3Var;
    }

    public static void a(h3 h3Var, f00.l lVar) {
        h3Var.f21094b = lVar;
        if (lVar == f00.l.f18829c || lVar == f00.l.f18830d) {
            h3Var.f21096d = true;
        } else if (lVar == f00.l.f18831e) {
            h3Var.f21096d = false;
        }
    }
}
