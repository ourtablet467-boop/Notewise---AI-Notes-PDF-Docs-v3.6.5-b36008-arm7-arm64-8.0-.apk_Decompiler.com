package na;

import java.util.stream.Collector;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class p {
    public static Collector a() {
        return Collector.of(new bt.f0(21), new i60.a(0), new i60.b(0), new i60.c(0), Collector.Characteristics.UNORDERED, Collector.Characteristics.CONCURRENT);
    }

    public static Collector b() {
        return Collector.of(new bt.f0(24), new i60.a(1), new i60.b(1), new i60.c(1), Collector.Characteristics.UNORDERED, Collector.Characteristics.CONCURRENT);
    }
}
