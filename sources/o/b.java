package o;

import android.view.View;
import androidx.appcompat.view.menu.ActionMenuItemView;
import p.r1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b extends r1 {
    public final /* synthetic */ int k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ View f31113l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.f31113l = actionMenuItemView;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // p.r1
    public final a0 b() {
        p.f fVar;
        switch (this.k) {
            case 0:
                c cVar = ((ActionMenuItemView) this.f31113l).f543n;
                if (cVar == null || (fVar = ((p.g) cVar).f33787a.f33844v) == null) {
                    return null;
                }
                return fVar.a();
            default:
                p.f fVar2 = ((p.i) this.f31113l).f33810e.f33843u;
                if (fVar2 == null) {
                    return null;
                }
                return fVar2.a();
        }
    }

    @Override // p.r1
    public final boolean c() {
        a0 a0VarB;
        switch (this.k) {
            case 0:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) this.f31113l;
                j jVar = actionMenuItemView.f541l;
                return jVar != null && jVar.c(actionMenuItemView.f539i) && (a0VarB = b()) != null && a0VarB.a();
            default:
                ((p.i) this.f31113l).f33810e.n();
                return true;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // p.r1
    public boolean d() {
        switch (this.k) {
            case 1:
                p.k kVar = ((p.i) this.f31113l).f33810e;
                if (kVar.f33845w != null) {
                    return false;
                }
                kVar.g();
                return true;
            default:
                return super.d();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(p.i iVar, p.i iVar2) {
        super(iVar2);
        this.f31113l = iVar;
    }
}
