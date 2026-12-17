package s1;

import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k1 extends l1 {
    public static boolean u(Transition transition) {
        return (l1.i(transition.getTargetIds()) && l1.i(transition.getTargetNames()) && l1.i(transition.getTargetTypes())) ? false : true;
    }

    @Override // s1.l1
    public final void a(View view, Object obj) {
        ((Transition) obj).addTarget(view);
    }

    @Override // s1.l1
    public final void b(Object obj, ArrayList arrayList) {
        Transition transition = (Transition) obj;
        if (transition == null) {
            return;
        }
        int i11 = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int transitionCount = transitionSet.getTransitionCount();
            while (i11 < transitionCount) {
                b(transitionSet.getTransitionAt(i11), arrayList);
                i11++;
            }
        } else if (!u(transition) && l1.i(transition.getTargets())) {
            int size = arrayList.size();
            while (i11 < size) {
                transition.addTarget((View) arrayList.get(i11));
                i11++;
            }
        }
    }

    @Override // s1.l1
    public final void e(ViewGroup viewGroup, Object obj) {
        TransitionManager.beginDelayedTransition(viewGroup, (Transition) obj);
    }

    @Override // s1.l1
    public final boolean f(Object obj) {
        return obj instanceof Transition;
    }

    @Override // s1.l1
    public final Object g(Object obj) {
        if (obj != null) {
            return ((Transition) obj).clone();
        }
        return null;
    }

    @Override // s1.l1
    public final boolean j() {
        w0.K(4);
        return false;
    }

    @Override // s1.l1
    public final boolean k(Object obj) {
        if (w0.K(2)) {
            Objects.toString(obj);
        }
        return false;
    }

    @Override // s1.l1
    public final Object l(Object obj, Object obj2) {
        Transition transition = (Transition) obj;
        Transition transition2 = (Transition) obj2;
        if (transition != null && transition2 != null) {
            return new TransitionSet().addTransition(transition).addTransition(transition2).setOrdering(1);
        }
        if (transition != null) {
            return transition;
        }
        if (transition2 != null) {
            return transition2;
        }
        return null;
    }

    @Override // s1.l1
    public final Object m(Object obj, Object obj2) {
        TransitionSet transitionSet = new TransitionSet();
        if (obj != null) {
            transitionSet.addTransition((Transition) obj);
        }
        transitionSet.addTransition((Transition) obj2);
        return transitionSet;
    }

    @Override // s1.l1
    public final void n(Object obj, View view, ArrayList arrayList) {
        ((Transition) obj).addListener(new h1(view, arrayList));
    }

    @Override // s1.l1
    public final void o(Object obj, Object obj2, ArrayList arrayList) {
        ((Transition) obj).addListener(new i1(this, obj2, arrayList));
    }

    @Override // s1.l1
    public final void q(Object obj) {
    }

    @Override // s1.l1
    public final void s(c0 c0Var, Object obj, j00.b bVar, Runnable runnable) {
        ((Transition) obj).addListener(new j1(runnable));
    }

    @Override // s1.l1
    public final void t(ArrayList arrayList, ArrayList arrayList2) {
    }

    public final void v(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        List<View> targets;
        Transition transition = (Transition) obj;
        int i11 = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int transitionCount = transitionSet.getTransitionCount();
            while (i11 < transitionCount) {
                v(transitionSet.getTransitionAt(i11), arrayList, arrayList2);
                i11++;
            }
        } else if (!u(transition) && (targets = transition.getTargets()) != null && targets.size() == arrayList.size() && targets.containsAll(arrayList)) {
            int size = arrayList2 == null ? 0 : arrayList2.size();
            while (i11 < size) {
                transition.addTarget((View) arrayList2.get(i11));
                i11++;
            }
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                transition.removeTarget((View) arrayList.get(size2));
            }
        }
    }
}
