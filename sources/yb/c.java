package yb;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.checkbox.MaterialCheckBox;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public x5.b f46034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f46035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f46036c;

    public /* synthetic */ c(View view, int i11) {
        this.f46035b = i11;
        this.f46036c = view;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void a(Drawable drawable) {
        switch (this.f46035b) {
            case 0:
                d dVar = (d) this.f46036c;
                dVar.setIndeterminate(false);
                dVar.c(dVar.f46038c, dVar.f46039d);
                break;
            case 1:
                d dVar2 = (d) this.f46036c;
                if (!dVar2.f46043h) {
                    dVar2.setVisibility(dVar2.f46044i);
                }
                break;
            default:
                ColorStateList colorStateList = ((MaterialCheckBox) this.f46036c).f8877p;
                if (colorStateList != null) {
                    drawable.setTintList(colorStateList);
                }
                break;
        }
    }

    public void b(Drawable drawable) {
        switch (this.f46035b) {
            case 2:
                MaterialCheckBox materialCheckBox = (MaterialCheckBox) this.f46036c;
                ColorStateList colorStateList = materialCheckBox.f8877p;
                if (colorStateList != null) {
                    drawable.setTint(colorStateList.getColorForState(materialCheckBox.f8881t, colorStateList.getDefaultColor()));
                }
                break;
        }
    }

    public final void c(Drawable drawable) {
    }
}
