package jc;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.yygg.note.app.R;
import java.util.Iterator;
import java.util.LinkedHashSet;
import na.g0;
import na.n0;
import oa.ld;
import p.w0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class m extends LinearLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextInputLayout f25012b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FrameLayout f25013c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CheckableImageButton f25014d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f25015e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public PorterDuff.Mode f25016f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View.OnLongClickListener f25017g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CheckableImageButton f25018h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final bf.i f25019i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f25020j;
    public final LinkedHashSet k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ColorStateList f25021l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public PorterDuff.Mode f25022m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f25023n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ImageView.ScaleType f25024o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public View.OnLongClickListener f25025p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public CharSequence f25026q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final w0 f25027r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f25028s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public EditText f25029t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final AccessibilityManager f25030u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public AccessibilityManager.TouchExplorationStateChangeListener f25031v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final k f25032w;

    public m(TextInputLayout textInputLayout, ko.t tVar) {
        CharSequence text;
        super(textInputLayout.getContext());
        this.f25020j = 0;
        this.k = new LinkedHashSet();
        this.f25032w = new k(this);
        l lVar = new l(this);
        this.f25030u = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f25012b = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f25013c = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        CheckableImageButton checkableImageButtonA = a(this, layoutInflaterFrom, R.id.text_input_error_icon);
        this.f25014d = checkableImageButtonA;
        CheckableImageButton checkableImageButtonA2 = a(frameLayout, layoutInflaterFrom, R.id.text_input_end_icon);
        this.f25018h = checkableImageButtonA2;
        this.f25019i = new bf.i(this, tVar);
        w0 w0Var = new w0(getContext(), null);
        this.f25027r = w0Var;
        TypedArray typedArray = (TypedArray) tVar.f26628d;
        if (typedArray.hasValue(38)) {
            this.f25015e = ld.b(getContext(), tVar, 38);
        }
        if (typedArray.hasValue(39)) {
            this.f25016f = ub.r.n(typedArray.getInt(39, -1), null);
        }
        if (typedArray.hasValue(37)) {
            i(tVar.g(37));
        }
        checkableImageButtonA.setContentDescription(getResources().getText(R.string.error_icon_content_description));
        checkableImageButtonA.setImportantForAccessibility(2);
        checkableImageButtonA.setClickable(false);
        checkableImageButtonA.setPressable(false);
        checkableImageButtonA.setCheckable(false);
        checkableImageButtonA.setFocusable(false);
        if (!typedArray.hasValue(54)) {
            if (typedArray.hasValue(32)) {
                this.f25021l = ld.b(getContext(), tVar, 32);
            }
            if (typedArray.hasValue(33)) {
                this.f25022m = ub.r.n(typedArray.getInt(33, -1), null);
            }
        }
        if (typedArray.hasValue(30)) {
            g(typedArray.getInt(30, 0));
            if (typedArray.hasValue(27) && checkableImageButtonA2.getContentDescription() != (text = typedArray.getText(27))) {
                checkableImageButtonA2.setContentDescription(text);
            }
            checkableImageButtonA2.setCheckable(typedArray.getBoolean(26, true));
        } else if (typedArray.hasValue(54)) {
            if (typedArray.hasValue(55)) {
                this.f25021l = ld.b(getContext(), tVar, 55);
            }
            if (typedArray.hasValue(56)) {
                this.f25022m = ub.r.n(typedArray.getInt(56, -1), null);
            }
            g(typedArray.getBoolean(54, false) ? 1 : 0);
            CharSequence text2 = typedArray.getText(52);
            if (checkableImageButtonA2.getContentDescription() != text2) {
                checkableImageButtonA2.setContentDescription(text2);
            }
        }
        int dimensionPixelSize = typedArray.getDimensionPixelSize(29, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (dimensionPixelSize < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (dimensionPixelSize != this.f25023n) {
            this.f25023n = dimensionPixelSize;
            checkableImageButtonA2.setMinimumWidth(dimensionPixelSize);
            checkableImageButtonA2.setMinimumHeight(dimensionPixelSize);
            checkableImageButtonA.setMinimumWidth(dimensionPixelSize);
            checkableImageButtonA.setMinimumHeight(dimensionPixelSize);
        }
        if (typedArray.hasValue(31)) {
            ImageView.ScaleType scaleTypeB = g0.b(typedArray.getInt(31, -1));
            this.f25024o = scaleTypeB;
            checkableImageButtonA2.setScaleType(scaleTypeB);
            checkableImageButtonA.setScaleType(scaleTypeB);
        }
        w0Var.setVisibility(8);
        w0Var.setId(R.id.textinput_suffix_text);
        w0Var.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        w0Var.setAccessibilityLiveRegion(1);
        w0Var.setTextAppearance(typedArray.getResourceId(73, 0));
        if (typedArray.hasValue(74)) {
            w0Var.setTextColor(tVar.e(74));
        }
        CharSequence text3 = typedArray.getText(72);
        this.f25026q = TextUtils.isEmpty(text3) ? null : text3;
        w0Var.setText(text3);
        n();
        frameLayout.addView(checkableImageButtonA2);
        addView(w0Var);
        addView(frameLayout);
        addView(checkableImageButtonA);
        textInputLayout.E0.add(lVar);
        if (textInputLayout.f9153f != null) {
            lVar.a(textInputLayout);
        }
        addOnAttachStateChangeListener(new eb.b(this, 2));
    }

    public final CheckableImageButton a(ViewGroup viewGroup, LayoutInflater layoutInflater, int i11) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(R.layout.design_text_input_end_icon, viewGroup, false);
        checkableImageButton.setId(i11);
        if (ld.f(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginStart(0);
        }
        return checkableImageButton;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final n b() {
        n eVar;
        int i11 = this.f25020j;
        bf.i iVar = this.f25019i;
        SparseArray sparseArray = (SparseArray) iVar.f3104d;
        n nVar = (n) sparseArray.get(i11);
        if (nVar != null) {
            return nVar;
        }
        m mVar = (m) iVar.f3105e;
        if (i11 == -1) {
            eVar = new e(mVar, 0);
        } else if (i11 == 0) {
            eVar = new e(mVar, 1);
        } else if (i11 == 1) {
            eVar = new u(mVar, iVar.f3103c);
        } else if (i11 == 2) {
            eVar = new d(mVar);
        } else {
            if (i11 != 3) {
                throw new IllegalArgumentException(n2.q.g(i11, "Invalid end icon mode: "));
            }
            eVar = new j(mVar);
        }
        sparseArray.append(i11, eVar);
        return eVar;
    }

    public final int c() {
        int marginStart;
        if (d() || e()) {
            CheckableImageButton checkableImageButton = this.f25018h;
            marginStart = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginStart() + checkableImageButton.getMeasuredWidth();
        } else {
            marginStart = 0;
        }
        return this.f25027r.getPaddingEnd() + getPaddingEnd() + marginStart;
    }

    public final boolean d() {
        return this.f25013c.getVisibility() == 0 && this.f25018h.getVisibility() == 0;
    }

    public final boolean e() {
        return this.f25014d.getVisibility() == 0;
    }

    public final void f(boolean z5) {
        boolean z11;
        boolean zIsActivated;
        boolean z12;
        n nVarB = b();
        boolean zJ = nVarB.j();
        CheckableImageButton checkableImageButton = this.f25018h;
        boolean z13 = true;
        if (!zJ || (z12 = checkableImageButton.f9038e) == nVarB.k()) {
            z11 = false;
        } else {
            checkableImageButton.setChecked(!z12);
            z11 = true;
        }
        if (!(nVarB instanceof j) || (zIsActivated = checkableImageButton.isActivated()) == ((j) nVarB).f25003l) {
            z13 = z11;
        } else {
            checkableImageButton.setActivated(!zIsActivated);
        }
        if (z5 || z13) {
            g0.c(this.f25012b, checkableImageButton, this.f25021l);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final void g(int i11) {
        if (this.f25020j == i11) {
            return;
        }
        n nVarB = b();
        AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = this.f25031v;
        AccessibilityManager accessibilityManager = this.f25030u;
        if (touchExplorationStateChangeListener != null && accessibilityManager != null) {
            accessibilityManager.removeTouchExplorationStateChangeListener(touchExplorationStateChangeListener);
        }
        CharSequence text = null;
        this.f25031v = null;
        nVarB.r();
        this.f25020j = i11;
        Iterator it = this.k.iterator();
        if (it.hasNext()) {
            throw df.f.f(it);
        }
        h(i11 != 0);
        n nVarB2 = b();
        int iD = this.f25019i.f3102b;
        if (iD == 0) {
            iD = nVarB2.d();
        }
        Drawable drawableA = iD != 0 ? n0.a(getContext(), iD) : null;
        CheckableImageButton checkableImageButton = this.f25018h;
        checkableImageButton.setImageDrawable(drawableA);
        TextInputLayout textInputLayout = this.f25012b;
        if (drawableA != null) {
            g0.a(textInputLayout, checkableImageButton, this.f25021l, this.f25022m);
            g0.c(textInputLayout, checkableImageButton, this.f25021l);
        }
        int iC = nVarB2.c();
        if (iC != 0) {
            text = getResources().getText(iC);
        }
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
        checkableImageButton.setCheckable(nVarB2.j());
        if (!nVarB2.i(textInputLayout.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + textInputLayout.getBoxBackgroundMode() + " is not supported by the end icon mode " + i11);
        }
        nVarB2.q();
        AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListenerH = nVarB2.h();
        this.f25031v = touchExplorationStateChangeListenerH;
        if (touchExplorationStateChangeListenerH != null && accessibilityManager != null && isAttachedToWindow()) {
            accessibilityManager.addTouchExplorationStateChangeListener(this.f25031v);
        }
        View.OnClickListener onClickListenerF = nVarB2.f();
        View.OnLongClickListener onLongClickListener = this.f25025p;
        checkableImageButton.setOnClickListener(onClickListenerF);
        g0.d(checkableImageButton, onLongClickListener);
        EditText editText = this.f25029t;
        if (editText != null) {
            nVarB2.l(editText);
            j(nVarB2);
        }
        g0.a(textInputLayout, checkableImageButton, this.f25021l, this.f25022m);
        f(true);
    }

    public final void h(boolean z5) {
        if (d() != z5) {
            this.f25018h.setVisibility(z5 ? 0 : 8);
            k();
            m();
            this.f25012b.s();
        }
    }

    public final void i(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f25014d;
        checkableImageButton.setImageDrawable(drawable);
        l();
        g0.a(this.f25012b, checkableImageButton, this.f25015e, this.f25016f);
    }

    public final void j(n nVar) {
        if (this.f25029t == null) {
            return;
        }
        if (nVar.e() != null) {
            this.f25029t.setOnFocusChangeListener(nVar.e());
        }
        if (nVar.g() != null) {
            this.f25018h.setOnFocusChangeListener(nVar.g());
        }
    }

    public final void k() {
        int i11 = 8;
        this.f25013c.setVisibility((this.f25018h.getVisibility() != 0 || e()) ? 8 : 0);
        char c8 = (this.f25026q == null || this.f25028s) ? '\b' : (char) 0;
        if (d() || e() || c8 == 0) {
            i11 = 0;
        }
        setVisibility(i11);
    }

    public final void l() {
        CheckableImageButton checkableImageButton = this.f25014d;
        Drawable drawable = checkableImageButton.getDrawable();
        TextInputLayout textInputLayout = this.f25012b;
        checkableImageButton.setVisibility((drawable != null && textInputLayout.f9158l.f25058q && textInputLayout.o()) ? 0 : 8);
        k();
        m();
        if (this.f25020j != 0) {
            return;
        }
        textInputLayout.s();
    }

    public final void m() {
        TextInputLayout textInputLayout = this.f25012b;
        if (textInputLayout.f9153f == null) {
            return;
        }
        this.f25027r.setPaddingRelative(getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding), textInputLayout.f9153f.getPaddingTop(), (d() || e()) ? 0 : textInputLayout.f9153f.getPaddingEnd(), textInputLayout.f9153f.getPaddingBottom());
    }

    public final void n() {
        w0 w0Var = this.f25027r;
        int visibility = w0Var.getVisibility();
        boolean z5 = false;
        int i11 = (this.f25026q == null || this.f25028s) ? 8 : 0;
        if (visibility != i11) {
            n nVarB = b();
            if (i11 == 0) {
                z5 = true;
            }
            nVarB.o(z5);
        }
        k();
        w0Var.setVisibility(i11);
        this.f25012b.s();
    }
}
