package jc;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextInputLayout f25033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f25034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f25035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CheckableImageButton f25036d;

    public n(m mVar) {
        this.f25033a = mVar.f25012b;
        this.f25034b = mVar;
        this.f25035c = mVar.getContext();
        this.f25036d = mVar.f25018h;
    }

    public void a() {
    }

    public void b() {
    }

    public int c() {
        return 0;
    }

    public int d() {
        return 0;
    }

    public View.OnFocusChangeListener e() {
        return null;
    }

    public View.OnClickListener f() {
        return null;
    }

    public View.OnFocusChangeListener g() {
        return null;
    }

    public AccessibilityManager.TouchExplorationStateChangeListener h() {
        return null;
    }

    public boolean i(int i11) {
        return true;
    }

    public boolean j() {
        return this instanceof j;
    }

    public boolean k() {
        return false;
    }

    public void l(EditText editText) {
    }

    public void m(w0.d dVar) {
    }

    public void n(AccessibilityEvent accessibilityEvent) {
    }

    public void o(boolean z5) {
    }

    public final void p() {
        this.f25034b.f(false);
    }

    public void q() {
    }

    public void r() {
    }
}
