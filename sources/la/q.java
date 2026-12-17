package la;

import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.exceptions.OnErrorNotImplementedException;
import io.reactivex.rxjava3.exceptions.QueueOverflowException;
import io.reactivex.rxjava3.exceptions.UndeliverableException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class q {
    public static void a(Throwable th2) {
        Throwable undeliverableException = th2;
        if (undeliverableException == null) {
            undeliverableException = b40.b.a("onError called with a null Throwable.");
        } else if (!(undeliverableException instanceof OnErrorNotImplementedException) && !(undeliverableException instanceof MissingBackpressureException) && !(undeliverableException instanceof QueueOverflowException) && !(undeliverableException instanceof IllegalStateException) && !(undeliverableException instanceof NullPointerException) && !(undeliverableException instanceof IllegalArgumentException) && !(undeliverableException instanceof CompositeException)) {
            undeliverableException = new UndeliverableException("The exception could not be delivered to the consumer because it has already canceled/disposed the flow or the exception has nowhere to go to begin with. Further reading: https://github.com/ReactiveX/RxJava/wiki/What's-different-in-2.0#error-handling | " + undeliverableException, undeliverableException);
        }
        undeliverableException.printStackTrace();
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, undeliverableException);
    }
}
