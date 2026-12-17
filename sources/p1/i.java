package p1;

import android.graphics.Rect;
import android.text.method.TransformationMethod;
import android.view.View;
import n1.j;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i implements TransformationMethod {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TransformationMethod f34091b;

    public i(TransformationMethod transformationMethod) {
        this.f34091b = transformationMethod;
    }

    @Override // android.text.method.TransformationMethod
    public final CharSequence getTransformation(CharSequence charSequence, View view) throws Throwable {
        if (view.isInEditMode()) {
            return charSequence;
        }
        TransformationMethod transformationMethod = this.f34091b;
        if (transformationMethod != null) {
            charSequence = transformationMethod.getTransformation(charSequence, view);
        }
        if (charSequence != null && j.a().b() == 1) {
            j jVarA = j.a();
            jVarA.getClass();
            charSequence = jVarA.e(charSequence, 0, charSequence.length());
        }
        return charSequence;
    }

    @Override // android.text.method.TransformationMethod
    public final void onFocusChanged(View view, CharSequence charSequence, boolean z5, int i11, Rect rect) {
        TransformationMethod transformationMethod = this.f34091b;
        if (transformationMethod != null) {
            transformationMethod.onFocusChanged(view, charSequence, z5, i11, rect);
        }
    }
}
