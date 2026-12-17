package v0;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ViewParent f41893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ViewParent f41894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ViewGroup f41895c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f41896d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f41897e;

    public r(ViewGroup viewGroup) {
        this.f41895c = viewGroup;
    }

    public final boolean a(float f10, float f11, boolean z5) {
        ViewParent viewParentE;
        if (this.f41896d && (viewParentE = e(0)) != null) {
            try {
                return viewParentE.onNestedFling(this.f41895c, f10, f11, z5);
            } catch (AbstractMethodError unused) {
                Objects.toString(viewParentE);
            }
        }
        return false;
    }

    public final boolean b(float f10, float f11) {
        ViewParent viewParentE;
        if (this.f41896d && (viewParentE = e(0)) != null) {
            try {
                return viewParentE.onNestedPreFling(this.f41895c, f10, f11);
            } catch (AbstractMethodError unused) {
                Objects.toString(viewParentE);
            }
        }
        return false;
    }

    public final boolean c(int i11, int i12, int i13, int[] iArr, int[] iArr2) {
        ViewParent viewParentE;
        int i14;
        int i15;
        int[] iArr3;
        if (!this.f41896d || (viewParentE = e(i13)) == null) {
            return false;
        }
        if (i11 == 0 && i12 == 0) {
            if (iArr2 == null) {
                return false;
            }
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
        ViewGroup viewGroup = this.f41895c;
        if (iArr2 != null) {
            viewGroup.getLocationInWindow(iArr2);
            i14 = iArr2[0];
            i15 = iArr2[1];
        } else {
            i14 = 0;
            i15 = 0;
        }
        if (iArr == null) {
            if (this.f41897e == null) {
                this.f41897e = new int[2];
            }
            iArr3 = this.f41897e;
        } else {
            iArr3 = iArr;
        }
        iArr3[0] = 0;
        iArr3[1] = 0;
        if (viewParentE instanceof s) {
            ((s) viewParentE).f(viewGroup, i11, i12, iArr3, i13);
        } else if (i13 == 0) {
            try {
                viewParentE.onNestedPreScroll(viewGroup, i11, i12, iArr3);
            } catch (AbstractMethodError unused) {
                Objects.toString(viewParentE);
            }
        }
        if (iArr2 != null) {
            viewGroup.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i14;
            iArr2[1] = iArr2[1] - i15;
        }
        return (iArr3[0] == 0 && iArr3[1] == 0) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x008e  */
    public final boolean d(int i11, int i12, int i13, int i14, int[] iArr, int i15, int[] iArr2) {
        ViewParent viewParentE;
        int i16;
        int i17;
        int[] iArr3;
        ViewGroup viewGroup;
        if (this.f41896d && (viewParentE = e(i15)) != null) {
            if (i11 != 0 || i12 != 0 || i13 != 0 || i14 != 0) {
                ViewGroup viewGroup2 = this.f41895c;
                if (iArr != null) {
                    viewGroup2.getLocationInWindow(iArr);
                    i16 = iArr[0];
                    i17 = iArr[1];
                } else {
                    i16 = 0;
                    i17 = 0;
                }
                if (iArr2 == null) {
                    if (this.f41897e == null) {
                        this.f41897e = new int[2];
                    }
                    int[] iArr4 = this.f41897e;
                    iArr4[0] = 0;
                    iArr4[1] = 0;
                    iArr3 = iArr4;
                } else {
                    iArr3 = iArr2;
                }
                if (!(viewParentE instanceof t)) {
                    iArr3[0] = iArr3[0] + i13;
                    iArr3[1] = iArr3[1] + i14;
                    if (viewParentE instanceof s) {
                        s sVar = (s) viewParentE;
                        viewGroup = viewGroup2;
                        sVar.b(viewGroup, i11, i12, i13, i14, i15);
                    } else if (i15 == 0) {
                        try {
                            viewParentE.onNestedScroll(viewGroup2, i11, i12, i13, i14);
                        } catch (AbstractMethodError unused) {
                            Objects.toString(viewParentE);
                        }
                    }
                    if (iArr != null) {
                        viewGroup2.getLocationInWindow(iArr);
                        iArr[0] = iArr[0] - i16;
                        iArr[1] = iArr[1] - i17;
                    }
                    return true;
                }
                t tVar = (t) viewParentE;
                viewGroup = viewGroup2;
                tVar.a(viewGroup, i11, i12, i13, i14, i15, iArr3);
                viewGroup2 = viewGroup;
                if (iArr != null) {
                    viewGroup2.getLocationInWindow(iArr);
                    iArr[0] = iArr[0] - i16;
                    iArr[1] = iArr[1] - i17;
                }
                return true;
            }
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
                return false;
            }
        }
        return false;
    }

    public final ViewParent e(int i11) {
        if (i11 == 0) {
            return this.f41893a;
        }
        if (i11 != 1) {
            return null;
        }
        return this.f41894b;
    }

    public final boolean f(int i11) {
        return e(i11) != null;
    }

    public final boolean g(int i11, int i12) {
        boolean zOnStartNestedScroll;
        if (!f(i12)) {
            if (this.f41896d) {
                View view = this.f41895c;
                View view2 = view;
                for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                    boolean z5 = parent instanceof s;
                    if (z5) {
                        zOnStartNestedScroll = ((s) parent).c(view2, view, i11, i12);
                    } else if (i12 == 0) {
                        try {
                            zOnStartNestedScroll = parent.onStartNestedScroll(view2, view, i11);
                        } catch (AbstractMethodError unused) {
                            Objects.toString(parent);
                            zOnStartNestedScroll = false;
                        }
                    } else {
                        zOnStartNestedScroll = false;
                    }
                    if (zOnStartNestedScroll) {
                        if (i12 == 0) {
                            this.f41893a = parent;
                        } else if (i12 == 1) {
                            this.f41894b = parent;
                        }
                        if (z5) {
                            ((s) parent).d(view2, view, i11, i12);
                        } else if (i12 == 0) {
                            try {
                                parent.onNestedScrollAccepted(view2, view, i11);
                            } catch (AbstractMethodError unused2) {
                                Objects.toString(parent);
                            }
                        }
                    } else {
                        if (parent instanceof View) {
                            view2 = (View) parent;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final void h(int i11) {
        ViewParent viewParentE = e(i11);
        if (viewParentE != null) {
            boolean z5 = viewParentE instanceof s;
            ViewGroup viewGroup = this.f41895c;
            if (z5) {
                ((s) viewParentE).e(viewGroup, i11);
            } else if (i11 == 0) {
                try {
                    viewParentE.onStopNestedScroll(viewGroup);
                } catch (AbstractMethodError unused) {
                    Objects.toString(viewParentE);
                }
            }
            if (i11 != 0) {
                if (i11 != 1) {
                    return;
                }
                this.f41894b = null;
                return;
            }
            this.f41893a = null;
        }
    }
}
