package p;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import com.yygg.note.app.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k implements o.w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f33825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f33826c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public o.k f33827d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LayoutInflater f33828e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public o.v f33829f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public o.y f33832i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f33833j;
    public i k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Drawable f33834l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f33835m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f33836n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f33837o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f33838p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f33839q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f33840r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f33841s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public f f33843u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public f f33844v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public h f33845w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public g f33846x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f33848z;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f33830g = R.layout.abc_action_menu_layout;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f33831h = R.layout.abc_action_menu_item_layout;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final SparseBooleanArray f33842t = new SparseBooleanArray();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final j.p f33847y = new j.p(this, 16);

    public k(Context context) {
        this.f33825b = context;
        this.f33828e = LayoutInflater.from(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View a(o.m mVar, View view, ViewGroup viewGroup) {
        View actionView = mVar.getActionView();
        int i11 = 0;
        if (actionView == null || mVar.e()) {
            o.x xVar = view instanceof o.x ? (o.x) view : (o.x) this.f33828e.inflate(this.f33831h, viewGroup, false);
            xVar.a(mVar);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) xVar;
            actionMenuItemView.setItemInvoker((ActionMenuView) this.f33832i);
            if (this.f33846x == null) {
                this.f33846x = new g(this);
            }
            actionMenuItemView.setPopupCallback(this.f33846x);
            actionView = (View) xVar;
        }
        if (mVar.D) {
            i11 = 8;
        }
        actionView.setVisibility(i11);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof m)) {
            actionView.setLayoutParams(ActionMenuView.k(layoutParams));
        }
        return actionView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o.w
    public final void b(boolean z5) {
        int i11;
        ViewGroup viewGroup = (ViewGroup) this.f33832i;
        ArrayList arrayList = null;
        boolean z11 = false;
        if (viewGroup != null) {
            o.k kVar = this.f33827d;
            if (kVar != null) {
                kVar.i();
                ArrayList arrayListL = this.f33827d.l();
                int size = arrayListL.size();
                i11 = 0;
                for (int i12 = 0; i12 < size; i12++) {
                    o.m mVar = (o.m) arrayListL.get(i12);
                    if ((mVar.f31221y & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i11);
                        o.m itemData = childAt instanceof o.x ? ((o.x) childAt).getItemData() : null;
                        View viewA = a(mVar, childAt, viewGroup);
                        if (mVar != itemData) {
                            viewA.setPressed(false);
                            viewA.jumpDrawablesToCurrentState();
                        }
                        if (viewA != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) viewA.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(viewA);
                            }
                            ((ViewGroup) this.f33832i).addView(viewA, i11);
                        }
                        i11++;
                    }
                }
            } else {
                i11 = 0;
            }
            while (i11 < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i11) == this.k) {
                    i11++;
                } else {
                    viewGroup.removeViewAt(i11);
                }
            }
        }
        ((View) this.f33832i).requestLayout();
        o.k kVar2 = this.f33827d;
        if (kVar2 != null) {
            kVar2.i();
            ArrayList arrayList2 = kVar2.f31181j;
            int size2 = arrayList2.size();
            for (int i13 = 0; i13 < size2; i13++) {
                o.n nVar = ((o.m) arrayList2.get(i13)).B;
            }
        }
        o.k kVar3 = this.f33827d;
        if (kVar3 != null) {
            kVar3.i();
            arrayList = kVar3.k;
        }
        if (this.f33836n && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z11 = !((o.m) arrayList.get(0)).D;
            } else if (size3 > 0) {
                z11 = true;
            }
        }
        if (z11) {
            if (this.k == null) {
                this.k = new i(this, this.f33825b);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.k.getParent();
            if (viewGroup3 != this.f33832i) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.k);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f33832i;
                i iVar = this.k;
                actionMenuView.getClass();
                m mVarJ = ActionMenuView.j();
                mVarJ.f33855a = true;
                actionMenuView.addView(iVar, mVarJ);
            }
            ((ActionMenuView) this.f33832i).setOverflowReserved(this.f33836n);
        }
        i iVar2 = this.k;
        if (iVar2 != null) {
            Object parent = iVar2.getParent();
            Object obj = this.f33832i;
            if (parent == obj) {
                ((ViewGroup) obj).removeView(this.k);
            }
        }
        ((ActionMenuView) this.f33832i).setOverflowReserved(this.f33836n);
    }

    @Override // o.w
    public final void c(o.k kVar, boolean z5) {
        g();
        f fVar = this.f33844v;
        if (fVar != null && fVar.b()) {
            fVar.f31242i.dismiss();
        }
        o.v vVar = this.f33829f;
        if (vVar != null) {
            vVar.c(kVar, z5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0099  */
    /* JADX WARN: Code duplicated, block: B:43:0x009f  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00db  */
    @Override // o.w
    public final void d(Context context, o.k kVar) {
        int measuredWidth;
        i iVar;
        this.f33826c = context;
        LayoutInflater.from(context);
        this.f33827d = kVar;
        Resources resources = context.getResources();
        if (!this.f33837o) {
            this.f33836n = true;
        }
        int i11 = 2;
        this.f33838p = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i12 = configuration.screenWidthDp;
        int i13 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp <= 600 && i12 <= 600 && (i12 <= 960 || i13 <= 720)) {
            if (i12 <= 720 || i13 <= 960) {
                if (i12 < 500 && (i12 <= 640 || i13 <= 480)) {
                    if (i12 <= 480 || i13 <= 640) {
                        if (i12 >= 360) {
                            i11 = 3;
                        }
                    }
                }
                i11 = 4;
            }
            this.f33840r = i11;
            measuredWidth = this.f33838p;
            if (this.f33836n) {
                if (this.k == null) {
                    iVar = new i(this, this.f33825b);
                    this.k = iVar;
                    if (this.f33835m) {
                        iVar.setImageDrawable(this.f33834l);
                        this.f33834l = null;
                        this.f33835m = false;
                    }
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                    this.k.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                }
                measuredWidth -= this.k.getMeasuredWidth();
            } else {
                this.k = null;
            }
            this.f33839q = measuredWidth;
            float f10 = resources.getDisplayMetrics().density;
        }
        i11 = 5;
        this.f33840r = i11;
        measuredWidth = this.f33838p;
        if (this.f33836n) {
            if (this.k == null) {
                iVar = new i(this, this.f33825b);
                this.k = iVar;
                if (this.f33835m) {
                    iVar.setImageDrawable(this.f33834l);
                    this.f33834l = null;
                    this.f33835m = false;
                }
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.k.measure(iMakeMeasureSpec2, iMakeMeasureSpec2);
            }
            measuredWidth -= this.k.getMeasuredWidth();
        } else {
            this.k = null;
        }
        this.f33839q = measuredWidth;
        float f11 = resources.getDisplayMetrics().density;
    }

    @Override // o.w
    public final boolean e() {
        int size;
        ArrayList arrayListL;
        int i11;
        boolean z5;
        k kVar = this;
        o.k kVar2 = kVar.f33827d;
        if (kVar2 != null) {
            arrayListL = kVar2.l();
            size = arrayListL.size();
        } else {
            size = 0;
            arrayListL = null;
        }
        int i12 = kVar.f33840r;
        int i13 = kVar.f33839q;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) kVar.f33832i;
        int i14 = 0;
        boolean z11 = false;
        int i15 = 0;
        int i16 = 0;
        while (true) {
            i11 = 2;
            z5 = true;
            if (i14 >= size) {
                break;
            }
            o.m mVar = (o.m) arrayListL.get(i14);
            int i17 = mVar.f31222z;
            if ((i17 & 2) == 2) {
                i15++;
            } else if ((i17 & 1) == 1) {
                i16++;
            } else {
                z11 = true;
            }
            if (kVar.f33841s && mVar.D) {
                i12 = 0;
            }
            i14++;
        }
        if (kVar.f33836n && (z11 || i16 + i15 > i12)) {
            i12--;
        }
        int i18 = i12 - i15;
        SparseBooleanArray sparseBooleanArray = kVar.f33842t;
        sparseBooleanArray.clear();
        int i19 = 0;
        int i21 = 0;
        while (i19 < size) {
            o.m mVar2 = (o.m) arrayListL.get(i19);
            int i22 = mVar2.f31222z;
            boolean z12 = (i22 & 2) == i11 ? z5 : false;
            int i23 = mVar2.f31200c;
            if (z12) {
                View viewA = kVar.a(mVar2, null, viewGroup);
                viewA.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredWidth = viewA.getMeasuredWidth();
                i13 -= measuredWidth;
                if (i21 == 0) {
                    i21 = measuredWidth;
                }
                if (i23 != 0) {
                    sparseBooleanArray.put(i23, z5);
                }
                mVar2.f(z5);
            } else {
                if ((i22 & 1) == z5) {
                    boolean z13 = sparseBooleanArray.get(i23);
                    boolean z14 = ((i18 > 0 || z13) && i13 > 0) ? z5 : false;
                    if (z14) {
                        View viewA2 = kVar.a(mVar2, null, viewGroup);
                        viewA2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        int measuredWidth2 = viewA2.getMeasuredWidth();
                        i13 -= measuredWidth2;
                        if (i21 == 0) {
                            i21 = measuredWidth2;
                        }
                        z14 &= i13 + i21 > 0;
                    }
                    if (z14 && i23 != 0) {
                        sparseBooleanArray.put(i23, true);
                    } else if (z13) {
                        sparseBooleanArray.put(i23, false);
                        for (int i24 = 0; i24 < i19; i24++) {
                            o.m mVar3 = (o.m) arrayListL.get(i24);
                            if (mVar3.f31200c == i23) {
                                if ((mVar3.f31221y & 32) == 32) {
                                    i18++;
                                }
                                mVar3.f(false);
                            }
                        }
                    }
                    if (z14) {
                        i18--;
                    }
                    mVar2.f(z14);
                } else {
                    mVar2.f(false);
                }
                i19++;
                i11 = 2;
                kVar = this;
                z5 = true;
            }
            i19++;
            i11 = 2;
            kVar = this;
            z5 = true;
        }
        return z5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // o.w
    public final boolean f(o.c0 c0Var) {
        ?? r11;
        boolean z5;
        if (c0Var.hasVisibleItems()) {
            o.c0 c0Var2 = c0Var;
            while (true) {
                o.k kVar = c0Var2.A;
                if (kVar == this.f33827d) {
                    break;
                }
                c0Var2 = (o.c0) kVar;
            }
            o.m mVar = c0Var2.B;
            ViewGroup viewGroup = (ViewGroup) this.f33832i;
            boolean z11 = false;
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                int i11 = 0;
                while (true) {
                    if (i11 >= childCount) {
                        r11 = z11;
                        break;
                    }
                    KeyEvent.Callback childAt = viewGroup.getChildAt(i11);
                    if ((childAt instanceof o.x) && ((o.x) childAt).getItemData() == mVar) {
                        r11 = childAt;
                        break;
                    }
                    i11++;
                }
            }
            if (r11 != 0) {
                r11 = z11;
                this.f33848z = c0Var.B.f31199b;
                int size = c0Var.f31178g.size();
                int i12 = 0;
                while (true) {
                    if (i12 >= size) {
                        z5 = false;
                        break;
                    }
                    MenuItem item = c0Var.getItem(i12);
                    if (item.isVisible() && item.getIcon() != null) {
                        z5 = true;
                        break;
                    }
                    i12++;
                }
                f fVar = new f(this, this.f33826c, c0Var, (View) r11);
                this.f33844v = fVar;
                fVar.f31240g = z5;
                o.s sVar = fVar.f31242i;
                if (sVar != null) {
                    sVar.q(z5);
                }
                f fVar2 = this.f33844v;
                if (!fVar2.b()) {
                    if (fVar2.f31238e == null) {
                        throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
                    }
                    fVar2.d(0, 0, false, false);
                }
                o.v vVar = this.f33829f;
                if (vVar != null) {
                    vVar.r(c0Var);
                }
                return true;
            }
            r11 = z11;
        }
        return false;
    }

    public final boolean g() {
        Object obj;
        h hVar = this.f33845w;
        if (hVar != null && (obj = this.f33832i) != null) {
            ((View) obj).removeCallbacks(hVar);
            this.f33845w = null;
            return true;
        }
        f fVar = this.f33843u;
        if (fVar == null) {
            return false;
        }
        if (fVar.b()) {
            fVar.f31242i.dismiss();
        }
        return true;
    }

    @Override // o.w
    public final int getId() {
        return this.f33833j;
    }

    @Override // o.w
    public final void h(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (parcelable instanceof j) {
            int i11 = ((j) parcelable).f33824b;
            if (i11 > 0 && (menuItemFindItem = this.f33827d.findItem(i11)) != null) {
                f((o.c0) menuItemFindItem.getSubMenu());
            }
        }
    }

    public final boolean i() {
        f fVar = this.f33843u;
        return fVar != null && fVar.b();
    }

    @Override // o.w
    public final boolean j(o.m mVar) {
        return false;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // o.w
    public final void k(o.v vVar) {
        throw null;
    }

    @Override // o.w
    public final Parcelable l() {
        j jVar = new j();
        jVar.f33824b = this.f33848z;
        return jVar;
    }

    @Override // o.w
    public final boolean m(o.m mVar) {
        return false;
    }

    public final boolean n() {
        o.k kVar;
        if (this.f33836n && !i() && (kVar = this.f33827d) != null && this.f33832i != null && this.f33845w == null) {
            kVar.i();
            if (!kVar.k.isEmpty()) {
                h hVar = new h(this, new f(this, this.f33826c, this.f33827d, this.k));
                this.f33845w = hVar;
                ((View) this.f33832i).post(hVar);
                return true;
            }
        }
        return false;
    }
}
