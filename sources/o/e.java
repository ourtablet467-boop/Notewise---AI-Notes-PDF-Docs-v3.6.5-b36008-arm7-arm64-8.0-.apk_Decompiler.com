package o;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.yygg.note.app.R;
import java.lang.reflect.Method;
import java.util.ArrayList;
import p.b2;
import p.c2;
import p.e2;
import p.o1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e extends s implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public boolean A;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f31135c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f31136d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f31137e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f31138f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Handler f31139g;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public View f31146o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public View f31147p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f31148q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f31149r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f31150s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f31151t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f31152u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f31154w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public v f31155x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ViewTreeObserver f31156y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public PopupWindow.OnDismissListener f31157z;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f31140h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f31141i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final bz.d f31142j = new bz.d(this, 6);
    public final eb.b k = new eb.b(this, 3);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final j.p f31143l = new j.p(this, 13);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f31144m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f31145n = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f31153v = false;

    public e(Context context, View view, int i11, boolean z5) {
        int i12 = 0;
        this.f31135c = context;
        this.f31146o = view;
        this.f31137e = i11;
        this.f31138f = z5;
        if (view.getLayoutDirection() != 1) {
            i12 = 1;
        }
        this.f31148q = i12;
        Resources resources = context.getResources();
        this.f31136d = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f31139g = new Handler();
    }

    @Override // o.a0
    public final boolean a() {
        ArrayList arrayList = this.f31141i;
        return arrayList.size() > 0 && ((d) arrayList.get(0)).f31132a.A.isShowing();
    }

    @Override // o.w
    public final void b(boolean z5) {
        ArrayList arrayList = this.f31141i;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            ListAdapter adapter = ((d) obj).f31132a.f34032d.getAdapter();
            (adapter instanceof HeaderViewListAdapter ? (h) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (h) adapter).notifyDataSetChanged();
        }
    }

    @Override // o.w
    public final void c(k kVar, boolean z5) {
        ArrayList arrayList = this.f31141i;
        int size = arrayList.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                i11 = -1;
                break;
            } else if (kVar == ((d) arrayList.get(i11)).f31133b) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 < 0) {
            return;
        }
        int i12 = i11 + 1;
        if (i12 < arrayList.size()) {
            ((d) arrayList.get(i12)).f31133b.c(false);
        }
        d dVar = (d) arrayList.remove(i11);
        k kVar2 = dVar.f31133b;
        e2 e2Var = dVar.f31132a;
        p.y yVar = e2Var.A;
        kVar2.r(this);
        if (this.A) {
            b2.b(yVar, null);
            yVar.setAnimationStyle(0);
        }
        e2Var.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.f31148q = ((d) arrayList.get(size2 - 1)).f31134c;
        } else {
            this.f31148q = this.f31146o.getLayoutDirection() == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z5) {
                ((d) arrayList.get(0)).f31133b.c(false);
            }
            return;
        }
        dismiss();
        v vVar = this.f31155x;
        if (vVar != null) {
            vVar.c(kVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.f31156y;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f31156y.removeGlobalOnLayoutListener(this.f31142j);
            }
            this.f31156y = null;
        }
        this.f31147p.removeOnAttachStateChangeListener(this.k);
        this.f31157z.onDismiss();
    }

    @Override // o.a0
    public final void dismiss() {
        ArrayList arrayList = this.f31141i;
        int size = arrayList.size();
        if (size > 0) {
            d[] dVarArr = (d[]) arrayList.toArray(new d[size]);
            for (int i11 = size - 1; i11 >= 0; i11--) {
                d dVar = dVarArr[i11];
                if (dVar.f31132a.A.isShowing()) {
                    dVar.f31132a.dismiss();
                }
            }
        }
    }

    @Override // o.w
    public final boolean e() {
        return false;
    }

    @Override // o.w
    public final boolean f(c0 c0Var) {
        ArrayList arrayList = this.f31141i;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            d dVar = (d) obj;
            if (c0Var == dVar.f31133b) {
                dVar.f31132a.f34032d.requestFocus();
                return true;
            }
        }
        if (!c0Var.hasVisibleItems()) {
            return false;
        }
        n(c0Var);
        v vVar = this.f31155x;
        if (vVar != null) {
            vVar.r(c0Var);
        }
        return true;
    }

    @Override // o.a0
    public final void g() {
        if (a()) {
            return;
        }
        ArrayList arrayList = this.f31140h;
        int size = arrayList.size();
        boolean z5 = false;
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            w((k) obj);
        }
        arrayList.clear();
        View view = this.f31146o;
        this.f31147p = view;
        if (view != null) {
            if (this.f31156y == null) {
                z5 = true;
            }
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f31156y = viewTreeObserver;
            if (z5) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f31142j);
            }
            this.f31147p.addOnAttachStateChangeListener(this.k);
        }
    }

    @Override // o.w
    public final void h(Parcelable parcelable) {
    }

    @Override // o.a0
    public final o1 i() {
        ArrayList arrayList = this.f31141i;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((d) n2.q.f(1, arrayList)).f31132a.f34032d;
    }

    @Override // o.w
    public final void k(v vVar) {
        this.f31155x = vVar;
    }

    @Override // o.w
    public final Parcelable l() {
        return null;
    }

    @Override // o.s
    public final void n(k kVar) {
        kVar.b(this, this.f31135c);
        if (a()) {
            w(kVar);
        } else {
            this.f31140h.add(kVar);
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        d dVar;
        ArrayList arrayList = this.f31141i;
        int size = arrayList.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                dVar = null;
                break;
            }
            dVar = (d) arrayList.get(i11);
            if (!dVar.f31132a.A.isShowing()) {
                break;
            } else {
                i11++;
            }
        }
        if (dVar != null) {
            dVar.f31133b.c(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i11, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i11 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // o.s
    public final void p(View view) {
        if (this.f31146o != view) {
            this.f31146o = view;
            this.f31145n = Gravity.getAbsoluteGravity(this.f31144m, view.getLayoutDirection());
        }
    }

    @Override // o.s
    public final void q(boolean z5) {
        this.f31153v = z5;
    }

    @Override // o.s
    public final void r(int i11) {
        if (this.f31144m != i11) {
            this.f31144m = i11;
            this.f31145n = Gravity.getAbsoluteGravity(i11, this.f31146o.getLayoutDirection());
        }
    }

    @Override // o.s
    public final void s(int i11) {
        this.f31149r = true;
        this.f31151t = i11;
    }

    @Override // o.s
    public final void t(PopupWindow.OnDismissListener onDismissListener) {
        this.f31157z = onDismissListener;
    }

    @Override // o.s
    public final void u(boolean z5) {
        this.f31154w = z5;
    }

    @Override // o.s
    public final void v(int i11) {
        this.f31150s = true;
        this.f31152u = i11;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x011b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x010d  */
    /* JADX WARN: Code duplicated, block: B:57:0x0117  */
    /* JADX WARN: Code duplicated, block: B:61:0x0125  */
    /* JADX WARN: Code duplicated, block: B:64:0x0156  */
    /* JADX WARN: Code duplicated, block: B:66:0x0162  */
    /* JADX WARN: Code duplicated, block: B:67:0x0166  */
    /* JADX WARN: Code duplicated, block: B:68:0x016b  */
    /* JADX WARN: Code duplicated, block: B:72:0x0173  */
    /* JADX WARN: Code duplicated, block: B:73:0x0176  */
    /* JADX WARN: Code duplicated, block: B:76:0x0182 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x0185  */
    /* JADX WARN: Code duplicated, block: B:79:0x018c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x018e  */
    /* JADX WARN: Code duplicated, block: B:81:0x0193  */
    /* JADX WARN: Code duplicated, block: B:83:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:85:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:88:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:91:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:92:0x01bc  */
    public final void w(k kVar) {
        boolean z5;
        int i11;
        d dVar;
        View childAt;
        Rect rect;
        Rect rect2;
        int i12;
        p.y yVar;
        o1 o1Var;
        int[] iArr;
        Rect rect3;
        int i13;
        int i14;
        boolean z11;
        Method method;
        MenuItem item;
        h hVar;
        int headersCount;
        int firstVisiblePosition;
        Context context = this.f31135c;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        h hVar2 = new h(kVar, layoutInflaterFrom, this.f31138f, R.layout.abc_cascading_menu_item_layout);
        if (!a() && this.f31153v) {
            hVar2.f31168c = true;
        } else if (a()) {
            int size = kVar.f31178g.size();
            int i15 = 0;
            while (true) {
                if (i15 >= size) {
                    z5 = false;
                    break;
                }
                MenuItem item2 = kVar.getItem(i15);
                if (item2.isVisible() && item2.getIcon() != null) {
                    z5 = true;
                    break;
                }
                i15++;
            }
            hVar2.f31168c = z5;
        }
        int iO = s.o(hVar2, context, this.f31136d);
        e2 e2Var = new e2(context, null, this.f31137e, 0);
        e2Var.D = this.f31143l;
        e2Var.f34044q = this;
        e2Var.A.setOnDismissListener(this);
        e2Var.f34043p = this.f31146o;
        e2Var.f34040m = this.f31145n;
        e2Var.f34053z = true;
        e2Var.A.setFocusable(true);
        e2Var.A.setInputMethodMode(2);
        e2Var.p(hVar2);
        e2Var.r(iO);
        e2Var.f34040m = this.f31145n;
        ArrayList arrayList = this.f31141i;
        if (arrayList.size() > 0) {
            dVar = (d) n2.q.f(1, arrayList);
            k kVar2 = dVar.f31133b;
            int size2 = kVar2.f31178g.size();
            int i16 = 0;
            while (true) {
                if (i16 >= size2) {
                    item = null;
                    break;
                }
                item = kVar2.getItem(i16);
                if (item.hasSubMenu() && kVar == item.getSubMenu()) {
                    break;
                } else {
                    i16++;
                }
            }
            if (item == null) {
                i11 = 1;
                childAt = null;
            } else {
                o1 o1Var2 = dVar.f31132a.f34032d;
                ListAdapter adapter = o1Var2.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    hVar = (h) headerViewListAdapter.getWrappedAdapter();
                } else {
                    hVar = (h) adapter;
                    headersCount = 0;
                }
                int count = hVar.getCount();
                i11 = 1;
                int i17 = 0;
                while (true) {
                    if (i17 >= count) {
                        i17 = -1;
                        break;
                    } else if (item == hVar.getItem(i17)) {
                        break;
                    } else {
                        i17++;
                    }
                }
                if (i17 != -1 && (firstVisiblePosition = (i17 + headersCount) - o1Var2.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < o1Var2.getChildCount()) {
                    childAt = o1Var2.getChildAt(firstVisiblePosition);
                }
            }
            if (childAt != null) {
                i12 = Build.VERSION.SDK_INT;
                yVar = e2Var.A;
                if (i12 <= 28) {
                    method = e2.E;
                    if (method != null) {
                        try {
                            method.invoke(yVar, Boolean.FALSE);
                        } catch (Exception unused) {
                        }
                    }
                } else {
                    c2.a(yVar, false);
                }
                b2.a(e2Var.A, null);
                o1Var = ((d) arrayList.get(arrayList.size() - 1)).f31132a.f34032d;
                iArr = new int[2];
                o1Var.getLocationOnScreen(iArr);
                rect3 = new Rect();
                this.f31147p.getWindowVisibleDisplayFrame(rect3);
                if (this.f31148q == i11) {
                    if (o1Var.getWidth() + iArr[0] + iO > rect3.right) {
                        i14 = 0;
                        i13 = 1;
                    } else {
                        i13 = 1;
                        i14 = 1;
                    }
                } else if (iArr[0] - iO < 0) {
                    i13 = 1;
                    i14 = 1;
                } else {
                    i14 = 0;
                    i13 = 1;
                }
                if (i14 == i13) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                this.f31148q = i14;
                e2Var.f34043p = childAt;
                if ((this.f31145n & 5) == 5) {
                    if (!z11) {
                        iO = 0 - childAt.getWidth();
                    }
                } else if (z11) {
                    iO = childAt.getWidth();
                } else {
                    iO = 0 - iO;
                }
                e2Var.f34035g = iO;
                e2Var.f34039l = true;
                e2Var.k = true;
                e2Var.l(0);
            } else {
                if (this.f31149r) {
                    e2Var.f34035g = this.f31151t;
                }
                if (this.f31150s) {
                    e2Var.l(this.f31152u);
                }
                rect = this.f31232b;
                if (rect != null) {
                    rect2 = new Rect(rect);
                } else {
                    rect2 = null;
                }
                e2Var.f34052y = rect2;
            }
            arrayList.add(new d(e2Var, kVar, this.f31148q));
            e2Var.g();
            o1 o1Var3 = e2Var.f34032d;
            o1Var3.setOnKeyListener(this);
            if (dVar == null || !this.f31154w || kVar.f31184n == null) {
                return;
            }
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) o1Var3, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(kVar.f31184n);
            o1Var3.addHeaderView(frameLayout, null, false);
            e2Var.g();
            return;
        }
        i11 = 1;
        dVar = null;
        childAt = null;
        if (childAt != null) {
            i12 = Build.VERSION.SDK_INT;
            yVar = e2Var.A;
            if (i12 <= 28) {
                method = e2.E;
                if (method != null) {
                    method.invoke(yVar, Boolean.FALSE);
                }
            } else {
                c2.a(yVar, false);
            }
            b2.a(e2Var.A, null);
            o1Var = ((d) arrayList.get(arrayList.size() - 1)).f31132a.f34032d;
            iArr = new int[2];
            o1Var.getLocationOnScreen(iArr);
            rect3 = new Rect();
            this.f31147p.getWindowVisibleDisplayFrame(rect3);
            if (this.f31148q == i11) {
                if (o1Var.getWidth() + iArr[0] + iO > rect3.right) {
                    i14 = 0;
                    i13 = 1;
                } else {
                    i13 = 1;
                    i14 = 1;
                }
            } else if (iArr[0] - iO < 0) {
                i13 = 1;
                i14 = 1;
            } else {
                i14 = 0;
                i13 = 1;
            }
            if (i14 == i13) {
                z11 = true;
            } else {
                z11 = false;
            }
            this.f31148q = i14;
            e2Var.f34043p = childAt;
            if ((this.f31145n & 5) == 5) {
                if (!z11) {
                    iO = 0 - childAt.getWidth();
                }
            } else if (z11) {
                iO = childAt.getWidth();
            } else {
                iO = 0 - iO;
            }
            e2Var.f34035g = iO;
            e2Var.f34039l = true;
            e2Var.k = true;
            e2Var.l(0);
        } else {
            if (this.f31149r) {
                e2Var.f34035g = this.f31151t;
            }
            if (this.f31150s) {
                e2Var.l(this.f31152u);
            }
            rect = this.f31232b;
            if (rect != null) {
                rect2 = new Rect(rect);
            } else {
                rect2 = null;
            }
            e2Var.f34052y = rect2;
        }
        arrayList.add(new d(e2Var, kVar, this.f31148q));
        e2Var.g();
        o1 o1Var4 = e2Var.f34032d;
        o1Var4.setOnKeyListener(this);
        if (dVar == null) {
        }
    }
}
