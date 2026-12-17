package q4;

import j3.g0;
import org.msgpack.core.MessagePack;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g0 f36283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f36284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f36285c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f36286d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f36287e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f36288f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f36289g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f36290h;

    public l(g0 g0Var) {
        this.f36283a = g0Var;
    }

    public final void a(byte[] bArr, int i11, int i12) {
        if (this.f36285c) {
            int i13 = this.f36288f;
            int i14 = (i11 + 1) - i13;
            if (i14 < i12) {
                this.f36286d = ((bArr[i14] & MessagePack.Code.NIL) >> 6) == 0;
                this.f36285c = false;
                return;
            }
            this.f36288f = (i12 - i11) + i13;
        }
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
    public final void b(long j11, boolean z5, int i11) {
        tc.b.q(this.f36290h != -9223372036854775807L);
        if (this.f36287e == 182 && z5 && this.f36284b) {
            this.f36283a.a(this.f36290h, this.f36286d ? 1 : 0, (int) (j11 - this.f36289g), i11, null);
        }
        if (this.f36287e != 179) {
            this.f36289g = j11;
        }
    }
}
