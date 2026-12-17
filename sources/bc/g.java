package bc;

import android.view.View;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.search.SearchView;
import ub.t;
import v0.s1;
import v0.u;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements t, u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SearchView f2622b;

    @Override // ub.t
    public s1 c(View view, s1 s1Var, m8.e eVar) {
        MaterialToolbar materialToolbar = this.f2622b.f9069h;
        boolean z5 = true;
        if (materialToolbar.getLayoutDirection() != 1) {
            z5 = false;
        }
        int i11 = z5 ? eVar.f28604c : eVar.f28602a;
        int i12 = z5 ? eVar.f28602a : eVar.f28604c;
        m0.b bVarF = s1Var.f41902a.f(135);
        materialToolbar.setPadding(i11 + bVarF.f28190a, eVar.f28603b, i12 + bVarF.f28192c, eVar.f28605d);
        return s1Var;
    }

    @Override // v0.u
    public s1 u(View view, s1 s1Var) {
        SearchView.e(this.f2622b, s1Var);
        return s1Var;
    }
}
