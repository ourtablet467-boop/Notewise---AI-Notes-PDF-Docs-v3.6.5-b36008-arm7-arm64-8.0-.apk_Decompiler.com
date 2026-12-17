package lo;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.yygg.note.app.R;
import oa.hd;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f28078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f28079b;

    public /* synthetic */ v(ConstraintLayout constraintLayout, TextView textView) {
        this.f28078a = constraintLayout;
        this.f28079b = textView;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static v a(LayoutInflater layoutInflater) {
        View viewInflate = layoutInflater.inflate(R.layout.popup_plain_text, (ViewGroup) null, false);
        TextView textView = (TextView) hd.a(viewInflate, R.id.plain_text);
        if (textView != null) {
            return new v((ConstraintLayout) viewInflate, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(R.id.plain_text)));
    }
}
