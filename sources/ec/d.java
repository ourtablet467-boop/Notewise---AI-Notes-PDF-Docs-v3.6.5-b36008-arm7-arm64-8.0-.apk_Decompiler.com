package ec;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import na.jf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d extends d1.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g0.b f18040b;

    public /* synthetic */ d(g0.b bVar, int i11) {
        this.f18039a = i11;
        this.f18040b = bVar;
    }

    @Override // d1.e
    public final int clampViewPositionHorizontal(View view, int i11, int i12) {
        int iA;
        int i13;
        switch (this.f18039a) {
            case 0:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f18040b;
                a aVar = sideSheetBehavior.f9087b;
                switch (aVar.f18030a) {
                    case 0:
                        iA = -aVar.f18031b.f9097m;
                        break;
                    default:
                        iA = aVar.a();
                        break;
                }
                a aVar2 = sideSheetBehavior.f9087b;
                switch (aVar2.f18030a) {
                    case 0:
                        i13 = aVar2.f18031b.f9100p;
                        break;
                    default:
                        i13 = aVar2.f18031b.f9098n;
                        break;
                }
                return jf.b(i11, iA, i13);
            default:
                return view.getLeft();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // d1.e
    public final int clampViewPositionVertical(View view, int i11, int i12) {
        switch (this.f18039a) {
            case 0:
                return view.getTop();
            default:
                return jf.b(i11, ((BottomSheetBehavior) this.f18040b).D(), getViewVerticalDragRange(view));
        }
    }

    @Override // d1.e
    public int getViewHorizontalDragRange(View view) {
        switch (this.f18039a) {
            case 0:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f18040b;
                return sideSheetBehavior.f9097m + sideSheetBehavior.f9100p;
            default:
                return super.getViewHorizontalDragRange(view);
        }
    }

    @Override // d1.e
    public int getViewVerticalDragRange(View view) {
        switch (this.f18039a) {
            case 1:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f18040b;
                return bottomSheetBehavior.J ? bottomSheetBehavior.f8809u0 : bottomSheetBehavior.H;
            default:
                return super.getViewVerticalDragRange(view);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // d1.e
    public final void onViewDragStateChanged(int i11) {
        switch (this.f18039a) {
            case 0:
                if (i11 == 1) {
                    SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f18040b;
                    if (sideSheetBehavior.f9093h) {
                        sideSheetBehavior.x(1);
                    }
                }
                break;
            default:
                if (i11 == 1) {
                    BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f18040b;
                    if (bottomSheetBehavior.Y) {
                        bottomSheetBehavior.K(1);
                    }
                }
                break;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // d1.e
    public final void onViewPositionChanged(View view, int i11, int i12, int i13, int i14) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        switch (this.f18039a) {
            case 0:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f18040b;
                WeakReference weakReference = sideSheetBehavior.f9102r;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams()) != null) {
                    a aVar = sideSheetBehavior.f9087b;
                    int left = view.getLeft();
                    int right = view.getRight();
                    switch (aVar.f18030a) {
                        case 0:
                            if (left <= aVar.f18031b.f9098n) {
                                marginLayoutParams.leftMargin = right;
                            }
                            break;
                        default:
                            int i15 = aVar.f18031b.f9098n;
                            if (left <= i15) {
                                marginLayoutParams.rightMargin = i15 - left;
                            }
                            break;
                    }
                    view2.setLayoutParams(marginLayoutParams);
                }
                LinkedHashSet linkedHashSet = sideSheetBehavior.f9107w;
                if (!linkedHashSet.isEmpty()) {
                    a aVar2 = sideSheetBehavior.f9087b;
                    switch (aVar2.f18030a) {
                        case 0:
                            aVar2.b();
                            aVar2.a();
                            break;
                        default:
                            int i16 = aVar2.f18031b.f9098n;
                            aVar2.a();
                            break;
                    }
                    Iterator it = linkedHashSet.iterator();
                    while (it.hasNext()) {
                        ((f) it.next()).getClass();
                    }
                }
                break;
            default:
                ((BottomSheetBehavior) this.f18040b).z(i12);
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x025c  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:69:0x0173  */
    /* JADX WARN: Code duplicated, block: B:81:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:94:0x020e  */
    /* JADX WARN: Failed to find 'out' block for switch in B:102:0x023d. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:64:0x0164. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:76:0x018d. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:87:0x01e7. Please report as an issue. */
    @Override // d1.e
    public final void onViewReleased(View view, float f10, float f11) {
        boolean z5;
        boolean z11;
        int i11;
        boolean z12;
        boolean z13;
        switch (this.f18039a) {
            case 0:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f18040b;
                switch (sideSheetBehavior.f9087b.f18030a) {
                    case 0:
                        if (f10 <= 0.0f) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        break;
                    default:
                        if (f10 >= 0.0f) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        break;
                }
                if (!z5) {
                    a aVar = sideSheetBehavior.f9087b;
                    switch (aVar.f18030a) {
                        case 0:
                            float left = view.getLeft();
                            SideSheetBehavior sideSheetBehavior2 = aVar.f18031b;
                            float fAbs = Math.abs((sideSheetBehavior2.f9096l * f10) + left);
                            sideSheetBehavior2.getClass();
                            if (fAbs <= 0.5f) {
                                z11 = false;
                            } else {
                                z11 = true;
                            }
                            break;
                        default:
                            float right = view.getRight();
                            SideSheetBehavior sideSheetBehavior3 = aVar.f18031b;
                            float fAbs2 = Math.abs((sideSheetBehavior3.f9096l * f10) + right);
                            sideSheetBehavior3.getClass();
                            if (fAbs2 <= 0.5f) {
                                z11 = false;
                            } else {
                                z11 = true;
                            }
                            break;
                    }
                    if (z11) {
                        switch (sideSheetBehavior.f9087b.f18030a) {
                            case 0:
                                if (Math.abs(f10) > Math.abs(f11) && Math.abs(f10) > 500) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                break;
                            default:
                                if (Math.abs(f10) > Math.abs(f11) && Math.abs(f10) > 500) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                break;
                        }
                        if (!z12) {
                            a aVar2 = sideSheetBehavior.f9087b;
                            switch (aVar2.f18030a) {
                                case 0:
                                    if (view.getRight() >= (aVar2.a() - aVar2.b()) / 2) {
                                        z13 = false;
                                    } else {
                                        z13 = true;
                                    }
                                    break;
                                default:
                                    if (view.getLeft() <= (aVar2.a() + aVar2.f18031b.f9098n) / 2) {
                                        z13 = false;
                                    } else {
                                        z13 = true;
                                    }
                                    break;
                            }
                            if (z13) {
                            }
                        }
                        i11 = 5;
                    } else {
                        if (f10 == 0.0f || Math.abs(f10) <= Math.abs(f11)) {
                            int left2 = view.getLeft();
                            if (Math.abs(left2 - sideSheetBehavior.f9087b.a()) < Math.abs(left2 - sideSheetBehavior.f9087b.b())) {
                            }
                        }
                        i11 = 5;
                    }
                    sideSheetBehavior.z(view, i11, true);
                    break;
                }
                i11 = 3;
                sideSheetBehavior.z(view, i11, true);
                break;
            default:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f18040b;
                int i12 = 6;
                if (f11 < 0.0f) {
                    if (!bottomSheetBehavior.f8783c) {
                        int top = view.getTop();
                        SystemClock.uptimeMillis();
                        bottomSheetBehavior.getClass();
                        if (top > bottomSheetBehavior.F) {
                        }
                    }
                    i12 = 3;
                } else if (bottomSheetBehavior.J && bottomSheetBehavior.L(view, f11)) {
                    if (Math.abs(f10) >= Math.abs(f11) || f11 <= bottomSheetBehavior.f8785e) {
                        if (view.getTop() <= (bottomSheetBehavior.D() + bottomSheetBehavior.f8809u0) / 2) {
                            if (bottomSheetBehavior.f8783c || Math.abs(view.getTop() - bottomSheetBehavior.D()) < Math.abs(view.getTop() - bottomSheetBehavior.F)) {
                                i12 = 3;
                            }
                        }
                    }
                    i12 = 5;
                } else if (f11 == 0.0f || Math.abs(f10) > Math.abs(f11)) {
                    int top2 = view.getTop();
                    if (!bottomSheetBehavior.f8783c) {
                        int i13 = bottomSheetBehavior.F;
                        if (top2 < i13) {
                            if (top2 < Math.abs(top2 - bottomSheetBehavior.H)) {
                                i12 = 3;
                            } else {
                                bottomSheetBehavior.getClass();
                            }
                        } else if (Math.abs(top2 - i13) < Math.abs(top2 - bottomSheetBehavior.H)) {
                            bottomSheetBehavior.getClass();
                        } else {
                            i12 = 4;
                        }
                    } else if (Math.abs(top2 - bottomSheetBehavior.E) < Math.abs(top2 - bottomSheetBehavior.H)) {
                        i12 = 3;
                    } else {
                        i12 = 4;
                    }
                } else {
                    if (!bottomSheetBehavior.f8783c) {
                        int top3 = view.getTop();
                        if (Math.abs(top3 - bottomSheetBehavior.F) < Math.abs(top3 - bottomSheetBehavior.H)) {
                            bottomSheetBehavior.getClass();
                        }
                    }
                    i12 = 4;
                }
                bottomSheetBehavior.getClass();
                bottomSheetBehavior.M(view, i12, true);
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004b  */
    @Override // d1.e
    public final boolean tryCaptureView(View view, int i11) {
        WeakReference weakReference;
        WeakReference weakReference2;
        switch (this.f18039a) {
            case 0:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f18040b;
                boolean z5 = false;
                if (sideSheetBehavior.f9094i != 1 && (weakReference = sideSheetBehavior.f9101q) != null && weakReference.get() == view) {
                    z5 = true;
                }
                return z5;
            default:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f18040b;
                int i12 = bottomSheetBehavior.f8794m0;
                if (i12 != 1 && !bottomSheetBehavior.C0) {
                    if (i12 == 3 && bottomSheetBehavior.A0 == i11) {
                        WeakReference weakReference3 = bottomSheetBehavior.f8813w0;
                        View view2 = weakReference3 != null ? (View) weakReference3.get() : null;
                        if (view2 == null || !view2.canScrollVertically(-1)) {
                            SystemClock.uptimeMillis();
                            weakReference2 = bottomSheetBehavior.f8811v0;
                            if (weakReference2 == null) {
                            }
                        }
                    } else {
                        SystemClock.uptimeMillis();
                        weakReference2 = bottomSheetBehavior.f8811v0;
                        if (weakReference2 == null && weakReference2.get() == view) {
                            return true;
                        }
                    }
                }
                return false;
        }
    }
}
