package xb;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import java.util.HashSet;
import o.y;
import oa.ya;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class i extends ViewGroup implements y {

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public static final int[] f45159y0 = {R.attr.state_checked};

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public static final int[] f45160z0 = {-16842910};
    public int A;
    public boolean B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public dc.o J;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w5.a f45161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.material.datepicker.l f45162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public u0.e f45163d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SparseArray f45164e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f45165f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f45166g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public h[] f45167h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f45168i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f45169j;
    public ColorStateList k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f45170l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f45171l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ColorStateList f45172m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public ColorStateList f45173m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ColorStateList f45174n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public k f45175n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f45176o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public g f45177o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f45178p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public boolean f45179p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f45180q;
    public boolean q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f45181r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f45182r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f45183s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f45184s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Drawable f45185t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public boolean f45186t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ColorStateList f45187u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public MenuItem f45188u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f45189v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public int f45190v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final SparseArray f45191w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public boolean f45192w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f45193x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final Rect f45194x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f45195y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f45196z;

    public i(Context context) {
        super(context);
        this.f45164e = new SparseArray();
        this.f45168i = -1;
        this.f45169j = -1;
        this.f45191w = new SparseArray();
        this.f45193x = -1;
        this.f45195y = -1;
        this.f45196z = -1;
        this.A = -1;
        this.I = 49;
        this.f45171l0 = false;
        this.f45182r0 = 1;
        this.f45184s0 = 0;
        this.f45188u0 = null;
        this.f45190v0 = 7;
        this.f45192w0 = false;
        this.f45194x0 = new Rect();
        this.f45174n = c();
        if (isInEditMode()) {
            this.f45161b = null;
        } else {
            w5.a aVar = new w5.a();
            this.f45161b = aVar;
            aVar.V(0);
            aVar.q();
            aVar.J(ya.c(getContext(), com.yygg.note.app.R.attr.motionDurationMedium4, getResources().getInteger(com.yygg.note.app.R.integer.material_motion_duration_long_1)));
            aVar.L(ya.d(getContext(), com.yygg.note.app.R.attr.motionEasingStandard, bb.a.f2598b));
            aVar.R(new ub.p());
        }
        this.f45162c = new com.google.android.material.datepicker.l((gb.b) this, 6);
        setImportantForAccessibility(1);
    }

    private int getCollapsedVisibleItemCount() {
        return Math.min(this.f45190v0, this.f45177o0.f45158e);
    }

    private e getNewItem() {
        u0.e eVar = this.f45163d;
        e eVar2 = eVar != null ? (e) eVar.j() : null;
        return eVar2 == null ? new gb.a(getContext()) : eVar2;
    }

    private void setBadgeIfNeeded(e eVar) {
        db.a aVar;
        int id2 = eVar.getId();
        if (id2 != -1 && (aVar = (db.a) this.f45191w.get(id2)) != null) {
            eVar.setBadge(aVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0143  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void a() {
        boolean z5;
        View viewE;
        b bVar;
        removeAllViews();
        h[] hVarArr = this.f45167h;
        if (hVarArr != null && this.f45163d != null) {
            for (h hVar : hVarArr) {
                if (hVar instanceof e) {
                    e eVar = (e) hVar;
                    this.f45163d.d(eVar);
                    ImageView imageView = eVar.f45142u;
                    if (eVar.f45153z0 != null) {
                        if (imageView != null) {
                            eVar.setClipChildren(true);
                            eVar.setClipToPadding(true);
                            db.a aVar = eVar.f45153z0;
                            if (aVar != null) {
                                if (aVar.e() != null) {
                                    aVar.e().setForeground(null);
                                } else {
                                    imageView.getOverlay().remove(aVar);
                                }
                            }
                        }
                        eVar.f45153z0 = null;
                    }
                    eVar.J = null;
                    eVar.q0 = 0.0f;
                    eVar.f45116b = false;
                }
            }
        }
        this.f45175n0.f45200c = true;
        this.f45177o0.b();
        this.f45175n0.f45200c = false;
        int i11 = this.f45177o0.f45156c;
        if (i11 == 0) {
            this.f45168i = 0;
            this.f45169j = 0;
            this.f45167h = null;
            this.f45163d = null;
            return;
        }
        if (this.f45163d == null || this.f45184s0 != i11) {
            this.f45184s0 = i11;
            this.f45163d = new u0.e(i11);
        }
        HashSet hashSet = new HashSet();
        for (int i12 = 0; i12 < this.f45177o0.f45155b.size(); i12++) {
            hashSet.add(Integer.valueOf(this.f45177o0.a(i12).getItemId()));
        }
        int i13 = 0;
        while (true) {
            SparseArray sparseArray = this.f45191w;
            if (i13 >= sparseArray.size()) {
                break;
            }
            int iKeyAt = sparseArray.keyAt(i13);
            if (!hashSet.contains(Integer.valueOf(iKeyAt))) {
                sparseArray.delete(iKeyAt);
            }
            i13++;
        }
        int size = this.f45177o0.f45155b.size();
        this.f45167h = new h[size];
        int i14 = this.f45165f;
        int currentVisibleContentItemCount = getCurrentVisibleContentItemCount();
        if (i14 == -1) {
            if (currentVisibleContentItemCount > 3) {
                z5 = true;
            } else {
                z5 = false;
            }
        } else if (i14 == 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        int size2 = 0;
        int i15 = 0;
        for (int i16 = 0; i16 < size; i16++) {
            MenuItem menuItemA = this.f45177o0.a(i16);
            boolean z11 = menuItemA instanceof a;
            if (z11) {
                Context context = getContext();
                bVar = new b(context);
                LayoutInflater.from(context).inflate(com.yygg.note.app.R.layout.m3_navigation_menu_divider, (ViewGroup) bVar, true);
                bVar.b();
                bVar.setOnlyShowWhenExpanded(true);
                bVar.setDividersEnabled(this.f45192w0);
            } else if (menuItemA.hasSubMenu()) {
                if (size2 > 0) {
                    throw new IllegalArgumentException("Only one layer of submenu is supported; a submenu inside a submenu is not supported by the Navigation Bar.");
                }
                l lVar = new l(getContext());
                int i17 = this.f45181r;
                if (i17 == 0) {
                    i17 = this.f45178p;
                }
                lVar.setTextAppearance(i17);
                lVar.setTextColor(this.f45172m);
                lVar.setOnlyShowWhenExpanded(true);
                lVar.a((o.m) menuItemA);
                size2 = menuItemA.getSubMenu().size();
                viewE = lVar;
            } else if (size2 > 0) {
                viewE = e(i16, (o.m) menuItemA, z5, true);
                size2--;
            } else {
                viewE = e(i16, (o.m) menuItemA, z5, i15 >= this.f45190v0);
                i15++;
            }
            if (!z11 && menuItemA.isCheckable() && this.f45169j == -1) {
                viewE = bVar;
                this.f45169j = i16;
            } else {
                viewE = bVar;
            }
            this.f45167h[i16] = viewE;
            addView(viewE);
        }
        int iMin = Math.min(size - 1, this.f45169j);
        this.f45169j = iMin;
        setCheckedItem(this.f45167h[iMin].getItemData());
    }

    @Override // o.y
    public final void b(o.k kVar) {
        this.f45177o0 = new g(kVar);
    }

    public final ColorStateList c() {
        TypedValue typedValue = new TypedValue();
        if (getContext().getTheme().resolveAttribute(R.attr.textColorSecondary, typedValue, true)) {
            ColorStateList colorStateListC = j0.b.c(getContext(), typedValue.resourceId);
            if (getContext().getTheme().resolveAttribute(com.yygg.note.app.R.attr.colorPrimary, typedValue, true)) {
                int i11 = typedValue.data;
                int defaultColor = colorStateListC.getDefaultColor();
                int[] iArr = f45159y0;
                int[] iArr2 = ViewGroup.EMPTY_STATE_SET;
                int[] iArr3 = f45160z0;
                return new ColorStateList(new int[][]{iArr3, iArr, iArr2}, new int[]{colorStateListC.getColorForState(iArr3, defaultColor), i11, defaultColor});
            }
        }
        return null;
    }

    public final dc.j d() {
        if (this.J == null || this.f45173m0 == null) {
            return null;
        }
        dc.j jVar = new dc.j(this.J);
        jVar.q(this.f45173m0);
        return jVar;
    }

    public final e e(int i11, o.m mVar, boolean z5, boolean z11) {
        this.f45175n0.f45200c = true;
        mVar.setCheckable(true);
        this.f45175n0.f45200c = false;
        e newItem = getNewItem();
        newItem.setShifting(z5);
        newItem.setLabelMaxLines(this.f45182r0);
        newItem.setIconTintList(this.k);
        newItem.setIconSize(this.f45170l);
        newItem.setTextColor(this.f45174n);
        newItem.setTextAppearanceInactive(this.f45176o);
        newItem.setTextAppearanceActive(this.f45178p);
        newItem.setHorizontalTextAppearanceInactive(this.f45180q);
        newItem.setHorizontalTextAppearanceActive(this.f45181r);
        newItem.setTextAppearanceActiveBoldEnabled(this.f45183s);
        newItem.setTextColor(this.f45172m);
        int i12 = this.f45193x;
        if (i12 != -1) {
            newItem.setItemPaddingTop(i12);
        }
        int i13 = this.f45195y;
        if (i13 != -1) {
            newItem.setItemPaddingBottom(i13);
        }
        newItem.setMeasureBottomPaddingFromLabelBaseline(this.f45179p0);
        newItem.setLabelFontScalingEnabled(this.q0);
        int i14 = this.f45196z;
        if (i14 != -1) {
            newItem.setActiveIndicatorLabelPadding(i14);
        }
        int i15 = this.A;
        if (i15 != -1) {
            newItem.setIconLabelHorizontalSpacing(i15);
        }
        newItem.setActiveIndicatorWidth(this.C);
        newItem.setActiveIndicatorHeight(this.D);
        newItem.setActiveIndicatorExpandedWidth(this.E);
        newItem.setActiveIndicatorExpandedHeight(this.F);
        newItem.setActiveIndicatorMarginHorizontal(this.G);
        newItem.setItemGravity(this.I);
        newItem.setActiveIndicatorExpandedPadding(this.f45194x0);
        newItem.setActiveIndicatorExpandedMarginHorizontal(this.H);
        newItem.setActiveIndicatorDrawable(d());
        newItem.setActiveIndicatorResizeable(this.f45171l0);
        newItem.setActiveIndicatorEnabled(this.B);
        Drawable drawable = this.f45185t;
        if (drawable != null) {
            newItem.setItemBackground(drawable);
        } else {
            newItem.setItemBackground(this.f45189v);
        }
        newItem.setItemRippleColor(this.f45187u);
        newItem.setLabelVisibilityMode(this.f45165f);
        newItem.setItemIconGravity(this.f45166g);
        newItem.setOnlyShowWhenExpanded(z11);
        newItem.setExpanded(this.f45186t0);
        newItem.a(mVar);
        newItem.setItemPosition(i11);
        int i16 = mVar.f31199b;
        newItem.setOnTouchListener((View.OnTouchListener) this.f45164e.get(i16));
        newItem.setOnClickListener(this.f45162c);
        int i17 = this.f45168i;
        if (i17 != 0 && i16 == i17) {
            this.f45169j = i11;
        }
        setBadgeIfNeeded(newItem);
        return newItem;
    }

    public int getActiveIndicatorLabelPadding() {
        return this.f45196z;
    }

    public SparseArray<db.a> getBadgeDrawables() {
        return this.f45191w;
    }

    public int getCurrentVisibleContentItemCount() {
        return this.f45186t0 ? this.f45177o0.f45157d : getCollapsedVisibleItemCount();
    }

    public int getHorizontalItemTextAppearanceActive() {
        return this.f45181r;
    }

    public int getHorizontalItemTextAppearanceInactive() {
        return this.f45180q;
    }

    public int getIconLabelHorizontalSpacing() {
        return this.A;
    }

    public ColorStateList getIconTintList() {
        return this.k;
    }

    public ColorStateList getItemActiveIndicatorColor() {
        return this.f45173m0;
    }

    public boolean getItemActiveIndicatorEnabled() {
        return this.B;
    }

    public int getItemActiveIndicatorExpandedHeight() {
        return this.F;
    }

    public int getItemActiveIndicatorExpandedMarginHorizontal() {
        return this.H;
    }

    public int getItemActiveIndicatorExpandedWidth() {
        return this.E;
    }

    public int getItemActiveIndicatorHeight() {
        return this.D;
    }

    public int getItemActiveIndicatorMarginHorizontal() {
        return this.G;
    }

    public dc.o getItemActiveIndicatorShapeAppearance() {
        return this.J;
    }

    public int getItemActiveIndicatorWidth() {
        return this.C;
    }

    public Drawable getItemBackground() {
        h[] hVarArr = this.f45167h;
        if (hVarArr != null && hVarArr.length > 0) {
            for (h hVar : hVarArr) {
                if (hVar instanceof e) {
                    return ((e) hVar).getBackground();
                }
            }
        }
        return this.f45185t;
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.f45189v;
    }

    public int getItemGravity() {
        return this.I;
    }

    public int getItemIconGravity() {
        return this.f45166g;
    }

    public int getItemIconSize() {
        return this.f45170l;
    }

    public int getItemPaddingBottom() {
        return this.f45195y;
    }

    public int getItemPaddingTop() {
        return this.f45193x;
    }

    public ColorStateList getItemRippleColor() {
        return this.f45187u;
    }

    public int getItemTextAppearanceActive() {
        return this.f45178p;
    }

    public int getItemTextAppearanceInactive() {
        return this.f45176o;
    }

    public ColorStateList getItemTextColor() {
        return this.f45172m;
    }

    public int getLabelMaxLines() {
        return this.f45182r0;
    }

    public int getLabelVisibilityMode() {
        return this.f45165f;
    }

    public g getMenu() {
        return this.f45177o0;
    }

    public boolean getScaleLabelTextWithFont() {
        return this.q0;
    }

    public int getSelectedItemId() {
        return this.f45168i;
    }

    public int getSelectedItemPosition() {
        return this.f45169j;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) ia.b.b(1, getCurrentVisibleContentItemCount(), 1).f23235a);
    }

    public void setActiveIndicatorLabelPadding(int i11) {
        this.f45196z = i11;
        h[] hVarArr = this.f45167h;
        if (hVarArr != null) {
            for (h hVar : hVarArr) {
                if (hVar instanceof e) {
                    ((e) hVar).setActiveIndicatorLabelPadding(i11);
                }
            }
        }
    }

    public void setCheckedItem(MenuItem menuItem) {
        if (this.f45188u0 != menuItem) {
            if (!menuItem.isCheckable()) {
                return;
            }
            MenuItem menuItem2 = this.f45188u0;
            if (menuItem2 != null && menuItem2.isChecked()) {
                this.f45188u0.setChecked(false);
            }
            menuItem.setChecked(true);
            this.f45188u0 = menuItem;
        }
    }

    public void setCollapsedMaxItemCount(int i11) {
        this.f45190v0 = i11;
    }

    public void setExpanded(boolean z5) {
        this.f45186t0 = z5;
        h[] hVarArr = this.f45167h;
        if (hVarArr != null) {
            for (h hVar : hVarArr) {
                hVar.setExpanded(z5);
            }
        }
    }

    public void setHorizontalItemTextAppearanceActive(int i11) {
        this.f45181r = i11;
        h[] hVarArr = this.f45167h;
        if (hVarArr != null) {
            for (h hVar : hVarArr) {
                if (hVar instanceof e) {
                    ((e) hVar).setHorizontalTextAppearanceActive(i11);
                }
            }
        }
    }

    public void setHorizontalItemTextAppearanceInactive(int i11) {
        this.f45180q = i11;
        h[] hVarArr = this.f45167h;
        if (hVarArr != null) {
            for (h hVar : hVarArr) {
                if (hVar instanceof e) {
                    ((e) hVar).setHorizontalTextAppearanceInactive(i11);
                }
            }
        }
    }

    public void setIconLabelHorizontalSpacing(int i11) {
        this.A = i11;
        h[] hVarArr = this.f45167h;
        if (hVarArr != null) {
            for (h hVar : hVarArr) {
                if (hVar instanceof e) {
                    ((e) hVar).setIconLabelHorizontalSpacing(i11);
                }
            }
        }
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.k = colorStateList;
        h[] hVarArr = this.f45167h;
        if (hVarArr != null) {
            for (h hVar : hVarArr) {
                if (hVar instanceof e) {
                    ((e) hVar).setIconTintList(colorStateList);
                }
            }
        }
    }

    public void setItemActiveIndicatorColor(ColorStateList colorStateList) {
        this.f45173m0 = colorStateList;
        h[] hVarArr = this.f45167h;
        if (hVarArr != null) {
            for (h hVar : hVarArr) {
                if (hVar instanceof e) {
                    ((e) hVar).setActiveIndicatorDrawable(d());
                }
            }
        }
    }

    public void setItemActiveIndicatorEnabled(boolean z5) {
        this.B = z5;
        h[] hVarArr = this.f45167h;
        if (hVarArr != null) {
            for (h hVar : hVarArr) {
                if (hVar instanceof e) {
                    ((e) hVar).setActiveIndicatorEnabled(z5);
                }
            }
        }
    }

    public void setItemActiveIndicatorExpandedHeight(int i11) {
        this.F = i11;
        h[] hVarArr = this.f45167h;
        if (hVarArr != null) {
            for (h hVar : hVarArr) {
                if (hVar instanceof e) {
                    ((e) hVar).setActiveIndicatorExpandedHeight(i11);
                }
            }
        }
    }

    public void setItemActiveIndicatorExpandedMarginHorizontal(int i11) {
        this.H = i11;
        h[] hVarArr = this.f45167h;
        if (hVarArr != null) {
            for (h hVar : hVarArr) {
                if (hVar instanceof e) {
                    ((e) hVar).setActiveIndicatorExpandedMarginHorizontal(i11);
                }
            }
        }
    }

    public void setItemActiveIndicatorExpandedWidth(int i11) {
        this.E = i11;
        h[] hVarArr = this.f45167h;
        if (hVarArr != null) {
            for (h hVar : hVarArr) {
                if (hVar instanceof e) {
                    ((e) hVar).setActiveIndicatorExpandedWidth(i11);
                }
            }
        }
    }

    public void setItemActiveIndicatorHeight(int i11) {
        this.D = i11;
        h[] hVarArr = this.f45167h;
        if (hVarArr != null) {
            for (h hVar : hVarArr) {
                if (hVar instanceof e) {
                    ((e) hVar).setActiveIndicatorHeight(i11);
                }
            }
        }
    }

    public void setItemActiveIndicatorMarginHorizontal(int i11) {
        this.G = i11;
        h[] hVarArr = this.f45167h;
        if (hVarArr != null) {
            for (h hVar : hVarArr) {
                if (hVar instanceof e) {
                    ((e) hVar).setActiveIndicatorMarginHorizontal(i11);
                }
            }
        }
    }

    public void setItemActiveIndicatorResizeable(boolean z5) {
        this.f45171l0 = z5;
        h[] hVarArr = this.f45167h;
        if (hVarArr != null) {
            for (h hVar : hVarArr) {
                if (hVar instanceof e) {
                    ((e) hVar).setActiveIndicatorResizeable(z5);
                }
            }
        }
    }

    public void setItemActiveIndicatorShapeAppearance(dc.o oVar) {
        this.J = oVar;
        h[] hVarArr = this.f45167h;
        if (hVarArr != null) {
            for (h hVar : hVarArr) {
                if (hVar instanceof e) {
                    ((e) hVar).setActiveIndicatorDrawable(d());
                }
            }
        }
    }

    public void setItemActiveIndicatorWidth(int i11) {
        this.C = i11;
        h[] hVarArr = this.f45167h;
        if (hVarArr != null) {
            for (h hVar : hVarArr) {
                if (hVar instanceof e) {
                    ((e) hVar).setActiveIndicatorWidth(i11);
                }
            }
        }
    }

    public void setItemBackground(Drawable drawable) {
        this.f45185t = drawable;
        h[] hVarArr = this.f45167h;
        if (hVarArr != null) {
            for (h hVar : hVarArr) {
                if (hVar instanceof e) {
                    ((e) hVar).setItemBackground(drawable);
                }
            }
        }
    }

    public void setItemBackgroundRes(int i11) {
        this.f45189v = i11;
        h[] hVarArr = this.f45167h;
        if (hVarArr != null) {
            for (h hVar : hVarArr) {
                if (hVar instanceof e) {
                    ((e) hVar).setItemBackground(i11);
                }
            }
        }
    }

    public void setItemGravity(int i11) {
        this.I = i11;
        h[] hVarArr = this.f45167h;
        if (hVarArr != null) {
            for (h hVar : hVarArr) {
                if (hVar instanceof e) {
                    ((e) hVar).setItemGravity(i11);
                }
            }
        }
    }

    public void setItemIconGravity(int i11) {
        this.f45166g = i11;
        h[] hVarArr = this.f45167h;
        if (hVarArr != null) {
            for (h hVar : hVarArr) {
                if (hVar instanceof e) {
                    ((e) hVar).setItemIconGravity(i11);
                }
            }
        }
    }

    public void setItemIconSize(int i11) {
        this.f45170l = i11;
        h[] hVarArr = this.f45167h;
        if (hVarArr != null) {
            for (h hVar : hVarArr) {
                if (hVar instanceof e) {
                    ((e) hVar).setIconSize(i11);
                }
            }
        }
    }

    public void setItemPaddingBottom(int i11) {
        this.f45195y = i11;
        h[] hVarArr = this.f45167h;
        if (hVarArr != null) {
            for (h hVar : hVarArr) {
                if (hVar instanceof e) {
                    ((e) hVar).setItemPaddingBottom(this.f45195y);
                }
            }
        }
    }

    public void setItemPaddingTop(int i11) {
        this.f45193x = i11;
        h[] hVarArr = this.f45167h;
        if (hVarArr != null) {
            for (h hVar : hVarArr) {
                if (hVar instanceof e) {
                    ((e) hVar).setItemPaddingTop(i11);
                }
            }
        }
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.f45187u = colorStateList;
        h[] hVarArr = this.f45167h;
        if (hVarArr != null) {
            for (h hVar : hVarArr) {
                if (hVar instanceof e) {
                    ((e) hVar).setItemRippleColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextAppearanceActive(int i11) {
        this.f45178p = i11;
        h[] hVarArr = this.f45167h;
        if (hVarArr != null) {
            for (h hVar : hVarArr) {
                if (hVar instanceof e) {
                    ((e) hVar).setTextAppearanceActive(i11);
                }
            }
        }
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z5) {
        this.f45183s = z5;
        h[] hVarArr = this.f45167h;
        if (hVarArr != null) {
            for (h hVar : hVarArr) {
                if (hVar instanceof e) {
                    ((e) hVar).setTextAppearanceActiveBoldEnabled(z5);
                }
            }
        }
    }

    public void setItemTextAppearanceInactive(int i11) {
        this.f45176o = i11;
        h[] hVarArr = this.f45167h;
        if (hVarArr != null) {
            for (h hVar : hVarArr) {
                if (hVar instanceof e) {
                    ((e) hVar).setTextAppearanceInactive(i11);
                }
            }
        }
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f45172m = colorStateList;
        h[] hVarArr = this.f45167h;
        if (hVarArr != null) {
            for (h hVar : hVarArr) {
                if (hVar instanceof e) {
                    ((e) hVar).setTextColor(colorStateList);
                }
            }
        }
    }

    public void setLabelFontScalingEnabled(boolean z5) {
        this.q0 = z5;
        h[] hVarArr = this.f45167h;
        if (hVarArr != null) {
            for (h hVar : hVarArr) {
                if (hVar instanceof e) {
                    ((e) hVar).setLabelFontScalingEnabled(z5);
                }
            }
        }
    }

    public void setLabelMaxLines(int i11) {
        this.f45182r0 = i11;
        h[] hVarArr = this.f45167h;
        if (hVarArr != null) {
            for (h hVar : hVarArr) {
                if (hVar instanceof e) {
                    ((e) hVar).setLabelMaxLines(i11);
                }
            }
        }
    }

    public void setLabelVisibilityMode(int i11) {
        this.f45165f = i11;
    }

    public void setMeasurePaddingFromLabelBaseline(boolean z5) {
        this.f45179p0 = z5;
        h[] hVarArr = this.f45167h;
        if (hVarArr != null) {
            for (h hVar : hVarArr) {
                if (hVar instanceof e) {
                    ((e) hVar).setMeasureBottomPaddingFromLabelBaseline(z5);
                }
            }
        }
    }

    public void setPresenter(k kVar) {
        this.f45175n0 = kVar;
    }

    public void setSubmenuDividersEnabled(boolean z5) {
        if (this.f45192w0 == z5) {
            return;
        }
        this.f45192w0 = z5;
        h[] hVarArr = this.f45167h;
        if (hVarArr != null) {
            for (h hVar : hVarArr) {
                if (hVar instanceof b) {
                    ((b) hVar).setDividersEnabled(z5);
                }
            }
        }
    }
}
