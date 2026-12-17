package q4;

import j3.g0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g0 f36349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f36350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f36351c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36352d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f36353e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f36354f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f36355g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f36356h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f36357i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f36358j;
    public long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f36359l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f36360m;

    public q(g0 g0Var) {
        this.f36349a = g0Var;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a(int i11) {
        long j11 = this.f36359l;
        if (j11 != -9223372036854775807L) {
            long j12 = this.f36350b;
            long j13 = this.k;
            if (j12 == j13) {
                return;
            }
            int i12 = (int) (j12 - j13);
            this.f36349a.a(j11, this.f36360m ? 1 : 0, i12, i11, null);
        }
    }
}
