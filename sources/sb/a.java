package sb;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.view.View;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import j3.i0;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f39167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ExtendedFloatingActionButton f39168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f39169c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i0 f39170d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public bb.e f39171e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public bb.e f39172f;

    public a(ExtendedFloatingActionButton extendedFloatingActionButton, i0 i0Var) {
        this.f39168b = extendedFloatingActionButton;
        this.f39167a = extendedFloatingActionButton.getContext();
        this.f39170d = i0Var;
    }

    public AnimatorSet a() {
        bb.e eVar = this.f39172f;
        if (eVar == null) {
            if (this.f39171e == null) {
                this.f39171e = bb.e.b(this.f39167a, c());
            }
            eVar = this.f39171e;
            eVar.getClass();
        }
        return b(eVar);
    }

    public final AnimatorSet b(bb.e eVar) {
        ArrayList arrayList = new ArrayList();
        boolean zG = eVar.g("opacity");
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f39168b;
        if (zG) {
            arrayList.add(eVar.d("opacity", extendedFloatingActionButton, View.ALPHA));
        }
        if (eVar.g("scale")) {
            arrayList.add(eVar.d("scale", extendedFloatingActionButton, View.SCALE_Y));
            arrayList.add(eVar.d("scale", extendedFloatingActionButton, View.SCALE_X));
        }
        if (eVar.g("width")) {
            arrayList.add(eVar.d("width", extendedFloatingActionButton, ExtendedFloatingActionButton.A0));
        }
        if (eVar.g("height")) {
            arrayList.add(eVar.d("height", extendedFloatingActionButton, ExtendedFloatingActionButton.B0));
        }
        if (eVar.g("paddingStart")) {
            arrayList.add(eVar.d("paddingStart", extendedFloatingActionButton, ExtendedFloatingActionButton.C0));
        }
        if (eVar.g("paddingEnd")) {
            arrayList.add(eVar.d("paddingEnd", extendedFloatingActionButton, ExtendedFloatingActionButton.D0));
        }
        if (eVar.g("labelOpacity")) {
            arrayList.add(eVar.d("labelOpacity", extendedFloatingActionButton, new bb.d(this)));
        }
        AnimatorSet animatorSet = new AnimatorSet();
        l2.f.b(animatorSet, arrayList);
        return animatorSet;
    }

    public abstract int c();

    public void d() {
        this.f39170d.f24618c = null;
    }

    public abstract void e();

    public abstract void f(Animator animator);

    public abstract void g();

    public abstract boolean h();
}
