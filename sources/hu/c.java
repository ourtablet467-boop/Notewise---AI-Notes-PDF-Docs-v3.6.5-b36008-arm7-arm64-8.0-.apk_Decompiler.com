package hu;

import cy.u;
import java.util.function.BiFunction;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements BiFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22535a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f22536b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o f22537c;

    public /* synthetic */ c(int i11, o oVar) {
        this.f22536b = i11;
        this.f22537c = oVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        m mVar = (m) obj2;
        switch (this.f22535a) {
            case 0:
                o oVar = this.f22537c;
                int i11 = oVar.f22593d - oVar.f22591b;
                boolean z5 = true;
                int i12 = i11 + 1;
                u uVar = mVar == null ? null : mVar.f22584e;
                if (mVar == null || !mVar.f22585f) {
                    z5 = false;
                }
                return new m(true, i12, this.f22536b, uVar, z5);
            default:
                o oVar2 = this.f22537c;
                int i13 = oVar2.f22594e - oVar2.f22592c;
                boolean z11 = true;
                int i14 = i13 + 1;
                u uVar2 = mVar == null ? null : mVar.f22584e;
                if (mVar == null || !mVar.f22585f) {
                    z11 = false;
                }
                return new m(true, this.f22536b, i14, uVar2, z11);
        }
    }

    public /* synthetic */ c(o oVar, int i11) {
        this.f22537c = oVar;
        this.f22536b = i11;
    }
}
