package o;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g implements w, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f31160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LayoutInflater f31161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k f31162d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ExpandedMenuView f31163e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public v f31164f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public f f31165g;

    public g(Context context) {
        this.f31160b = context;
        this.f31161c = LayoutInflater.from(context);
    }

    @Override // o.w
    public final void b(boolean z5) {
        f fVar = this.f31165g;
        if (fVar != null) {
            fVar.notifyDataSetChanged();
        }
    }

    @Override // o.w
    public final void c(k kVar, boolean z5) {
        v vVar = this.f31164f;
        if (vVar != null) {
            vVar.c(kVar, z5);
        }
    }

    @Override // o.w
    public final void d(Context context, k kVar) {
        if (this.f31160b != null) {
            this.f31160b = context;
            if (this.f31161c == null) {
                this.f31161c = LayoutInflater.from(context);
            }
        }
        this.f31162d = kVar;
        f fVar = this.f31165g;
        if (fVar != null) {
            fVar.notifyDataSetChanged();
        }
    }

    @Override // o.w
    public final boolean e() {
        return false;
    }

    @Override // o.w
    public final boolean f(c0 c0Var) {
        boolean zHasVisibleItems = c0Var.hasVisibleItems();
        Context context = c0Var.f31173b;
        if (!zHasVisibleItems) {
            return false;
        }
        l lVar = new l();
        lVar.f31196b = c0Var;
        j.e eVar = new j.e(context);
        g gVar = new g(eVar.getContext());
        lVar.f31198d = gVar;
        gVar.f31164f = lVar;
        c0Var.b(gVar, context);
        g gVar2 = lVar.f31198d;
        if (gVar2.f31165g == null) {
            gVar2.f31165g = new f(gVar2);
        }
        f fVar = gVar2.f31165g;
        j.b bVar = eVar.f24262a;
        bVar.f24220m = fVar;
        bVar.f24221n = lVar;
        View view = c0Var.f31186p;
        if (view != null) {
            bVar.f24213e = view;
        } else {
            bVar.f24211c = c0Var.f31185o;
            eVar.setTitle(c0Var.f31184n);
        }
        bVar.f24219l = lVar;
        j.f fVarCreate = eVar.create();
        lVar.f31197c = fVarCreate;
        fVarCreate.setOnDismissListener(lVar);
        WindowManager.LayoutParams attributes = lVar.f31197c.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        lVar.f31197c.show();
        v vVar = this.f31164f;
        if (vVar != null) {
            vVar.r(c0Var);
        }
        return true;
    }

    @Override // o.w
    public final int getId() {
        return 0;
    }

    @Override // o.w
    public final void h(Parcelable parcelable) {
        SparseArray<Parcelable> sparseParcelableArray = ((Bundle) parcelable).getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.f31163e.restoreHierarchyState(sparseParcelableArray);
        }
    }

    @Override // o.w
    public final boolean j(m mVar) {
        return false;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // o.w
    public final void k(v vVar) {
        throw null;
    }

    @Override // o.w
    public final Parcelable l() {
        if (this.f31163e == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.f31163e;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        return bundle;
    }

    @Override // o.w
    public final boolean m(m mVar) {
        return false;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i11, long j11) {
        this.f31162d.q(this.f31165g.getItem(i11), this, 0);
    }
}
