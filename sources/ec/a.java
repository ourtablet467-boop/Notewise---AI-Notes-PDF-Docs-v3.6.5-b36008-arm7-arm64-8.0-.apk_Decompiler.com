package ec;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SideSheetBehavior f18031b;

    public /* synthetic */ a(SideSheetBehavior sideSheetBehavior, int i11) {
        this.f18030a = i11;
        this.f18031b = sideSheetBehavior;
    }

    public final int a() {
        switch (this.f18030a) {
            case 0:
                SideSheetBehavior sideSheetBehavior = this.f18031b;
                return Math.max(0, sideSheetBehavior.f9099o + sideSheetBehavior.f9100p);
            default:
                SideSheetBehavior sideSheetBehavior2 = this.f18031b;
                return Math.max(0, (sideSheetBehavior2.f9098n - sideSheetBehavior2.f9097m) - sideSheetBehavior2.f9100p);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final int b() {
        switch (this.f18030a) {
            case 0:
                SideSheetBehavior sideSheetBehavior = this.f18031b;
                return (-sideSheetBehavior.f9097m) - sideSheetBehavior.f9100p;
            default:
                return this.f18031b.f9098n;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final int c(View view) {
        switch (this.f18030a) {
            case 0:
                return view.getRight() + this.f18031b.f9100p;
            default:
                return view.getLeft() - this.f18031b.f9100p;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final int d() {
        switch (this.f18030a) {
            case 0:
                return 1;
            default:
                return 0;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void e(ViewGroup.MarginLayoutParams marginLayoutParams, int i11) {
        switch (this.f18030a) {
            case 0:
                marginLayoutParams.leftMargin = i11;
                break;
            default:
                marginLayoutParams.rightMargin = i11;
                break;
        }
    }
}
