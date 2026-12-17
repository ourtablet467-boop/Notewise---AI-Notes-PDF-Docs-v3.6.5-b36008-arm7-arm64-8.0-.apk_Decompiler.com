package v0;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c1 extends WindowInsetsAnimation$Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final hb.h f41802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f41803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f41804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f41805d;

    public c1(hb.h hVar) {
        super(0);
        this.f41805d = new HashMap();
        this.f41802a = hVar;
    }

    public final f1 a(WindowInsetsAnimation windowInsetsAnimation) {
        f1 f1Var = (f1) this.f41805d.get(windowInsetsAnimation);
        if (f1Var == null) {
            f1Var = new f1(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                f1Var.f41819a = new d1(windowInsetsAnimation);
            }
            this.f41805d.put(windowInsetsAnimation, f1Var);
        }
        return f1Var;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        a(windowInsetsAnimation);
        ((View) this.f41802a.f22194d).setTranslationY(0.0f);
        this.f41805d.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        a(windowInsetsAnimation);
        hb.h hVar = this.f41802a;
        View view = (View) hVar.f22194d;
        int[] iArr = (int[]) hVar.f22195e;
        view.getLocationOnScreen(iArr);
        hVar.f22191a = iArr[1];
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        ArrayList arrayList = this.f41804c;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.f41804c = arrayList2;
            this.f41803b = Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation windowInsetsAnimation = (WindowInsetsAnimation) list.get(size);
            f1 f1VarA = a(windowInsetsAnimation);
            f1VarA.f41819a.d(windowInsetsAnimation.getFraction());
            this.f41804c.add(f1VarA);
        }
        s1 s1VarG = s1.g(null, windowInsets);
        this.f41802a.d(s1VarG, this.f41803b);
        return s1VarG.f();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        a(windowInsetsAnimation);
        m0.b bVarF = d1.f(bounds);
        m0.b bVarE = d1.e(bounds);
        hb.h hVar = this.f41802a;
        View view = (View) hVar.f22194d;
        int[] iArr = (int[]) hVar.f22195e;
        view.getLocationOnScreen(iArr);
        int i11 = hVar.f22191a - iArr[1];
        hVar.f22192b = i11;
        view.setTranslationY(i11);
        b1.c();
        return b1.a(bVarF.d(), bVarE.d());
    }
}
