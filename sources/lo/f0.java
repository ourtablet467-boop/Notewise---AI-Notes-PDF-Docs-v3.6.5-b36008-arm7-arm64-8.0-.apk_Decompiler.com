package lo;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f27922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MaterialCardView f27923b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f27924c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f27925d;

    public f0(ConstraintLayout constraintLayout, MaterialCardView materialCardView, ImageView imageView, TextView textView) {
        this.f27922a = constraintLayout;
        this.f27923b = materialCardView;
        this.f27925d = imageView;
        this.f27924c = textView;
    }

    public f0(ConstraintLayout constraintLayout, MaterialCardView materialCardView, TextView textView, ImageView imageView) {
        this.f27922a = constraintLayout;
        this.f27923b = materialCardView;
        this.f27924c = textView;
        this.f27925d = imageView;
    }
}
