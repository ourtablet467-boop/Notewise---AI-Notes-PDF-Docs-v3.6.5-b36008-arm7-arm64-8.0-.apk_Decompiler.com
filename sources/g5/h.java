package g5;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f20034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f20035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f20036d;

    public /* synthetic */ h(n nVar, ArrayList arrayList, int i11) {
        this.f20034b = i11;
        this.f20036d = nVar;
        this.f20035c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f20034b) {
            case 0:
                ArrayList arrayList = this.f20035c;
                int size = arrayList.size();
                int i11 = 0;
                while (true) {
                    n nVar = this.f20036d;
                    if (i11 >= size) {
                        arrayList.clear();
                        nVar.f20120m.remove(arrayList);
                    } else {
                        Object obj = arrayList.get(i11);
                        i11++;
                        m mVar = (m) obj;
                        s1 s1Var = mVar.f20107a;
                        int i12 = mVar.f20108b;
                        int i13 = mVar.f20109c;
                        int i14 = mVar.f20110d;
                        int i15 = mVar.f20111e;
                        nVar.getClass();
                        View view = s1Var.f20180a;
                        int i16 = i14 - i12;
                        int i17 = i15 - i13;
                        if (i16 != 0) {
                            view.animate().translationX(0.0f);
                        }
                        if (i17 != 0) {
                            view.animate().translationY(0.0f);
                        }
                        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                        nVar.f20123p.add(s1Var);
                        viewPropertyAnimatorAnimate.setDuration(nVar.f19926e).setListener(new j(nVar, s1Var, i16, view, i17, viewPropertyAnimatorAnimate)).start();
                    }
                    break;
                }
                break;
            case 1:
                ArrayList arrayList2 = this.f20035c;
                int size2 = arrayList2.size();
                int i18 = 0;
                while (true) {
                    n nVar2 = this.f20036d;
                    if (i18 >= size2) {
                        arrayList2.clear();
                        nVar2.f20121n.remove(arrayList2);
                        break;
                    } else {
                        Object obj2 = arrayList2.get(i18);
                        i18++;
                        l lVar = (l) obj2;
                        ArrayList arrayList3 = nVar2.f20125r;
                        long j11 = nVar2.f19927f;
                        s1 s1Var2 = lVar.f20100a;
                        View view2 = s1Var2 == null ? null : s1Var2.f20180a;
                        s1 s1Var3 = lVar.f20101b;
                        View view3 = s1Var3 != null ? s1Var3.f20180a : null;
                        if (view2 != null) {
                            ViewPropertyAnimator duration = view2.animate().setDuration(j11);
                            arrayList3.add(lVar.f20100a);
                            duration.translationX(lVar.f20104e - lVar.f20102c);
                            duration.translationY(lVar.f20105f - lVar.f20103d);
                            duration.alpha(0.0f).setListener(new k(nVar2, lVar, duration, view2, 0)).start();
                        }
                        if (view3 != null) {
                            ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view3.animate();
                            arrayList3.add(lVar.f20101b);
                            viewPropertyAnimatorAnimate2.translationX(0.0f).translationY(0.0f).setDuration(j11).alpha(1.0f).setListener(new k(nVar2, lVar, viewPropertyAnimatorAnimate2, view3, 1)).start();
                        }
                    }
                }
                break;
            default:
                ArrayList arrayList4 = this.f20035c;
                int size3 = arrayList4.size();
                int i19 = 0;
                while (true) {
                    n nVar3 = this.f20036d;
                    if (i19 >= size3) {
                        arrayList4.clear();
                        nVar3.f20119l.remove(arrayList4);
                    } else {
                        Object obj3 = arrayList4.get(i19);
                        i19++;
                        s1 s1Var4 = (s1) obj3;
                        nVar3.getClass();
                        View view4 = s1Var4.f20180a;
                        ViewPropertyAnimator viewPropertyAnimatorAnimate3 = view4.animate();
                        nVar3.f20122o.add(s1Var4);
                        viewPropertyAnimatorAnimate3.alpha(1.0f).setDuration(nVar3.f19924c).setListener(new i(nVar3, s1Var4, view4, viewPropertyAnimatorAnimate3)).start();
                    }
                    break;
                }
                break;
        }
    }
}
