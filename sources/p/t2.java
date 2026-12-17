package p;

import android.content.Context;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class t2 implements o.w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public o.k f33975b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public o.m f33976c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Toolbar f33977d;

    public t2(Toolbar toolbar) {
        this.f33977d = toolbar;
    }

    @Override // o.w
    public final void b(boolean z5) {
        if (this.f33976c != null) {
            o.k kVar = this.f33975b;
            if (kVar != null) {
                int size = kVar.f31178g.size();
                for (int i11 = 0; i11 < size; i11++) {
                    if (this.f33975b.getItem(i11) == this.f33976c) {
                        return;
                    }
                }
            }
            m(this.f33976c);
        }
    }

    @Override // o.w
    public final void c(o.k kVar, boolean z5) {
    }

    @Override // o.w
    public final void d(Context context, o.k kVar) {
        o.m mVar;
        o.k kVar2 = this.f33975b;
        if (kVar2 != null && (mVar = this.f33976c) != null) {
            kVar2.d(mVar);
        }
        this.f33975b = kVar;
    }

    @Override // o.w
    public final boolean e() {
        return false;
    }

    @Override // o.w
    public final boolean f(o.c0 c0Var) {
        return false;
    }

    @Override // o.w
    public final int getId() {
        return 0;
    }

    @Override // o.w
    public final void h(Parcelable parcelable) {
    }

    @Override // o.w
    public final boolean j(o.m mVar) {
        Toolbar toolbar = this.f33977d;
        toolbar.c();
        ViewParent parent = toolbar.f669i.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.f669i);
            }
            toolbar.addView(toolbar.f669i);
        }
        View actionView = mVar.getActionView();
        toolbar.f670j = actionView;
        this.f33976c = mVar;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.f670j);
            }
            u2 u2VarH = Toolbar.h();
            u2VarH.f33985a = (toolbar.f677o & 112) | 8388611;
            u2VarH.f33986b = 2;
            toolbar.f670j.setLayoutParams(u2VarH);
            toolbar.addView(toolbar.f670j);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((u2) childAt.getLayoutParams()).f33986b != 2 && childAt != toolbar.f662b) {
                toolbar.removeViewAt(childCount);
                toolbar.F.add(childAt);
            }
        }
        toolbar.requestLayout();
        mVar.D = true;
        mVar.f31211o.p(false);
        KeyEvent.Callback callback = toolbar.f670j;
        if (callback instanceof n.b) {
            ((o.o) ((n.b) callback)).f31225b.onActionViewExpanded();
        }
        toolbar.u();
        return true;
    }

    @Override // o.w
    public final Parcelable l() {
        return null;
    }

    @Override // o.w
    public final boolean m(o.m mVar) {
        Toolbar toolbar = this.f33977d;
        KeyEvent.Callback callback = toolbar.f670j;
        if (callback instanceof n.b) {
            ((o.o) ((n.b) callback)).f31225b.onActionViewCollapsed();
        }
        toolbar.removeView(toolbar.f670j);
        toolbar.removeView(toolbar.f669i);
        toolbar.f670j = null;
        ArrayList arrayList = toolbar.F;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.f33976c = null;
        toolbar.requestLayout();
        mVar.D = false;
        mVar.f31211o.p(false);
        toolbar.u();
        return true;
    }
}
