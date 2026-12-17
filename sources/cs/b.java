package cs;

import com.yygg.note.app.note.playground.animation.PlaygroundAnimationView;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PlaygroundAnimationView f15667b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k2.a f15668c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ b(PlaygroundAnimationView playgroundAnimationView, ds.c cVar, int i11) {
        k2.a aVar;
        this.f15666a = i11;
        this.f15667b = playgroundAnimationView;
        switch (i11) {
            case 1:
                aVar = (k2.a) cVar;
                break;
            default:
                aVar = (k2.a) cVar;
                break;
        }
        this.f15668c = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [ds.c, k2.a] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i11 = this.f15666a;
        ?? r11 = this.f15668c;
        PlaygroundAnimationView playgroundAnimationView = this.f15667b;
        e eVar = (e) obj;
        switch (i11) {
            case 0:
                int i12 = PlaygroundAnimationView.f15141f;
                playgroundAnimationView.c(r11, eVar);
                break;
            default:
                int i13 = PlaygroundAnimationView.f15141f;
                playgroundAnimationView.c(r11, eVar);
                break;
        }
    }
}
