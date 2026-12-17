package hw;

import android.widget.LinearLayout;
import android.widget.TextView;
import com.yygg.note.app.note.toolbox.tooldetails.view.OpacitySliderView;
import com.yygg.note.app.note.toolbox.tooldetails.view.PropertySliderView;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements fc.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f22623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22624c;

    public /* synthetic */ c(LinearLayout linearLayout, Object obj, int i11) {
        this.f22622a = i11;
        this.f22623b = linearLayout;
        this.f22624c = obj;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // fc.g
    public final void a(float f10, boolean z5) {
        int iA;
        int i11 = this.f22622a;
        Object obj = this.f22624c;
        LinearLayout linearLayout = this.f22623b;
        switch (i11) {
            case 0:
                OpacitySliderView opacitySliderView = (OpacitySliderView) linearLayout;
                Consumer consumer = (Consumer) obj;
                int i12 = OpacitySliderView.f15309e;
                if (z5) {
                    Float f11 = (Float) pu.d.C.clamp(Float.valueOf(f10));
                    f11.floatValue();
                    consumer.accept(f11);
                    ((TextView) opacitySliderView.f15312d.f27997c).setText(OpacitySliderView.a(f10));
                }
                break;
            default:
                PropertySliderView propertySliderView = (PropertySliderView) linearLayout;
                BiConsumer biConsumer = (BiConsumer) obj;
                int i13 = PropertySliderView.f15328i;
                if (z5 && (iA = propertySliderView.a(f10)) != propertySliderView.f15334g) {
                    if (biConsumer != null) {
                        biConsumer.accept(Integer.valueOf(iA), Boolean.FALSE);
                    }
                    propertySliderView.f15334g = iA;
                    propertySliderView.c();
                }
                break;
        }
    }
}
