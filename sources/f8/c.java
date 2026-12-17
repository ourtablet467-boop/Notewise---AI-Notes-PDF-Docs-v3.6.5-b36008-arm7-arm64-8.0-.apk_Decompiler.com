package f8;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import e8.h;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f19109b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f19110c;

    public c(d dVar) {
        this.f19110c = new WeakReference(dVar);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        switch (this.f19109b) {
            case 0:
                Log.isLoggable("CustomViewTarget", 2);
                d dVar = (d) ((WeakReference) this.f19110c).get();
                if (dVar != null) {
                    ArrayList arrayList = dVar.f19113b;
                    View view = dVar.f19112a;
                    if (!arrayList.isEmpty()) {
                        int paddingRight = view.getPaddingRight() + view.getPaddingLeft();
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        int i11 = 0;
                        int iA = dVar.a(view.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
                        int paddingBottom = view.getPaddingBottom() + view.getPaddingTop();
                        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                        int iA2 = dVar.a(view.getHeight(), layoutParams2 != null ? layoutParams2.height : 0, paddingBottom);
                        if (iA > 0 || iA == Integer.MIN_VALUE) {
                            if (iA2 > 0 || iA2 == Integer.MIN_VALUE) {
                                ArrayList arrayList2 = new ArrayList(arrayList);
                                int size = arrayList2.size();
                                while (i11 < size) {
                                    Object obj = arrayList2.get(i11);
                                    i11++;
                                    ((h) ((e) obj)).l(iA, iA2);
                                }
                                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                                if (viewTreeObserver.isAlive()) {
                                    viewTreeObserver.removeOnPreDrawListener(dVar.f19114c);
                                }
                                dVar.f19114c = null;
                                arrayList.clear();
                            }
                        }
                    }
                }
                break;
            case 1:
                Log.isLoggable("ViewTarget", 2);
                g gVar = (g) ((WeakReference) this.f19110c).get();
                if (gVar != null) {
                    ArrayList arrayList3 = gVar.f19117b;
                    View view2 = gVar.f19116a;
                    if (!arrayList3.isEmpty()) {
                        int paddingRight2 = view2.getPaddingRight() + view2.getPaddingLeft();
                        ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
                        int i12 = 0;
                        int iA3 = gVar.a(view2.getWidth(), layoutParams3 != null ? layoutParams3.width : 0, paddingRight2);
                        int paddingBottom2 = view2.getPaddingBottom() + view2.getPaddingTop();
                        ViewGroup.LayoutParams layoutParams4 = view2.getLayoutParams();
                        int iA4 = gVar.a(view2.getHeight(), layoutParams4 != null ? layoutParams4.height : 0, paddingBottom2);
                        if (iA3 > 0 || iA3 == Integer.MIN_VALUE) {
                            if (iA4 > 0 || iA4 == Integer.MIN_VALUE) {
                                ArrayList arrayList4 = new ArrayList(arrayList3);
                                int size2 = arrayList4.size();
                                while (i12 < size2) {
                                    Object obj2 = arrayList4.get(i12);
                                    i12++;
                                    ((h) ((e) obj2)).l(iA3, iA4);
                                }
                                ViewTreeObserver viewTreeObserver2 = view2.getViewTreeObserver();
                                if (viewTreeObserver2.isAlive()) {
                                    viewTreeObserver2.removeOnPreDrawListener(gVar.f19118c);
                                }
                                gVar.f19118c = null;
                                arrayList3.clear();
                            }
                        }
                    }
                }
                break;
            default:
                ((CoordinatorLayout) this.f19110c).p(0);
                break;
        }
        return true;
    }

    public c(g gVar) {
        this.f19110c = new WeakReference(gVar);
    }

    public c(CoordinatorLayout coordinatorLayout) {
        this.f19110c = coordinatorLayout;
    }
}
