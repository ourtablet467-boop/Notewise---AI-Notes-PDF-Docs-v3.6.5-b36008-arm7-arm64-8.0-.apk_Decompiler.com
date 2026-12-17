package p;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.yygg.note.app.R;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class o1 extends ListView {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f33915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f33916c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33917d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33918e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f33919f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f33920g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public m1 f33921h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f33922i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f33923j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public y0.e f33924l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public jc.x f33925m;

    public o1(Context context, boolean z5) {
        super(context, null, R.attr.dropDownListViewStyle);
        this.f33915b = new Rect();
        this.f33916c = 0;
        this.f33917d = 0;
        this.f33918e = 0;
        this.f33919f = 0;
        this.f33923j = z5;
        setCacheColorHint(0);
    }

    public final int a(int i11, int i12) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int measuredHeight = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i13 = 0;
        View view = null;
        for (int i14 = 0; i14 < count; i14++) {
            int itemViewType = adapter.getItemViewType(i14);
            if (itemViewType != i13) {
                view = null;
                i13 = itemViewType;
            }
            view = adapter.getView(i14, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i15 = layoutParams.height;
            view.measure(i11, i15 > 0 ? View.MeasureSpec.makeMeasureSpec(i15, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i14 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i12) {
                return i12;
            }
        }
        return measuredHeight;
    }

    /* JADX WARN: Code duplicated, block: B:82:0x0159  */
    /* JADX WARN: Code duplicated, block: B:84:0x0170  */
    /* JADX WARN: Code duplicated, block: B:86:0x0175  */
    /* JADX WARN: Code duplicated, block: B:88:0x0179  */
    /* JADX WARN: Code duplicated, block: B:90:0x018c  */
    /* JADX WARN: Code duplicated, block: B:92:0x0190  */
    /* JADX WARN: Code duplicated, block: B:94:0x0194  */
    /* JADX WARN: Code duplicated, block: B:9:0x0019  */
    public final boolean b(MotionEvent motionEvent, int i11) {
        boolean z5;
        boolean zA;
        View childAt;
        View childAt2;
        y0.e eVar;
        int actionMasked = motionEvent.getActionMasked();
        boolean z11 = false;
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                z5 = true;
            } else if (actionMasked != 3) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5 || z11) {
                this.k = false;
                setPressed(false);
                drawableStateChanged();
                childAt2 = getChildAt(this.f33920g - getFirstVisiblePosition());
                if (childAt2 != null) {
                    childAt2.setPressed(false);
                }
            }
            if (z5) {
                if (this.f33924l == null) {
                    this.f33924l = new y0.e(this);
                }
                y0.e eVar2 = this.f33924l;
                boolean z12 = eVar2.f45804q;
                eVar2.f45804q = true;
                eVar2.onTouch(this, motionEvent);
            } else {
                eVar = this.f33924l;
                if (eVar != null) {
                    if (eVar.f45804q) {
                        eVar.d();
                    }
                    eVar.f45804q = false;
                }
            }
            return z5;
        }
        z5 = false;
        int iFindPointerIndex = motionEvent.findPointerIndex(i11);
        if (iFindPointerIndex < 0) {
            z5 = false;
        } else {
            int x8 = (int) motionEvent.getX(iFindPointerIndex);
            int y7 = (int) motionEvent.getY(iFindPointerIndex);
            int iPointToPosition = pointToPosition(x8, y7);
            if (iPointToPosition == -1) {
                z11 = true;
            } else {
                View childAt3 = getChildAt(iPointToPosition - getFirstVisiblePosition());
                float f10 = x8;
                float f11 = y7;
                this.k = true;
                int i12 = Build.VERSION.SDK_INT;
                j1.a(this, f10, f11);
                if (!isPressed()) {
                    setPressed(true);
                }
                layoutChildren();
                int i13 = this.f33920g;
                if (i13 != -1 && (childAt = getChildAt(i13 - getFirstVisiblePosition())) != null && childAt != childAt3 && childAt.isPressed()) {
                    childAt.setPressed(false);
                }
                this.f33920g = iPointToPosition;
                j1.a(childAt3, f10 - childAt3.getLeft(), f11 - childAt3.getTop());
                if (!childAt3.isPressed()) {
                    childAt3.setPressed(true);
                }
                Drawable selector = getSelector();
                boolean z13 = (selector == null || iPointToPosition == -1) ? false : true;
                if (z13) {
                    selector.setVisible(false, false);
                }
                int left = childAt3.getLeft();
                int top = childAt3.getTop();
                int right = childAt3.getRight();
                int bottom = childAt3.getBottom();
                Rect rect = this.f33915b;
                rect.set(left, top, right, bottom);
                rect.left -= this.f33916c;
                rect.top -= this.f33917d;
                rect.right += this.f33918e;
                rect.bottom += this.f33919f;
                if (i12 >= 33) {
                    zA = l1.a(this);
                } else {
                    Field field = n1.f33874a;
                    if (field != null) {
                        try {
                            zA = field.getBoolean(this);
                        } catch (IllegalAccessException e10) {
                            e10.printStackTrace();
                            zA = false;
                        }
                    } else {
                        zA = false;
                    }
                }
                if (childAt3.isEnabled() != zA) {
                    boolean z14 = !zA;
                    if (Build.VERSION.SDK_INT >= 33) {
                        l1.b(this, z14);
                    } else {
                        Field field2 = n1.f33874a;
                        if (field2 != null) {
                            try {
                                field2.set(this, Boolean.valueOf(z14));
                            } catch (IllegalAccessException e11) {
                                e11.printStackTrace();
                            }
                        }
                    }
                    if (iPointToPosition != -1) {
                        refreshDrawableState();
                    }
                }
                if (z13) {
                    float fExactCenterX = rect.exactCenterX();
                    float fExactCenterY = rect.exactCenterY();
                    selector.setVisible(getVisibility() == 0, false);
                    selector.setHotspot(fExactCenterX, fExactCenterY);
                }
                Drawable selector2 = getSelector();
                if (selector2 != null && iPointToPosition != -1) {
                    selector2.setHotspot(f10, f11);
                }
                m1 m1Var = this.f33921h;
                if (m1Var != null) {
                    m1Var.f33871c = false;
                }
                refreshDrawableState();
                if (actionMasked == 1) {
                    performItemClick(childAt3, iPointToPosition, getItemIdAtPosition(iPointToPosition));
                }
                z5 = true;
                z11 = false;
            }
        }
        if (z5) {
            this.k = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.f33920g - getFirstVisiblePosition());
            if (childAt2 != null) {
                childAt2.setPressed(false);
            }
        } else {
            this.k = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.f33920g - getFirstVisiblePosition());
            if (childAt2 != null) {
                childAt2.setPressed(false);
            }
        }
        if (z5) {
            if (this.f33924l == null) {
                this.f33924l = new y0.e(this);
            }
            y0.e eVar3 = this.f33924l;
            boolean z15 = eVar3.f45804q;
            eVar3.f45804q = true;
            eVar3.onTouch(this, motionEvent);
        } else {
            eVar = this.f33924l;
            if (eVar != null) {
                if (eVar.f45804q) {
                    eVar.d();
                }
                eVar.f45804q = false;
            }
        }
        return z5;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable selector;
        Rect rect = this.f33915b;
        if (!rect.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(rect);
            selector.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        if (this.f33925m != null) {
            return;
        }
        super.drawableStateChanged();
        m1 m1Var = this.f33921h;
        if (m1Var != null) {
            m1Var.f33871c = true;
        }
        Drawable selector = getSelector();
        if (selector != null && this.k && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean hasFocus() {
        return this.f33923j || super.hasFocus();
    }

    @Override // android.view.View
    public final boolean hasWindowFocus() {
        return this.f33923j || super.hasWindowFocus();
    }

    @Override // android.view.View
    public final boolean isFocused() {
        return this.f33923j || super.isFocused();
    }

    @Override // android.view.View
    public final boolean isInTouchMode() {
        if (!this.f33923j || !this.f33922i) {
            if (!super.isInTouchMode()) {
                return false;
            }
        }
        return true;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.f33925m = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int i11 = Build.VERSION.SDK_INT;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f33925m == null) {
            jc.x xVar = new jc.x(this, 5);
            this.f33925m = xVar;
            post(xVar);
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked != 9 && actionMasked != 7) {
            setSelection(-1);
            return zOnHoverEvent;
        }
        int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
            View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
            if (childAt.isEnabled()) {
                requestFocus();
                if (i11 < 30 || !k1.f33853d) {
                    setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
                } else {
                    try {
                        k1.f33850a.invoke(this, Integer.valueOf(iPointToPosition), childAt, Boolean.FALSE, -1, -1);
                        k1.f33851b.invoke(this, Integer.valueOf(iPointToPosition));
                        k1.f33852c.invoke(this, Integer.valueOf(iPointToPosition));
                    } catch (IllegalAccessException e10) {
                        e10.printStackTrace();
                    } catch (InvocationTargetException e11) {
                        e11.printStackTrace();
                    }
                }
            }
            Drawable selector = getSelector();
            if (selector != null && this.k && isPressed()) {
                selector.setState(getDrawableState());
            }
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f33920g = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        jc.x xVar = this.f33925m;
        if (xVar != null) {
            o1 o1Var = (o1) xVar.f25096c;
            o1Var.f33925m = null;
            o1Var.removeCallbacks(xVar);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z5) {
        this.f33922i = z5;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        m1 m1Var;
        if (drawable != null) {
            m1Var = new m1();
            Drawable drawable2 = m1Var.f33870b;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            m1Var.f33870b = drawable;
            if (drawable != null) {
                drawable.setCallback(m1Var);
            }
            m1Var.f33871c = true;
        } else {
            m1Var = null;
        }
        this.f33921h = m1Var;
        super.setSelector(m1Var);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f33916c = rect.left;
        this.f33917d = rect.top;
        this.f33918e = rect.right;
        this.f33919f = rect.bottom;
    }
}
