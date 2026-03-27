package rq;

import android.content.Context;
import androidx.datastore.core.CorruptionException;
import com.kakao.talk.core.loco.model.proto.LocoPref;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import ry0.M;

/* JADX INFO: compiled from: LocoPrefDataSourceImpl.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\"%\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00008@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\u0007"}, d2 = {"Landroid/content/Context;", "Lc3/h;", "Lcom/kakao/talk/core/loco/model/proto/LocoPref;", "b", "Lkotlin/properties/ReadOnlyProperty;", "(Landroid/content/Context;)Lc3/h;", "locoPref", "loco_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class n {
    public static final /* synthetic */ KProperty<Object>[] a = {Reflection.l(new PropertyReference1Impl(n.class, "locoPref", "getLocoPref(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 1))};
    public static final ReadOnlyProperty b = b3.a.b("loco_pref.pb", tq.c.a, new d3.b(new Function1() { // from class: rq.m
        public final Object invoke(Object obj) {
            return n.c((CorruptionException) obj);
        }
    }), (Function1) null, (M) null, 24, (Object) null);

    public static final c3.h<LocoPref> b(Context context) {
        Intrinsics.j(context, "<this>");
        return (c3.h) b.getValue(context, a[0]);
    }

    public static final LocoPref c(CorruptionException corruptionException) {
        Intrinsics.j(corruptionException, "it");
        LocoPref defaultInstance = LocoPref.getDefaultInstance();
        Intrinsics.i(defaultInstance, "getDefaultInstance(...)");
        return defaultInstance;
    }
}
