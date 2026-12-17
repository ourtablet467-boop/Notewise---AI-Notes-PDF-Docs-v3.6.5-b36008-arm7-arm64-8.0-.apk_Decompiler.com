package oa;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class ab {
    public static com.google.protobuf.t2 a(tg.l2 l2Var) {
        return l2Var.H().q("__local_write_time__").K();
    }

    public static tg.l2 b(tg.l2 l2Var) {
        tg.l2 l2VarP = l2Var.H().p("__previous_value__");
        if (c(l2VarP)) {
            l2VarP = b(l2VarP);
        }
        return l2VarP;
    }

    public static boolean c(tg.l2 l2Var) {
        tg.l2 l2VarP = l2Var == null ? null : l2Var.H().p("__type__");
        return l2VarP != null && "server_timestamp".equals(l2VarP.J());
    }
}
