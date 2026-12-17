package p;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class z1 implements o.a0 {
    public static final Method B;
    public static final Method C;
    public final y A;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f34030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ListAdapter f34031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public o1 f34032d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f34035g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f34036h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f34038j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f34039l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public x1 f34042o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public View f34043p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public AdapterView.OnItemClickListener f34044q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public AdapterView.OnItemSelectedListener f34045r;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Handler f34050w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Rect f34052y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f34053z;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f34033e = -2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f34034f = -2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f34037i = 1002;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f34040m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f34041n = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final w1 f34046s = new w1(this, 1);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final am.o f34047t = new am.o(this, 1);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final y1 f34048u = new y1(this);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final w1 f34049v = new w1(this, 0);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Rect f34051x = new Rect();

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                B = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
            }
            try {
                C = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
            }
        }
    }

    public z1(Context context, AttributeSet attributeSet, int i11, int i12) {
        int resourceId;
        this.f34030b = context;
        this.f34050w = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.a.f22655p, i11, 0);
        this.f34035g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.f34036h = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f34038j = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        y yVar = new y(context, attributeSet, i11, 0);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, i.a.f22659t, i11, 0);
        if (typedArrayObtainStyledAttributes2.hasValue(2)) {
            yVar.setOverlapAnchor(typedArrayObtainStyledAttributes2.getBoolean(2, false));
        }
        yVar.setBackgroundDrawable((!typedArrayObtainStyledAttributes2.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes2.getDrawable(0) : na.n0.a(context, resourceId));
        typedArrayObtainStyledAttributes2.recycle();
        this.A = yVar;
        yVar.setInputMethodMode(1);
    }

    @Override // o.a0
    public final boolean a() {
        return this.A.isShowing();
    }

    public final int b() {
        return this.f34035g;
    }

    public final void c(int i11) {
        this.f34035g = i11;
    }

    @Override // o.a0
    public final void dismiss() {
        y yVar = this.A;
        yVar.dismiss();
        yVar.setContentView(null);
        this.f34032d = null;
        this.f34050w.removeCallbacks(this.f34046s);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0227  */
    /* JADX WARN: Code duplicated, block: B:105:0x0235  */
    /* JADX WARN: Code duplicated, block: B:107:0x023b  */
    /* JADX WARN: Code duplicated, block: B:110:0x0249  */
    /* JADX WARN: Code duplicated, block: B:114:0x026e  */
    /* JADX WARN: Code duplicated, block: B:117:0x027a  */
    /* JADX WARN: Code duplicated, block: B:119:0x0280  */
    /* JADX WARN: Code duplicated, block: B:122:0x028f  */
    /* JADX WARN: Code duplicated, block: B:18:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:19:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:22:0x00be  */
    /* JADX WARN: Code duplicated, block: B:23:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:25:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:28:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:29:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:32:0x011d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0133  */
    /* JADX WARN: Code duplicated, block: B:37:0x013e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0141  */
    /* JADX WARN: Code duplicated, block: B:41:0x0151  */
    /* JADX WARN: Code duplicated, block: B:43:0x015c  */
    /* JADX WARN: Code duplicated, block: B:44:0x015f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0165  */
    /* JADX WARN: Code duplicated, block: B:47:0x0168  */
    /* JADX WARN: Code duplicated, block: B:49:0x016b  */
    /* JADX WARN: Code duplicated, block: B:52:0x0177  */
    /* JADX WARN: Code duplicated, block: B:54:0x017a  */
    /* JADX WARN: Code duplicated, block: B:55:0x017d  */
    /* JADX WARN: Code duplicated, block: B:57:0x0181  */
    /* JADX WARN: Code duplicated, block: B:59:0x0187  */
    /* JADX WARN: Code duplicated, block: B:60:0x018a  */
    /* JADX WARN: Code duplicated, block: B:62:0x0195  */
    /* JADX WARN: Code duplicated, block: B:64:0x019b  */
    /* JADX WARN: Code duplicated, block: B:66:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:68:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:72:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:73:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:75:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:78:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:80:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:81:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:83:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:86:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:87:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:89:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:93:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:95:0x0203  */
    /* JADX WARN: Code duplicated, block: B:98:0x0211  */
    @Override // o.a0
    public final void g() {
        int i11;
        boolean z5;
        int iA;
        int i12;
        int i13;
        int iMakeMeasureSpec;
        int iA2;
        int paddingBottom;
        int i14;
        boolean z11;
        int width;
        o1 o1Var;
        Method method;
        Method method2;
        int width2;
        int i15;
        int i16;
        int i17;
        o1 o1Var2 = this.f34032d;
        Context context = this.f34030b;
        y yVar = this.A;
        if (o1Var2 == null) {
            o1 o1VarQ = q(context, !this.f34053z);
            this.f34032d = o1VarQ;
            o1VarQ.setAdapter(this.f34031c);
            this.f34032d.setOnItemClickListener(this.f34044q);
            this.f34032d.setFocusable(true);
            this.f34032d.setFocusableInTouchMode(true);
            this.f34032d.setOnItemSelectedListener(new t1(this));
            this.f34032d.setOnScrollListener(this.f34048u);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f34045r;
            if (onItemSelectedListener != null) {
                this.f34032d.setOnItemSelectedListener(onItemSelectedListener);
            }
            yVar.setContentView(this.f34032d);
        }
        Drawable background = yVar.getBackground();
        Rect rect = this.f34051x;
        int i18 = 0;
        if (background != null) {
            background.getPadding(rect);
            int i19 = rect.top;
            i11 = rect.bottom + i19;
            if (!this.f34038j) {
                this.f34036h = -i19;
            }
            if (yVar.getInputMethodMode() == 2) {
                z5 = true;
            } else {
                z5 = false;
            }
            iA = u1.a(yVar, this.f34043p, this.f34036h, z5);
            i12 = this.f34033e;
            if (i12 == -1) {
                i14 = iA + i11;
            } else {
                i13 = this.f34034f;
                if (i13 != -2) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), IntCompanionObject.MIN_VALUE);
                } else if (i13 != -1) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i13, 1073741824);
                } else {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824);
                }
                iA2 = this.f34032d.a(iMakeMeasureSpec, iA);
                if (iA2 > 0) {
                    paddingBottom = this.f34032d.getPaddingBottom() + this.f34032d.getPaddingTop() + i11;
                } else {
                    paddingBottom = 0;
                }
                i14 = iA2 + paddingBottom;
            }
            if (yVar.getInputMethodMode() == 2) {
                z11 = true;
            } else {
                z11 = false;
            }
            yVar.setWindowLayoutType(this.f34037i);
            if (yVar.isShowing()) {
                if (this.f34043p.isAttachedToWindow()) {
                    width2 = this.f34034f;
                    if (width2 == -1) {
                        width2 = -1;
                    } else if (width2 == -2) {
                        width2 = this.f34043p.getWidth();
                    }
                    if (i12 == -1) {
                        if (z11) {
                            i12 = i14;
                        } else {
                            i12 = -1;
                        }
                        if (z11) {
                            if (this.f34034f == -1) {
                                i17 = -1;
                            } else {
                                i17 = 0;
                            }
                            yVar.setWidth(i17);
                            yVar.setHeight(0);
                        } else {
                            if (this.f34034f == -1) {
                                i18 = -1;
                            }
                            yVar.setWidth(i18);
                            yVar.setHeight(-1);
                        }
                    } else if (i12 == -2) {
                        i12 = i14;
                    }
                    yVar.setOutsideTouchable(true);
                    i15 = width2;
                    View view = this.f34043p;
                    int i21 = this.f34035g;
                    int i22 = this.f34036h;
                    if (i15 < 0) {
                        i16 = -1;
                    } else {
                        i16 = i15;
                    }
                    if (i12 < 0) {
                        i12 = -1;
                    }
                    yVar.update(view, i21, i22, i16, i12);
                    return;
                }
                return;
            }
            width = this.f34034f;
            if (width == -1) {
                width = -1;
            } else if (width == -2) {
                width = this.f34043p.getWidth();
            }
            if (i12 == -1) {
                i12 = -1;
            } else if (i12 == -2) {
                i12 = i14;
            }
            yVar.setWidth(width);
            yVar.setHeight(i12);
            if (Build.VERSION.SDK_INT <= 28) {
                method2 = B;
                if (method2 != null) {
                    try {
                        method2.invoke(yVar, Boolean.TRUE);
                    } catch (Exception unused) {
                    }
                }
                yVar.setOutsideTouchable(true);
                yVar.setTouchInterceptor(this.f34047t);
                if (this.f34039l) {
                    yVar.setOverlapAnchor(this.k);
                }
                if (Build.VERSION.SDK_INT <= 28) {
                    method = C;
                    if (method != null) {
                        try {
                            method.invoke(yVar, this.f34052y);
                        } catch (Exception unused2) {
                        }
                    }
                    yVar.showAsDropDown(this.f34043p, this.f34035g, this.f34036h, this.f34040m);
                    this.f34032d.setSelection(-1);
                    if (this.f34053z || this.f34032d.isInTouchMode()) {
                        o1Var = this.f34032d;
                        if (o1Var != null) {
                            o1Var.setListSelectionHidden(true);
                            o1Var.requestLayout();
                        }
                    }
                    if (!this.f34053z) {
                        this.f34050w.post(this.f34049v);
                    }
                }
                v1.a(yVar, this.f34052y);
                yVar.showAsDropDown(this.f34043p, this.f34035g, this.f34036h, this.f34040m);
                this.f34032d.setSelection(-1);
                if (this.f34053z) {
                    o1Var = this.f34032d;
                    if (o1Var != null) {
                        o1Var.setListSelectionHidden(true);
                        o1Var.requestLayout();
                    }
                } else {
                    o1Var = this.f34032d;
                    if (o1Var != null) {
                        o1Var.setListSelectionHidden(true);
                        o1Var.requestLayout();
                    }
                }
                if (!this.f34053z) {
                    this.f34050w.post(this.f34049v);
                }
            }
            v1.b(yVar, true);
            yVar.setOutsideTouchable(true);
            yVar.setTouchInterceptor(this.f34047t);
            if (this.f34039l) {
                yVar.setOverlapAnchor(this.k);
            }
            if (Build.VERSION.SDK_INT <= 28) {
                method = C;
                if (method != null) {
                    method.invoke(yVar, this.f34052y);
                }
                yVar.showAsDropDown(this.f34043p, this.f34035g, this.f34036h, this.f34040m);
                this.f34032d.setSelection(-1);
                if (this.f34053z) {
                    o1Var = this.f34032d;
                    if (o1Var != null) {
                        o1Var.setListSelectionHidden(true);
                        o1Var.requestLayout();
                    }
                } else {
                    o1Var = this.f34032d;
                    if (o1Var != null) {
                        o1Var.setListSelectionHidden(true);
                        o1Var.requestLayout();
                    }
                }
                if (!this.f34053z) {
                    this.f34050w.post(this.f34049v);
                }
            }
            v1.a(yVar, this.f34052y);
            yVar.showAsDropDown(this.f34043p, this.f34035g, this.f34036h, this.f34040m);
            this.f34032d.setSelection(-1);
            if (this.f34053z) {
                o1Var = this.f34032d;
                if (o1Var != null) {
                    o1Var.setListSelectionHidden(true);
                    o1Var.requestLayout();
                }
            } else {
                o1Var = this.f34032d;
                if (o1Var != null) {
                    o1Var.setListSelectionHidden(true);
                    o1Var.requestLayout();
                }
            }
            if (!this.f34053z) {
                this.f34050w.post(this.f34049v);
            }
        }
        rect.setEmpty();
        i11 = 0;
        if (yVar.getInputMethodMode() == 2) {
            z5 = true;
        } else {
            z5 = false;
        }
        iA = u1.a(yVar, this.f34043p, this.f34036h, z5);
        i12 = this.f34033e;
        if (i12 == -1) {
            i14 = iA + i11;
        } else {
            i13 = this.f34034f;
            if (i13 != -2) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), IntCompanionObject.MIN_VALUE);
            } else if (i13 != -1) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i13, 1073741824);
            } else {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824);
            }
            iA2 = this.f34032d.a(iMakeMeasureSpec, iA);
            if (iA2 > 0) {
                paddingBottom = this.f34032d.getPaddingBottom() + this.f34032d.getPaddingTop() + i11;
            } else {
                paddingBottom = 0;
            }
            i14 = iA2 + paddingBottom;
        }
        if (yVar.getInputMethodMode() == 2) {
            z11 = true;
        } else {
            z11 = false;
        }
        yVar.setWindowLayoutType(this.f34037i);
        if (yVar.isShowing()) {
            if (this.f34043p.isAttachedToWindow()) {
                return;
            }
            width2 = this.f34034f;
            if (width2 == -1) {
                width2 = -1;
            } else if (width2 == -2) {
                width2 = this.f34043p.getWidth();
            }
            if (i12 == -1) {
                if (z11) {
                    i12 = i14;
                } else {
                    i12 = -1;
                }
                if (z11) {
                    if (this.f34034f == -1) {
                        i17 = -1;
                    } else {
                        i17 = 0;
                    }
                    yVar.setWidth(i17);
                    yVar.setHeight(0);
                } else {
                    if (this.f34034f == -1) {
                        i18 = -1;
                    }
                    yVar.setWidth(i18);
                    yVar.setHeight(-1);
                }
            } else if (i12 == -2) {
                i12 = i14;
            }
            yVar.setOutsideTouchable(true);
            i15 = width2;
            View view2 = this.f34043p;
            int i23 = this.f34035g;
            int i24 = this.f34036h;
            if (i15 < 0) {
                i16 = -1;
            } else {
                i16 = i15;
            }
            if (i12 < 0) {
                i12 = -1;
            }
            yVar.update(view2, i23, i24, i16, i12);
            return;
        }
        width = this.f34034f;
        if (width == -1) {
            width = -1;
        } else if (width == -2) {
            width = this.f34043p.getWidth();
        }
        if (i12 == -1) {
            i12 = -1;
        } else if (i12 == -2) {
            i12 = i14;
        }
        yVar.setWidth(width);
        yVar.setHeight(i12);
        if (Build.VERSION.SDK_INT <= 28) {
            method2 = B;
            if (method2 != null) {
                method2.invoke(yVar, Boolean.TRUE);
            }
            yVar.setOutsideTouchable(true);
            yVar.setTouchInterceptor(this.f34047t);
            if (this.f34039l) {
                yVar.setOverlapAnchor(this.k);
            }
            if (Build.VERSION.SDK_INT <= 28) {
                method = C;
                if (method != null) {
                    method.invoke(yVar, this.f34052y);
                }
                yVar.showAsDropDown(this.f34043p, this.f34035g, this.f34036h, this.f34040m);
                this.f34032d.setSelection(-1);
                if (this.f34053z) {
                    o1Var = this.f34032d;
                    if (o1Var != null) {
                        o1Var.setListSelectionHidden(true);
                        o1Var.requestLayout();
                    }
                } else {
                    o1Var = this.f34032d;
                    if (o1Var != null) {
                        o1Var.setListSelectionHidden(true);
                        o1Var.requestLayout();
                    }
                }
                if (!this.f34053z) {
                    this.f34050w.post(this.f34049v);
                }
            }
            v1.a(yVar, this.f34052y);
            yVar.showAsDropDown(this.f34043p, this.f34035g, this.f34036h, this.f34040m);
            this.f34032d.setSelection(-1);
            if (this.f34053z) {
                o1Var = this.f34032d;
                if (o1Var != null) {
                    o1Var.setListSelectionHidden(true);
                    o1Var.requestLayout();
                }
            } else {
                o1Var = this.f34032d;
                if (o1Var != null) {
                    o1Var.setListSelectionHidden(true);
                    o1Var.requestLayout();
                }
            }
            if (!this.f34053z) {
                this.f34050w.post(this.f34049v);
            }
        }
        v1.b(yVar, true);
        yVar.setOutsideTouchable(true);
        yVar.setTouchInterceptor(this.f34047t);
        if (this.f34039l) {
            yVar.setOverlapAnchor(this.k);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            method = C;
            if (method != null) {
                method.invoke(yVar, this.f34052y);
            }
            yVar.showAsDropDown(this.f34043p, this.f34035g, this.f34036h, this.f34040m);
            this.f34032d.setSelection(-1);
            if (this.f34053z) {
                o1Var = this.f34032d;
                if (o1Var != null) {
                    o1Var.setListSelectionHidden(true);
                    o1Var.requestLayout();
                }
            } else {
                o1Var = this.f34032d;
                if (o1Var != null) {
                    o1Var.setListSelectionHidden(true);
                    o1Var.requestLayout();
                }
            }
            if (!this.f34053z) {
                this.f34050w.post(this.f34049v);
            }
        }
        v1.a(yVar, this.f34052y);
        yVar.showAsDropDown(this.f34043p, this.f34035g, this.f34036h, this.f34040m);
        this.f34032d.setSelection(-1);
        if (this.f34053z) {
            o1Var = this.f34032d;
            if (o1Var != null) {
                o1Var.setListSelectionHidden(true);
                o1Var.requestLayout();
            }
        } else {
            o1Var = this.f34032d;
            if (o1Var != null) {
                o1Var.setListSelectionHidden(true);
                o1Var.requestLayout();
            }
        }
        if (!this.f34053z) {
            this.f34050w.post(this.f34049v);
        }
    }

    public final Drawable h() {
        return this.A.getBackground();
    }

    @Override // o.a0
    public final o1 i() {
        return this.f34032d;
    }

    public final void k(Drawable drawable) {
        this.A.setBackgroundDrawable(drawable);
    }

    public final void l(int i11) {
        this.f34036h = i11;
        this.f34038j = true;
    }

    public final int o() {
        if (this.f34038j) {
            return this.f34036h;
        }
        return 0;
    }

    public void p(ListAdapter listAdapter) {
        x1 x1Var = this.f34042o;
        if (x1Var == null) {
            this.f34042o = new x1(this);
        } else {
            ListAdapter listAdapter2 = this.f34031c;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(x1Var);
            }
        }
        this.f34031c = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f34042o);
        }
        o1 o1Var = this.f34032d;
        if (o1Var != null) {
            o1Var.setAdapter(this.f34031c);
        }
    }

    public o1 q(Context context, boolean z5) {
        return new o1(context, z5);
    }

    public final void r(int i11) {
        Drawable background = this.A.getBackground();
        if (background == null) {
            this.f34034f = i11;
            return;
        }
        Rect rect = this.f34051x;
        background.getPadding(rect);
        this.f34034f = rect.left + rect.right + i11;
    }
}
