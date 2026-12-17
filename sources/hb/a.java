package hb;

import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import s.n;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f22167b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f22168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f22169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f22170e;

    public a(TextView textView, Typeface typeface, int i11) {
        this.f22169d = textView;
        this.f22170e = typeface;
        this.f22168c = i11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f22167b) {
            case 0:
                ((BottomSheetBehavior) this.f22170e).M((View) this.f22169d, this.f22168c, false);
                break;
            case 1:
                ((TextView) this.f22169d).setTypeface((Typeface) this.f22170e, this.f22168c);
                break;
            default:
                ((n) this.f22170e).u0(this.f22168c, (CharSequence) this.f22169d);
                break;
        }
    }

    public a(n nVar, int i11, CharSequence charSequence) {
        this.f22170e = nVar;
        this.f22168c = i11;
        this.f22169d = charSequence;
    }

    public a(BottomSheetBehavior bottomSheetBehavior, View view, int i11) {
        this.f22170e = bottomSheetBehavior;
        this.f22169d = view;
        this.f22168c = i11;
    }
}
