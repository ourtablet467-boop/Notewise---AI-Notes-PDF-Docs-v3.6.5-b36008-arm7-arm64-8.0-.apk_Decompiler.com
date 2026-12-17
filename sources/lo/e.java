package lo;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ScrollView f27885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f27886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f27887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MaterialButton f27888d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinearLayout f27889e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinearLayout f27890f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ImageView f27891g;

    public e(ScrollView scrollView, View view, TextView textView, MaterialButton materialButton, LinearLayout linearLayout, LinearLayout linearLayout2, ImageView imageView) {
        this.f27885a = scrollView;
        this.f27886b = view;
        this.f27887c = textView;
        this.f27888d = materialButton;
        this.f27889e = linearLayout;
        this.f27890f = linearLayout2;
        this.f27891g = imageView;
    }

    public e(ScrollView scrollView, ImageView imageView, View view, TextView textView, MaterialButton materialButton, LinearLayout linearLayout, LinearLayout linearLayout2) {
        this.f27885a = scrollView;
        this.f27891g = imageView;
        this.f27886b = view;
        this.f27887c = textView;
        this.f27888d = materialButton;
        this.f27889e = linearLayout;
        this.f27890f = linearLayout2;
    }
}
