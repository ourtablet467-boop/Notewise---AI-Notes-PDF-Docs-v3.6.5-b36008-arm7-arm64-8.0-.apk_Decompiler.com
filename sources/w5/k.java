package w5;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import b3.i1;
import com.yygg.note.app.R;
import java.util.ArrayList;
import java.util.Objects;
import s1.l1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class k extends l1 {
    @Override // s1.l1
    public final void a(View view, Object obj) {
        ((u) obj).d(view);
    }

    @Override // s1.l1
    public final void b(Object obj, ArrayList arrayList) {
        u uVar = (u) obj;
        if (uVar == null) {
            return;
        }
        int i11 = 0;
        if (uVar instanceof a0) {
            a0 a0Var = (a0) uVar;
            int size = a0Var.F.size();
            while (i11 < size) {
                b(a0Var.S(i11), arrayList);
                i11++;
            }
        } else if (l1.i(uVar.f43921f) && l1.i(uVar.f43922g)) {
            int size2 = arrayList.size();
            while (i11 < size2) {
                uVar.d((View) arrayList.get(i11));
                i11++;
            }
        }
    }

    @Override // s1.l1
    public final void c(Object obj) {
        r rVar = (r) obj;
        rVar.g();
        rVar.f43909d.a(rVar.f43912g.f43939y + 1);
    }

    @Override // s1.l1
    public final void d(Object obj, mw.c cVar) {
        r rVar = (r) obj;
        rVar.f43911f = cVar;
        rVar.g();
        rVar.f43909d.a(0.0f);
    }

    @Override // s1.l1
    public final void e(ViewGroup viewGroup, Object obj) {
        y.a(viewGroup, (u) obj);
    }

    @Override // s1.l1
    public final boolean f(Object obj) {
        return obj instanceof u;
    }

    @Override // s1.l1
    public final Object g(Object obj) {
        if (obj != null) {
            return ((u) obj).clone();
        }
        return null;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // s1.l1
    public final Object h(ViewGroup viewGroup, Object obj) {
        u uVar = (u) obj;
        ArrayList arrayList = y.f43947c;
        if (arrayList.contains(viewGroup) || !viewGroup.isLaidOut() || Build.VERSION.SDK_INT < 34) {
            return null;
        }
        if (!uVar.x()) {
            throw new IllegalArgumentException("The Transition must support seeking.");
        }
        arrayList.add(viewGroup);
        u uVarClone = uVar.clone();
        a0 a0Var = new a0();
        a0Var.R(uVarClone);
        y.c(viewGroup, a0Var);
        viewGroup.setTag(R.id.transition_current_scene, null);
        x xVar = new x();
        xVar.f43943b = a0Var;
        xVar.f43944c = viewGroup;
        viewGroup.addOnAttachStateChangeListener(xVar);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(xVar);
        viewGroup.invalidate();
        r rVar = new r(a0Var);
        a0Var.f43940z = rVar;
        a0Var.a(rVar);
        return a0Var.f43940z;
    }

    @Override // s1.l1
    public final boolean j() {
        return true;
    }

    @Override // s1.l1
    public final boolean k(Object obj) {
        boolean zX = ((u) obj).x();
        if (!zX) {
            Objects.toString(obj);
        }
        return zX;
    }

    @Override // s1.l1
    public final Object l(Object obj, Object obj2) {
        u uVar = (u) obj;
        u uVar2 = (u) obj2;
        if (uVar == null || uVar2 == null) {
            if (uVar != null) {
                return uVar;
            }
            if (uVar2 != null) {
                return uVar2;
            }
            return null;
        }
        a0 a0Var = new a0();
        a0Var.R(uVar);
        a0Var.R(uVar2);
        a0Var.V(1);
        return a0Var;
    }

    @Override // s1.l1
    public final Object m(Object obj, Object obj2) {
        a0 a0Var = new a0();
        if (obj != null) {
            a0Var.R((u) obj);
        }
        a0Var.R((u) obj2);
        return a0Var;
    }

    @Override // s1.l1
    public final void n(Object obj, View view, ArrayList arrayList) {
        ((u) obj).a(new h(view, arrayList));
    }

    @Override // s1.l1
    public final void o(Object obj, Object obj2, ArrayList arrayList) {
        ((u) obj).a(new i(this, obj2, arrayList));
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // s1.l1
    public final void p(Object obj, float f10) {
        r rVar = (r) obj;
        boolean z5 = rVar.f43907b;
        if (z5) {
            a0 a0Var = rVar.f43912g;
            long j11 = a0Var.f43939y;
            long j12 = (long) (f10 * j11);
            if (j12 == 0) {
                j12 = 1;
            }
            if (j12 == j11) {
                j12 = j11 - 1;
            }
            if (rVar.f43909d != null) {
                throw new IllegalStateException("setCurrentPlayTimeMillis() called after animation has been started");
            }
            long j13 = rVar.f43906a;
            if (j12 != j13) {
                if (z5) {
                    if (!rVar.f43908c) {
                        if (j12 == 0 && j13 > 0) {
                            j12 = -1;
                        } else if (j12 == j11 && j13 < j11) {
                            j12 = j11 + 1;
                        }
                        if (j12 != j13) {
                            a0Var.I(j12, j13);
                            rVar.f43906a = j12;
                        }
                    }
                    i1 i1Var = rVar.f43910e;
                    long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                    int i11 = (i1Var.f2196c + 1) % 20;
                    i1Var.f2196c = i11;
                    ((long[]) i1Var.f2197d)[i11] = jCurrentAnimationTimeMillis;
                    ((float[]) i1Var.f2198e)[i11] = j12;
                }
            }
        }
    }

    @Override // s1.l1
    public final void q(Object obj) {
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // s1.l1
    public final void r(Object obj, j00.b bVar, np.b bVar2, Runnable runnable) {
        u uVar = (u) obj;
        a9.f fVar = new a9.f(bVar2, uVar, runnable, 23);
        synchronized (bVar) {
            while (bVar.f24401b) {
                try {
                    try {
                        bVar.wait();
                    } catch (InterruptedException unused) {
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (((a9.f) bVar.f24402c) != fVar) {
                bVar.f24402c = fVar;
                if (bVar.f24400a) {
                    Runnable runnable2 = (Runnable) fVar.f215c;
                    u uVar2 = (u) fVar.f217e;
                    Runnable runnable3 = (Runnable) fVar.f216d;
                    if (runnable2 == null) {
                        uVar2.cancel();
                        runnable3.run();
                    } else {
                        runnable2.run();
                    }
                }
            }
        }
        uVar.a(new j(runnable));
    }

    @Override // s1.l1
    public final void s(s1.c0 c0Var, Object obj, j00.b bVar, Runnable runnable) {
        r(obj, bVar, null, runnable);
    }

    @Override // s1.l1
    public final void t(ArrayList arrayList, ArrayList arrayList2) {
    }

    public final void u(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        u uVar = (u) obj;
        int i11 = 0;
        if (uVar instanceof a0) {
            a0 a0Var = (a0) uVar;
            int size = a0Var.F.size();
            while (i11 < size) {
                u(a0Var.S(i11), arrayList, arrayList2);
                i11++;
            }
        } else if (l1.i(uVar.f43921f)) {
            ArrayList arrayList3 = uVar.f43922g;
            if (arrayList3.size() == arrayList.size() && arrayList3.containsAll(arrayList)) {
                int size2 = arrayList2 == null ? 0 : arrayList2.size();
                while (i11 < size2) {
                    uVar.d((View) arrayList2.get(i11));
                    i11++;
                }
                for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                    uVar.F((View) arrayList.get(size3));
                }
            }
        }
    }
}
