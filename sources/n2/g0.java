package n2;

import android.content.Context;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.chip.ChipGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import oq.TPLH.OKzW;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f29675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f29676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f29677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f29678d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f29679e;

    public g0() {
        this.f29677c = new HashMap();
        this.f29678d = new HashSet();
    }

    public boolean a(ub.i iVar) {
        int id2 = iVar.getId();
        HashSet hashSet = (HashSet) this.f29678d;
        if (hashSet.contains(Integer.valueOf(id2))) {
            return false;
        }
        ub.i iVar2 = (ub.i) ((HashMap) this.f29677c).get(Integer.valueOf(c()));
        if (iVar2 != null) {
            g(iVar2, false);
        }
        boolean zAdd = hashSet.add(Integer.valueOf(id2));
        if (!iVar.isChecked()) {
            iVar.setChecked(true);
        }
        return zAdd;
    }

    public ArrayList b(ViewGroup viewGroup) {
        HashSet hashSet = new HashSet((HashSet) this.f29678d);
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
            View childAt = viewGroup.getChildAt(i11);
            if ((childAt instanceof ub.i) && hashSet.contains(Integer.valueOf(childAt.getId()))) {
                arrayList.add(Integer.valueOf(childAt.getId()));
            }
        }
        return arrayList;
    }

    public int c() {
        HashSet hashSet = (HashSet) this.f29678d;
        if (!this.f29675a || hashSet.isEmpty()) {
            return -1;
        }
        return ((Integer) hashSet.iterator().next()).intValue();
    }

    public void d() {
        i0.j jVar = (i0.j) this.f29679e;
        if (jVar != null) {
            new HashSet((HashSet) this.f29678d);
            ChipGroup chipGroup = (ChipGroup) jVar.f22690c;
            mb.h hVar = chipGroup.f8909h;
            if (hVar != null) {
                chipGroup.f8910i.b(chipGroup);
                ChipGroup chipGroup2 = (ChipGroup) ((ja.i) hVar).f24945c;
                if (chipGroup2.f8910i.f29675a) {
                    chipGroup2.getCheckedChipId();
                    throw null;
                }
            }
        }
    }

    public void e(final boolean z5, final boolean z11) {
        a0 a0Var = (a0) this.f29678d;
        if (z5 && z11) {
            a0Var.e(new Runnable() { // from class: n2.e0
                @Override // java.lang.Runnable
                public final void run() {
                    ko.q.a((ko.q) this.f29661b.f29677c, z5, z11);
                }
            });
            return;
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        a0 a0Var2 = (a0) this.f29679e;
        a0Var2.f29632a.postDelayed(new mw.c(4, this, atomicBoolean), 1000L);
        a0Var.e(new Runnable() { // from class: n2.f0
            @Override // java.lang.Runnable
            public final void run() {
                g0 g0Var = this.f29664b;
                g0Var.getClass();
                atomicBoolean.set(false);
                ko.q.a((ko.q) g0Var.f29677c, z5, z11);
            }
        });
    }

    public void f(boolean z5) {
        if (this.f29676b == z5) {
            return;
        }
        this.f29676b = z5;
        if (this.f29675a) {
            e(true, z5);
        }
    }

    public boolean g(ub.i iVar, boolean z5) {
        int id2 = iVar.getId();
        HashSet hashSet = (HashSet) this.f29678d;
        if (!hashSet.contains(Integer.valueOf(id2))) {
            return false;
        }
        if (z5 && hashSet.size() == 1 && hashSet.contains(Integer.valueOf(id2))) {
            iVar.setChecked(true);
            return false;
        }
        boolean zRemove = hashSet.remove(Integer.valueOf(id2));
        if (iVar.isChecked()) {
            iVar.setChecked(false);
        }
        return zRemove;
    }

    public g0(Context context, Looper looper, y yVar) {
        this.f29677c = new ko.q(context.getApplicationContext(), 29);
        this.f29678d = yVar.a(looper, null);
        this.f29679e = yVar.a(Looper.getMainLooper(), null);
    }

    public g0(Context context, String str, kb.d dVar, boolean z5, boolean z11) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dVar, OKzW.zFximja);
        this.f29677c = context;
        this.f29678d = str;
        this.f29679e = dVar;
        this.f29675a = z5;
        this.f29676b = z11;
    }
}
