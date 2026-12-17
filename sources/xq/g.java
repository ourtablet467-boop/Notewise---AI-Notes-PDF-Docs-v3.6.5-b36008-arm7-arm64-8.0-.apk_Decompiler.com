package xq;

import java.util.function.Predicate;
import uc.h2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g implements Predicate {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f45364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f45365c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f45366d;

    public /* synthetic */ g(int i11, Object obj, boolean z5) {
        this.f45364b = i11;
        this.f45366d = obj;
        this.f45365c = z5;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f45364b) {
            case 0:
                t tVar = (t) this.f45366d;
                String str = (String) obj;
                return this.f45365c || !(tVar.f45481m.containsKey(str) || tVar.f45484p.contains(str));
            default:
                h2 h2Var = (h2) this.f45366d;
                wt.b bVar = (wt.b) obj;
                return (h2Var == null || h2Var.contains(bVar.f44536d)) && !(this.f45365c && bVar.f44538f);
        }
    }
}
